#!/usr/bin/env python3
"""Runs the PC's bench cards one after another from a list on master (BENCH-672).

    pcrun.py run  --repo DIR [--after PLAN ...]   work through plans/pc-run-list.txt
    pcrun.py stop --repo DIR [--after-card]       stop now, or once the running card ends
    pcrun.py status --repo DIR

One card runs at a time, through benchqueue.py. Before a new card the checkout is put on master and
fast-forwarded, then the list is read again, so a card added later runs with nothing more to type.
A card that fails or halts on its own stop rule is left and the next one runs; three in a row stop
the runner. A finished card is never run again, a card cut off part-way resumes (no --fresh) without
pulling under it, and Ctrl+C (or `stop`) leaves everything resumable.

Nothing runs in the checkout while another queue runner is alive, or while any --after plan has a
step that is not done: until then the runner only reads files, and writes only under hadur-bench/work.

List lines: `name` or `name retry=N`; raising N runs a failed card again. `#` starts a comment.
A name with no plan file yet is passed over until it arrives.

ASCII only: the file is fetched on Windows through a PowerShell pipe.
Python 3 standard library only.
"""
import argparse
import ctypes
import json
import os
import re
import shutil
import signal
import subprocess
import sys
import time
from pathlib import Path

IS_WIN = os.name == "nt"
STATUS_BRANCH = "claude/pc-run-status"
MAX_FAILS_IN_A_ROW = 3


def pid_alive(pid):
    if pid <= 0:
        return False
    if IS_WIN:
        k = ctypes.windll.kernel32
        k.OpenProcess.restype = ctypes.c_void_p
        h = k.OpenProcess(0x00100000, False, pid)  # SYNCHRONIZE
        if not h:
            return False
        alive = k.WaitForSingleObject(ctypes.c_void_p(h), 0) == 0x102  # WAIT_TIMEOUT
        k.CloseHandle(ctypes.c_void_p(h))
        return alive
    try:
        os.kill(pid, 0)
        return True
    except PermissionError:
        return True
    except OSError:
        return False


def read_pid(path):
    try:
        pid = int(path.read_text().strip())
    except (OSError, ValueError):
        return None
    return pid if pid_alive(pid) else None


def parse_list(text):
    """[(card, retry)] in list order; a repeated name keeps its first place."""
    cards, seen = [], set()
    for raw in text.splitlines():
        words = raw.split("#", 1)[0].split()
        if not words or words[0] in seen or not re.fullmatch(r"[\w.-]+", words[0]):
            continue
        retry = 0
        for w in words[1:]:
            m = re.fullmatch(r"retry=(\d+)", w)
            if m:
                retry = int(m.group(1))
        seen.add(words[0])
        cards.append((words[0], retry))
    return cards


def plan_steps(text):
    """The step names of a queue plan."""
    names = []
    for line in text.splitlines():
        m = re.match(r"([\w.-]+)\s*\|", line)
        if m:
            names.append(m.group(1))
    return names


class Stopped(Exception):
    pass


