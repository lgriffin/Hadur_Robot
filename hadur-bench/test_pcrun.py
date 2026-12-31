"""Tests for pcrun.py, the PC's card runner (BENCH-672): stub cards in a throwaway checkout with a
bare origin, run through the real benchqueue.py."""
import json
import os
import shutil
import subprocess
import sys
import tempfile
import time
import unittest
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path.insert(0, str(HERE))
import pcrun  # noqa: E402

ENV = {**os.environ, "GIT_AUTHOR_NAME": "t", "GIT_AUTHOR_EMAIL": "t@t", "GIT_COMMITTER_NAME": "t",
       "GIT_COMMITTER_EMAIL": "t@t", "GIT_CONFIG_GLOBAL": os.devnull, "GIT_CONFIG_NOSYSTEM": "1"}


def git(cwd, *args):
    return subprocess.run(["git", *args], cwd=str(cwd), env=ENV, check=True, capture_output=True,
                          text=True).stdout.strip()


class ParseTest(unittest.TestCase):
    def test_list_order_comments_retry_and_repeats(self):
        text = "# head\nb retry=2  # why\n\na\nb\nbad/name\n"
        self.assertEqual(pcrun.parse_list(text), [("b", 2), ("a", 0)])

    def test_plan_steps(self):
        self.assertEqual(pcrun.plan_steps("set V = 1\n# x | y\nprep | true\n  after: q\nrun-1 | true\n"),
                         ["prep", "run-1"])


