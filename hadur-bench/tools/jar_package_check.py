#!/usr/bin/env python3
"""Fail unless a robot jar holds (--has) or lacks (--lacks) classes under a package path.

Used by the pc-aps-check8 prep to tell the released 3.27.3 builds (c, aa) from master's 3.27.3 (m): both carry
the same version string, so the arms are told apart by what is inside the jar.
"""
import argparse
import sys
import zipfile


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("jar")
    ap.add_argument("prefix", help="package path inside the jar, e.g. hadur117/ref/")
    g = ap.add_mutually_exclusive_group(required=True)
    g.add_argument("--has", action="store_true")
    g.add_argument("--lacks", action="store_true")
    a = ap.parse_args()
    with zipfile.ZipFile(a.jar) as z:
        n = sum(1 for name in z.namelist() if name.startswith(a.prefix))
    print(f"{a.jar}: {n} entries under {a.prefix}")
    return 0 if (n > 0) == a.has else 1


if __name__ == "__main__":
    sys.exit(main())