class Runner:
    def __init__(self, args):
        self.args = args
        self.repo = Path(args.repo).resolve()
        self.bench = self.repo / "hadur-bench"
        self.work = self.bench / "work"
        self.state_file = self.work / "pcrun-state.json"
        self.pid_file = self.work / "pcrun.pid"
        self.stop_file = self.work / "pcrun.stop"
        self.after_card_file = self.work / "pcrun.stop-after-card"
        self.log_file = self.work / "pcrun.log"
        self.signalled = False
        self.publishing = False   # no git at all until the gate has opened once
        self.last_publish = 0.0
        self.push_failed = False
        self.note = "starting"

    # ---- small helpers

    def log(self, message):
        line = f"{time.strftime('%Y-%m-%d %H:%M:%S')} {message}"
        print(line, flush=True)
        self.work.mkdir(parents=True, exist_ok=True)
        with open(self.log_file, "a", encoding="utf-8") as f:
            f.write(line + "\n")

    def say(self, message):
        """Log a line only when it changes, so a long wait does not fill the log."""
        if message != self.note:
            self.note = message
            self.log(message)
            self.publish(force=True)

    def load(self):
        try:
            return json.loads(self.state_file.read_text())
        except (OSError, ValueError):
            return {"cards": {}, "fails": 0}

    def save(self, state):
        tmp = self.state_file.with_suffix(".tmp")
        tmp.write_text(json.dumps(state, indent=1))
        os.replace(tmp, self.state_file)

    def stopping(self):
        return self.signalled or self.stop_file.exists()

    def sleep(self, seconds):
        end = time.time() + seconds
        while time.time() < end:
            if self.stopping():
                raise Stopped()
            if self.after_card_file.exists():
                raise Stopped()
            self.publish()
            time.sleep(min(1.0, max(0.0, end - time.time())))

    # ---- what a card has done

    def card_status(self, card):
        """(all steps done, the card has a finished prep and is unfinished)."""
        plan = self.bench / "plans" / f"{card}.queue"
        try:
            names = plan_steps(plan.read_text(encoding="utf-8"))
            steps = json.loads((self.work / f"queue-{card}.state.json").read_text())["steps"]
        except (OSError, ValueError, KeyError):
            return False, False
        done = [n for n in names if steps.get(n, {}).get("status") == "done"]
        finished = bool(names) and len(done) == len(names)
        return finished, not finished and "prep" in done

    def busy(self):
        """Why the checkout must be left alone, or None."""
        for pid_file in sorted(self.work.glob("queue-*.pid")):
            pid = read_pid(pid_file)
            if pid:
                return f"waiting: {pid_file.stem[len('queue-'):]} is running (pid {pid})"
        for plan in self.args.after:
            if not self.card_status(plan)[0]:
                return (f"waiting: {plan} has steps that are not done and no runner is on it; "
                        f"finish it (queue.ps1 run {plan}) or restart without --after {plan}")
        return None

    # ---- git

    def git(self, *args, inp=None, env=None, check=True):
        r = subprocess.run(["git", "-c", "gc.auto=0", *args], cwd=str(self.repo), input=inp, env=env,
                           capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=600)
        if check and r.returncode != 0:
            raise RuntimeError(f"git {args[0]}: {(r.stderr or r.stdout).strip()[:400]}")
        return r.stdout.strip()

    def update(self, pull):
        """The checkout on master, and with `pull` fast-forwarded to origin/master."""
        self.git("checkout", "-q", "master")
        if not pull:
            return
        self.git("fetch", "-q", "origin", "master")
        # A report a failed card left untracked would block the merge once master has the same file: move it aside.
        loose = set(filter(None, self.git("ls-files", "--others", "--exclude-standard", "-z").split("\0")))
        if loose:
            coming = set(filter(None, self.git("diff", "--name-only", "-z", "HEAD", "origin/master").split("\0")))
            aside = self.work / f"pcrun-aside-{time.strftime('%Y%m%d-%H%M%S')}"
            for name in sorted(loose & coming):
                target = aside / name
                target.parent.mkdir(parents=True, exist_ok=True)
                shutil.move(str(self.repo / name), str(target))
                self.log(f"moved {name} aside to {target} (master now has that file)")
        self.git("merge", "-q", "--ff-only", "origin/master")

    def publish(self, force=False):
        """status.md on STATUS_BRANCH, by git plumbing with a private index: HEAD and files untouched."""
        if not self.publishing or self.args.no_publish:
            return
        if not force and time.time() - self.last_publish < 900:
            return
        self.last_publish = time.time()
        state = self.load()
        try:
            tail = self.log_file.read_text(encoding="utf-8", errors="replace").splitlines()[-40:]
        except OSError:
            tail = []
        lines = ["# PC card runner", "",
                 f"Updated {time.strftime('%Y-%m-%d %H:%M:%S')} PC time ({time.strftime('%H:%M', time.gmtime())} UTC), pid {os.getpid()}.",
                 "", f"Now: {self.note}", "", "## List", ""]
        for card, _ in self.read_list():
            rec = state["cards"].get(card, {})
            here = (self.bench / "plans" / f"{card}.queue").is_file()
            lines.append(f"- `{card}` {rec.get('status', 'pending' if here else 'not on master yet')}"
                         + (f" (exit {rec['exit']}, {rec.get('end', '')})" if "exit" in rec else ""))
        lines += ["", "## Log (last lines)", "", "```", *tail, "```", ""]
        env = {**os.environ, "GIT_INDEX_FILE": str(self.work / "pcrun.index"),
               "GIT_AUTHOR_NAME": "hadur-bench", "GIT_AUTHOR_EMAIL": "hadur-bench@localhost",
               "GIT_COMMITTER_NAME": "hadur-bench", "GIT_COMMITTER_EMAIL": "hadur-bench@localhost"}
        try:
            self.git("read-tree", "--empty", env=env)
            blob = self.git("hash-object", "-w", "--stdin", inp="\n".join(lines), env=env)
            self.git("update-index", "--add", "--cacheinfo", f"100644,{blob},status.md", env=env)
            commit = self.git("commit-tree", self.git("write-tree", env=env), "-m", "pc runner status", env=env)
            self.git("push", "-q", "--force", "origin", f"{commit}:refs/heads/{STATUS_BRANCH}", env=env)
        except (RuntimeError, OSError, subprocess.SubprocessError) as e:
            if not self.push_failed:
                self.push_failed = True
                self.log(f"status push failed (the run is unaffected; later failures not logged): {e}")

    # ---- the loop

    def read_list(self):
        try:
            return parse_list((self.bench / "plans" / "pc-run-list.txt").read_text(encoding="utf-8"))
        except OSError:
            return []

    def next_card(self, state):
        for card, retry in self.read_list():
            if not (self.bench / "plans" / f"{card}.queue").is_file():
                continue
            rec = state["cards"].get(card, {})
            if rec.get("status") == "done":
                continue
            if rec.get("status") == "failed" and rec.get("retry", 0) >= retry:
                continue
            if self.card_status(card)[0]:
                state["cards"][card] = {"status": "done", "retry": retry}
                self.save(state)
                self.log(f"{card} already ran to the end; not run again")
                continue
            return card, retry
        return None

    def partial_card(self):
        """A card cut off part-way: nothing is pulled until it has had its turn."""
        for card, _ in self.read_list():
            rec = self.load()["cards"].get(card, {})
            if rec.get("status") == "running" and self.card_status(card)[1]:
                return card
        return None

    def run_card(self, card, retry, state):
        state["cards"][card] = {"status": "running", "retry": retry, "start": time.strftime("%Y-%m-%dT%H:%M:%S")}
        self.save(state)
        self.say(f"running {card}")
        child = subprocess.Popen([sys.executable, str(self.bench / "benchqueue.py"), "run", card,
                                  *self.args.queue_arg], cwd=str(self.bench))
        asked = False
        while child.poll() is None:
            if self.stopping() and not asked:
                asked = True
                self.log(f"stopping {card}")
                subprocess.run([sys.executable, str(self.bench / "benchqueue.py"), "stop", card],
                               cwd=str(self.bench))
            self.publish()
            try:
                child.wait(timeout=self.args.tick)
            except subprocess.TimeoutExpired:
                pass
        code = child.returncode
        if self.stopping() or code == 130:
            self.log(f"{card} stopped part-way; run again to resume it")
            raise Stopped()
        ok = code == 0 and self.card_status(card)[0]
        state["cards"][card].update(status="done" if ok else "failed", exit=code,
                                    end=time.strftime("%Y-%m-%dT%H:%M:%S"))
        state["fails"] = 0 if ok else state.get("fails", 0) + 1
        self.save(state)
        self.say(f"{card} {'done' if ok else f'FAILED (exit {code})'}")
        return state["fails"] < MAX_FAILS_IN_A_ROW

    def run(self):
        self.work.mkdir(parents=True, exist_ok=True)
        other = read_pid(self.pid_file)
        if other:
            print(f"pcrun is already running (pid {other})", file=sys.stderr)
            return 2
        self.pid_file.write_text(str(os.getpid()))
        self.stop_file.unlink(missing_ok=True)
        self.after_card_file.unlink(missing_ok=True)

        def on_signal(*_):
            self.signalled = True

        signal.signal(signal.SIGINT, on_signal)
        signal.signal(signal.SIGTERM, on_signal)
        if hasattr(signal, "SIGBREAK"):
            signal.signal(signal.SIGBREAK, on_signal)
        if IS_WIN:  # keep the machine awake while the runner is up: ES_CONTINUOUS | ES_SYSTEM_REQUIRED
            ctypes.windll.kernel32.SetThreadExecutionState(0x80000001)
        state = self.load()
        state["fails"] = 0  # starting the runner by hand is a fresh count
        self.save(state)
        self.log(f"pcrun started in {self.repo}" + (f", after {', '.join(self.args.after)}" if self.args.after else ""))
        try:
            return self.loop()
        except Stopped:
            self.say("stopped by hand")
            return 0
        finally:
            self.pid_file.unlink(missing_ok=True)
            self.stop_file.unlink(missing_ok=True)

    def loop(self):
        while True:
            if self.stopping() or self.after_card_file.exists():
                raise Stopped()
            why = self.busy()
            if why:
                self.say(why)
                self.sleep(self.args.poll)
                continue
            self.publishing = True
            try:
                partial = self.partial_card()
                self.update(pull=partial is None)
            except (RuntimeError, OSError, subprocess.SubprocessError) as e:
                self.say(f"cannot bring the checkout up to date, trying again: {e}")
                self.sleep(self.args.poll)
                continue
            state = self.load()
            chosen = (partial, state["cards"][partial].get("retry", 0)) if partial else self.next_card(state)
            if chosen is None:
                if self.args.exit_when_empty:
                    self.say("list is finished")
                    return 0
                self.say("waiting: nothing on the list is left to run")
                self.sleep(self.args.poll)
                continue
            if not self.run_card(*chosen, state):
                self.say(f"stopped: {MAX_FAILS_IN_A_ROW} cards failed in a row")
                return 1


