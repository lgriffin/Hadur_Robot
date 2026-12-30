#!/usr/bin/env python3
"""Stops a card when a built jar does not carry the bank it was built with.

    bank_in_jar.py JAR BANK_FILE

Every bank line of BANK_FILE (blank lines and # lines skipped) must be found, as written, in a class
of JAR. Exit 0 when all are there, 1 with the count missing, 2 when a file is missing or empty.
"""
import sys
import zipfile


def main(argv):
    if len(argv) != 3:
        print(__doc__, file=sys.stderr)
        return 2
    jar, bank = argv[1], argv[2]
    try:
        lines = [l.strip() for l in open(bank, encoding="utf-8") if l.strip() and not l.lstrip().startswith("#")]
    except OSError as e:
        print("bank_in_jar: cannot read the bank %s: %s" % (bank, e), file=sys.stderr)
        return 2
    if not lines:
        print("bank_in_jar: the bank %s has no lines" % bank, file=sys.stderr)
        return 2
    try:
        with zipfile.ZipFile(jar) as z:
            blob = b"\n".join(z.read(n) for n in z.namelist() if n.endswith(".class"))
    except (OSError, zipfile.BadZipFile) as e:
        print("bank_in_jar: cannot read the jar %s: %s" % (jar, e), file=sys.stderr)
        return 2
    missing = [l for l in lines if l.encode("utf-8") not in blob]
    if missing:
        print("bank_in_jar: %s lacks %d of the bank's %d lines (first: %s); play no battle with it"
              % (jar, len(missing), len(lines), missing[0][:60]), file=sys.stderr)
        return 1
    print("bank_in_jar: %s carries all %d lines of %s" % (jar, len(lines), bank))
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
