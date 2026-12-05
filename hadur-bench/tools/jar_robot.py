#!/usr/bin/env python3
"""Print 'classname version' of a robot jar, read from its own .properties file.

    python3 tools/jar_robot.py opponents/some.jar

Lets a card build an arm or set line for a jar the repo does not name (BENCH-323: the rival's jar is placed by hand).
"""
import sys
import zipfile

with zipfile.ZipFile(sys.argv[1]) as z:
    for n in z.namelist():
        if n.endswith(".properties"):
            p = dict(l.strip().split("=", 1) for l in z.read(n).decode("utf-8", "replace").splitlines() if "=" in l and not l.startswith("#"))
            if "robot.classname" in p:
                print(p["robot.classname"], p.get("robot.version", ""))
                sys.exit(0)
sys.exit("no robot.classname in " + sys.argv[1])