def cmd_stop(args):
    r = Runner(args)
    if not read_pid(r.pid_file):
        print("pcrun is not running")
        return 0
    if args.after_card:
        r.after_card_file.write_text("stop\n")
        print("pcrun will stop once the running card ends")
    else:
        r.stop_file.write_text("stop\n")
        print("pcrun is stopping; the running card can be resumed")
    return 0


def cmd_status(args):
    r = Runner(args)
    pid = read_pid(r.pid_file)
    print("pcrun " + (f"running (pid {pid})" if pid else "not running"))
    state = r.load()
    for card, _ in r.read_list():
        print(f"  {card:<28} {state['cards'].get(card, {}).get('status', 'pending')}")
    return 0


def main(argv=None):
    p = argparse.ArgumentParser(prog="pcrun.py", description=__doc__.split("\n\n")[0])
    sub = p.add_subparsers(dest="command", required=True)
    for name, func in (("run", None), ("stop", cmd_stop), ("status", cmd_status)):
        s = sub.add_parser(name)
        s.add_argument("--repo", default=str(Path(__file__).resolve().parent.parent), help="the checkout")
        s.set_defaults(func=func)
        if name == "stop":
            s.add_argument("--after-card", action="store_true")
        if name == "run":
            s.add_argument("--after", nargs="+", default=[], metavar="PLAN",
                           help="touch nothing until every step of these plans is done")
            s.add_argument("--poll", type=float, default=300.0, help=argparse.SUPPRESS)
            s.add_argument("--tick", type=float, default=5.0, help=argparse.SUPPRESS)
            s.add_argument("--no-publish", action="store_true")
            s.add_argument("--exit-when-empty", action="store_true", help=argparse.SUPPRESS)
            s.add_argument("--queue-arg", action="append", default=[], help=argparse.SUPPRESS)
    args = p.parse_args(argv)
    return args.func(args) if args.func else Runner(args).run()


if __name__ == "__main__":
    sys.exit(main())
