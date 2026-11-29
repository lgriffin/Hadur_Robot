#!/usr/bin/env python3
"""Delete the remote branches named in a list, only where each still points at its listed commit
(checked again at push time with a lease).

    python3 tools/delete_branches.py plans/pc-branch-cleanup.tsv [--remote origin] [--dry-run]

The list is one branch per line: name<TAB>sha. A branch is deleted only when the remote still has it
at exactly that sha (and the push itself carries that sha as a lease), so a branch someone pushed to since the list was made is left alone. The default
branch and gh-pages are never deleted. Deletes go out 50 refs per push. To restore one afterwards:

    git push origin <sha>:refs/heads/<name>

Python 3 standard library only.
"""
import argparse
import subprocess
import sys

NEVER = {"master", "main", "gh-pages"}
BATCH = 50


def git(*args):
    return subprocess.run(["git", *args], capture_output=True, text=True)


def main():
    p = argparse.ArgumentParser(description=__doc__.split("\n\n")[0])
    p.add_argument("list")
    p.add_argument("--remote", default="origin")
    p.add_argument("--dry-run", action="store_true")
    a = p.parse_args()

    wanted = {}
    with open(a.list, encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if not line or line.startswith("#"):
                continue
            name, sha = line.split("\t")[:2]
            if name not in NEVER:
                wanted[name] = sha

    ls = git("ls-remote", "--heads", a.remote)
    if ls.returncode != 0:
        sys.exit(f"ls-remote failed: {ls.stderr.strip()}")
    remote = {}
    for line in ls.stdout.splitlines():
        sha, ref = line.split("\t")
        remote[ref[len("refs/heads/"):]] = sha

    gone = [n for n in wanted if n not in remote]
    moved = [n for n in wanted if n in remote and remote[n] != wanted[n]]
    doomed = sorted(n for n in wanted if remote.get(n) == wanted[n])
    print(f"listed {len(wanted)}: delete {len(doomed)}, already gone {len(gone)}, "
          f"moved since listed (kept) {len(moved)}")
    for n in moved:
        print(f"  kept, new commits: {n}")
    if a.dry_run:
        return 0

    failed = 0
    for i in range(0, len(doomed), BATCH):
        part = doomed[i:i + BATCH]
        leases = [f"--force-with-lease=refs/heads/{n}:{wanted[n]}" for n in part]
        r = git("push", a.remote, *leases, *[f":refs/heads/{n}" for n in part])
        if r.returncode != 0:
            failed += 1
            print(r.stderr.strip(), file=sys.stderr)
        print(f"  pushed deletes {i + 1}-{i + len(part)} of {len(doomed)} (exit {r.returncode})")

    final = git("ls-remote", "--heads", a.remote)
    if final.returncode != 0:
        print(f"could not check the remote afterwards: {final.stderr.strip()}", file=sys.stderr)
        return 1
    left = final.stdout
    still = sum(1 for n in doomed if f"\trefs/heads/{n}\n" in left + "\n")
    total = len(left.splitlines())
    print(f"done: {len(doomed) - still} deleted, {still} still present, {total} branches remain on {a.remote}")
    return 1 if failed or still else 0


if __name__ == "__main__":
    sys.exit(main())
