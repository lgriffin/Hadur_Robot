#!/usr/bin/env python3
"""Copy a Hadur jar with its robot.version set to the live version string, so the copy plays under the plain name.

  python3 tools/plain_name.py IN.jar OUT.jar VERSION

DumDum 1.7 reads a renamed copy about 10 points higher than the exact live name (docs/findings-ledger.md, C6), so a
control, an A/A copy and a lever that are compared on it must all carry the plain name."""
import re, sys, zipfile

src, dst, version = sys.argv[1:4]
zin = zipfile.ZipFile(src)
zout = zipfile.ZipFile(dst, "w", zipfile.ZIP_DEFLATED)
patched = 0
seen = 0
for item in zin.infolist():
    data = zin.read(item.filename)
    if item.filename.endswith("Hadur.properties"):
        text = data.decode()
        new = re.sub(r"(robot\.version\s*=\s*).*", r"\g<1>" + version, text)
        seen += 1
        patched += new != text
        data = new.encode()
    zout.writestr(item, data)
zout.close()
if not seen:
    sys.exit("no Hadur.properties found in " + src)
