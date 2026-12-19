#!/usr/bin/env python3
"""Rebuild an opponent jar that publishes its own source so the bench engine loads it (BENCH-475).

A jar compiled for a newer Java than the bench runs, or stamped with a newer Robocode than the bench
engine, is refused as an invalid robot. Where the jar carries its .java files, this compiles them
unchanged with `javac --release 21` against the bench's robocode.api jar, sets robocode.version in the
.properties to the bench engine's, and writes the jar back in place. A jar that already loads is left alone.

    python3 tools/rebuild_for_bench.py opponents/stelo.NeuroVortex_1.0.jar [--engine 1.12.0]
"""
import argparse, glob, os, shutil, struct, subprocess, sys, tempfile, zipfile

MAX_MAJOR = 65  # Java 21


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("jar")
    ap.add_argument("--engine", default="1.12.0")
    a = ap.parse_args()
    with zipfile.ZipFile(a.jar) as z:
        names = z.namelist()
        classes = [n for n in names if n.endswith(".class")]
        major = max(struct.unpack(">H", z.read(n)[6:8])[0] for n in classes)
        props = [n for n in names if n.endswith(".properties")]
        stamped = [n for n in props if ("robocode.version=" + a.engine).encode() not in z.read(n)
                   and b"robocode.version=" in z.read(n)]
        if major <= MAX_MAJOR and not stamped:
            print("%s loads as it is (class version %d)" % (a.jar, major))
            return 0
        sources = [n for n in names if n.endswith(".java")]
        if not sources:
            sys.exit("%s needs a rebuild (class version %d) but carries no source" % (a.jar, major))
        api = glob.glob(os.path.expanduser("~/.m2/repository/net/sf/robocode/robocode.api/%s/robocode.api-%s.jar"
                                           % (a.engine, a.engine)))
        if not api:
            sys.exit("no robocode.api %s jar in ~/.m2 (build the bench once first)" % a.engine)
        tmp = tempfile.mkdtemp(prefix="rebuild-")
        try:
            src, out = os.path.join(tmp, "src"), os.path.join(tmp, "out")
            os.makedirs(out)
            z.extractall(src)
            subprocess.run(["javac", "-nowarn", "--release", "21", "-cp", api[0], "-d", out]
                           + [os.path.join(src, n) for n in sources], check=True)
            part = a.jar + ".part"
            with zipfile.ZipFile(part, "w", zipfile.ZIP_DEFLATED) as w:
                for n in names:
                    if n.endswith("/") or n.endswith(".class"):
                        continue
                    data = z.read(n)
                    if n in props:
                        lines = data.decode("iso-8859-1").splitlines()
                        lines = ["robocode.version=" + a.engine if l.startswith("robocode.version=") else l
                                 for l in lines]
                        data = ("\n".join(lines) + "\n").encode("iso-8859-1")
                    w.writestr(n, data)
                for root, _, files in os.walk(out):
                    for f in sorted(files):
                        full = os.path.join(root, f)
                        w.write(full, os.path.relpath(full, out).replace(os.sep, "/"))
        finally:
            shutil.rmtree(tmp, ignore_errors=True)
    os.replace(part, a.jar)
    print("%s rebuilt from its own source for Java 21, robocode.version=%s (was class version %d)"
          % (a.jar, a.engine, major))
    return 0


if __name__ == "__main__":
    sys.exit(main())