class RunnerTest(unittest.TestCase):
    def setUp(self):
        self.tmp = Path(tempfile.mkdtemp())
        self.addCleanup(shutil.rmtree, self.tmp, ignore_errors=True)
        git(self.tmp, "init", "-q", "--bare", "-b", "master", "origin.git")
        git(self.tmp, "clone", "-q", "origin.git", "dev")
        self.dev = self.tmp / "dev"
        git(self.dev, "checkout", "-q", "-B", "master")
        bench = self.dev / "hadur-bench"
        (bench / "plans").mkdir(parents=True)
        for name in ("benchqueue.py", "benchwatch.py", "hostprofile.py"):
            shutil.copy(HERE / name, bench / name)
        for tools in (Path("data", "tools"), Path("hadur-bench", "tools")):
            shutil.copytree(HERE.parent / tools, self.dev / tools, ignore=shutil.ignore_patterns("__pycache__"))
        (self.dev / ".gitignore").write_text("work/\nwork-*.log\n__pycache__/\n")
        self.push({})
        git(self.tmp, "clone", "-q", "origin.git", "pc")
        self.pc = self.tmp / "pc"
        self.work = self.pc / "hadur-bench" / "work"
        self.marks = self.tmp / "marks"

    def push(self, files):
        for name, text in files.items():
            path = self.dev / "hadur-bench" / name
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_text(text)
        git(self.dev, "add", "-A")
        git(self.dev, "commit", "-q", "-m", "x")
        git(self.dev, "push", "-q", "origin", "master")

    def card(self, name, command="true"):
        mark = self.marks.as_posix()
        return {f"plans/{name}.queue": f"prep | echo {name}-prep >> {mark}\nrun | {command} && echo {name} >> {mark}\n  after: prep\n"}

    def args(self, *extra):
        return [sys.executable, str(HERE / "pcrun.py"), "run", "--repo", str(self.pc), "--poll", "0.2",
                "--tick", "0.2", "--queue-arg=--min-free-gb=0", "--queue-arg=--poll=0.1", *extra]

    def start(self, *extra):
        proc = subprocess.Popen(self.args(*extra), env=ENV, stdout=subprocess.DEVNULL)
        self.addCleanup(proc.wait, 60)
        self.addCleanup(proc.kill)  # cleanups run last first
        return proc

    def run_pc(self, *extra):
        return subprocess.run(self.args("--exit-when-empty", *extra), env=ENV, capture_output=True, text=True, timeout=120)

    def ran(self):
        return self.marks.read_text().split() if self.marks.exists() else []

    def cards(self):
        return json.loads((self.work / "pcrun-state.json").read_text())["cards"]

    def wait_for(self, check, seconds=60):
        end = time.time() + seconds
        while not check():
            self.assertLess(time.time(), end, "timed out")
            time.sleep(0.1)

    def test_runs_the_list_in_order_once_and_picks_up_later_cards(self):
        self.push({"plans/pc-run-list.txt": "a\nlater\nb\n", **self.card("a"), **self.card("b")})
        r = self.run_pc()
        self.assertEqual(r.returncode, 0, r.stdout + r.stderr)
        self.assertEqual(self.ran(), ["a-prep", "a", "b-prep", "b"])
        status = git(self.tmp / "origin.git", "show", "claude/pc-run-status:status.md")
        self.assertIn("`later` not on master yet", status)
        self.push(self.card("later"))
        r = self.run_pc()
        self.assertEqual(r.returncode, 0, r.stdout + r.stderr)
        self.assertEqual(self.ran(), ["a-prep", "a", "b-prep", "b", "later-prep", "later"])

    def test_a_card_added_while_running_is_pulled_and_run(self):
        flag = (self.tmp / "go").as_posix()
        self.push({"plans/pc-run-list.txt": "a\n", **self.card("a", f"until [ -f {flag} ]; do sleep 0.1; done")})
        proc = self.start("--exit-when-empty")
        self.wait_for(lambda: self.ran() == ["a-prep"])
        self.push({"plans/pc-run-list.txt": "a\nb\n", **self.card("b")})
        Path(flag).write_text("")
        self.assertEqual(proc.wait(timeout=60), 0)
        self.assertEqual(self.ran(), ["a-prep", "a", "b-prep", "b"])

    def test_failed_cards_are_passed_over_retried_on_request_and_three_stop_it(self):
        self.push({"plans/pc-run-list.txt": "f1\nok\nf2\nf3\nf4\nnever\n", **self.card("ok"), **self.card("never"),
                   **{k: v for n in ("f1", "f2", "f3", "f4") for k, v in self.card(n, "false").items()}})
        r = self.run_pc()
        self.assertEqual(r.returncode, 1, r.stdout + r.stderr)
        self.assertEqual([c for c in self.cards()], ["f1", "ok", "f2", "f3", "f4"])
        self.assertIn("3 cards failed in a row", r.stdout)
        self.push({"plans/pc-run-list.txt": "f1 retry=1\nok\n", **self.card("f1")})
        self.run_pc()
        self.assertEqual(self.cards()["f1"]["status"], "done")
        self.assertEqual(self.ran().count("f1-prep"), 1, "the retry resumes: the done prep is not rerun")
        self.assertEqual(self.ran().count("ok"), 1)

    def test_stop_leaves_the_card_resumable_and_resume_does_not_pull(self):
        flag = (self.tmp / "go").as_posix()
        self.push({"plans/pc-run-list.txt": "a\n", **self.card("a", f"until [ -f {flag} ]; do sleep 0.1; done")})
        proc = self.start()
        self.wait_for(lambda: self.ran() == ["a-prep"])
        time.sleep(1)
        subprocess.run([sys.executable, str(HERE / "pcrun.py"), "stop", "--repo", str(self.pc)], env=ENV, check=True,
                       capture_output=True)
        self.assertEqual(proc.wait(timeout=60), 0)
        self.assertEqual(self.cards()["a"]["status"], "running")
        head = git(self.pc, "rev-parse", "HEAD")
        self.push({"note.txt": "new on master\n"})
        Path(flag).write_text("")
        r = self.run_pc()
        self.assertEqual(r.returncode, 0, r.stdout + r.stderr)
        self.assertEqual(self.ran(), ["a-prep", "a"], "resumed from the cut-off step")
        self.assertEqual(self.cards()["a"]["status"], "done")
        self.assertNotEqual(git(self.pc, "rev-parse", "HEAD"), head, "pulled once the card was finished")

    def test_nothing_is_touched_until_the_gate_plan_is_done(self):
        self.work.mkdir(parents=True)
        (self.pc / "hadur-bench" / "plans").mkdir(parents=True, exist_ok=True)
        self.push(self.card("check"))
        git(self.pc, "pull", "-q")
        self.push({"plans/pc-run-list.txt": "a\n", **self.card("a")})
        holder = subprocess.Popen([sys.executable, "-c", "import time; time.sleep(60)"])
        self.addCleanup(holder.kill)
        (self.work / "queue-check.pid").write_text(str(holder.pid))
        head = git(self.pc, "rev-parse", "HEAD")
        remote = git(self.pc, "rev-parse", "origin/master")
        proc = self.start("--after", "check", "--exit-when-empty")

        def untouched():
            time.sleep(1.5)
            self.assertIsNone(proc.poll())
            self.assertEqual(git(self.pc, "rev-parse", "HEAD"), head)
            self.assertEqual(git(self.pc, "rev-parse", "origin/master"), remote, "not even a fetch")
            self.assertEqual(self.ran(), [])
            self.assertNotIn("pc-run-status", git(self.tmp / "origin.git", "branch", "--list", "claude/*"))

        untouched()
        holder.kill()
        holder.wait()
        (self.work / "queue-check.state.json").write_text(json.dumps({"steps": {"prep": {"status": "done"}}}))
        untouched()  # the runner is gone but a step is not done
        (self.work / "queue-check.state.json").write_text(
            json.dumps({"steps": {"prep": {"status": "done"}, "run": {"status": "done"}}}))
        self.assertEqual(proc.wait(timeout=60), 0)
        self.assertEqual(self.ran(), ["a-prep", "a"])

    def test_an_untracked_report_master_now_has_is_moved_aside(self):
        self.push({"plans/pc-run-list.txt": "a\n", **self.card("a")})
        (self.pc / "hadur-bench" / "report.md").write_text("local\n")
        self.push({"report.md": "from master\n"})
        r = self.run_pc()
        self.assertEqual(r.returncode, 0, r.stdout + r.stderr)
        self.assertEqual((self.pc / "hadur-bench" / "report.md").read_text(), "from master\n")
        kept = list(self.work.glob("pcrun-aside-*/hadur-bench/report.md"))
        self.assertEqual([p.read_text() for p in kept], ["local\n"])


class ShippedListTest(unittest.TestCase):
    def test_the_file_is_ascii_and_the_list_parses(self):
        (HERE / "pcrun.py").read_bytes().decode("ascii")
        self.assertTrue(pcrun.parse_list((HERE / "plans" / "pc-run-list.txt").read_text()))


if __name__ == "__main__":
    unittest.main()
