#!/usr/bin/env python3
"""BENCH-655: banks for the danger crowd (CROWD-7).

  crowd_bank.py reference --jar opponents/kc.mega.BeepBoop_2.0.jar --out WORK/bank-kr.txt
      Reads the danger models of BeepBoop 2.0 by Kev (licence RWPCL) from the source published inside its own
      jar and writes them as a bank in our line format (CrowdBank's): its settings on the `crowd` line and one
      line a member, on our own inputs and simple aims. The models' weights, bands and factors and the estimator's constants are read from the jar when
      this runs; the few constants of its mechanics that live elsewhere in its source (the hit-rate margin, the
      least neighbours, the rule members' spread and shares) are written below, where the mapping needs them.
      The numbers are Kevin Clark's, used with credit (CROWD-26): the shipped copy is CrowdBankText.REFERENCE in
      hadur-core, the lines of this output without the # line, and a test holds that they build a crowd. A card can still
      build a robot with another bank through build-ablation.sh bank.

  crowd_bank.py cross --ours ../hadur-core/src/main/java/hadur117/core/move/CrowdBank.java --reference FILE
      --settings ours|reference --members ours|reference --out FILE
      Writes a bank with one side's settings and the other side's members, to tell which half of a bank
      carries a gain. The distance (`metric`) goes with the members, whose weights were fitted for it.

Standard library only.
"""
import argparse
import re
import sys
import zipfile

MODELS = "kc/mega/move/models/DangerModels.java"
ESTIMATOR = "kc/mega/move/DangerEstimator.java"
WAVE = "kc/mega/wave/Wave.java"

# Its inputs under our names (CrowdInputs.NAMES); both sides scale them alike.
INPUT = {"bft": "flight", "vel": "speed", "latVel": "lateral", "accel": "accel", "advDir": "advance",
         "vChangeTimer": "speed-change", "dirChangeTimer": "reversal", "decelTimer": "brake",
         "distanceLast10": "moved-10", "distanceLast20": "moved-20", "orbitalWallAhead": "orbit-ahead",
         "orbitalWallReverse": "orbit-behind", "maeWallAhead": "escape-ahead", "maeWallReverse": "escape-behind",
         "stickWallAhead": "stick-ahead", "stickWallReverse": "stick-behind", "shotsFired": "shots",
         "virtuality": "virtuality"}

# Its rule members on the crowd's own simple aims (CROWD-10), one tick back (the tick it aims from). {b} is the band and factor.
RULE = {"hot": "aim hot {b} open=2 spread=0 centre=0.01 say=head-on@1:2,head-on@0:0.5",
        "apmFlattener": "pattern pattern {b} ahead=64 longest=40 places=10 cap=30000",
        "linear": "aim linear {b} spread=20 say=walk@1:1",
        "linearWithWalls": "aim linear-walls {b} spread=20 say=walk-stop@1:1",
        "circular": "aim circular {b} spread=20 say=arc-stop@1:1",
        "avgLinear": "aim average-linear {b} spread=20 say=walk-mean@1:1",
        "nanoLinearFixedSpeed": "aim simple-linear {b} spread=20 say=fixed-linear@1:1",
        "currentGF": "here here {b} mirror=0.5"}

SETTINGS_FIXED = "floor=0.0001 gain=2 body=1.414 scale=reach metric=block margin=1.282,0.842,50 idle=0"


def numbers(text):
    return [float(x) for x in re.findall(r"-?\d+(?:\.\d+)?(?:[eE]-?\d+)?", text)]


def g(value):
    """A number as a bank writes it: no exponent, no trailing zeros."""
    return ("%.10f" % value).rstrip("0").rstrip(".") if value != int(value) else str(int(value))


def parse_models(src):
    """Each danger model's definition, by the name of the method that builds it."""
    models = {}
    for m in re.finditer(r"public static DangerModel (\w+)\(GFBins bins\) \{(.*?)\n  \}", src, re.S):
        name, body = m.group(1), m.group(2)
        if "new KNNDangerModel(" not in body:
            models[name] = {"kind": "rule"}
            continue
        feats = re.search(r"\.features\(new String\[\] \{(.*?)\}\)", body, re.S)
        params = re.search(r"\.params\(new double\[\]\[\] \{(.*?)\}\)\s*\n", body, re.S)
        if not feats or not params:
            raise SystemExit("crowd_bank: model %s has no features or params" % name)
        e = {"kind": "knn", "inputs": re.findall(r'"([\w=]+)"', feats.group(1)),
             "params": [numbers(p) for p in re.findall(r"\{([^{}]*)\}", params.group(1))]}
        for key, pat in (("scale", r"\.distanceScale\(([-\d.eE]+)\)"), ("over", r"\.neighborhoodSizeDivider\(([-\d.eE]+)\)"),
                         ("k", r"\.maxNeighbors\((\d+)\)"), ("cap", r"\.maxTreeSize\((\d+)\)")):
            v = re.search(pat, body)
            if v:
                e[key] = float(v.group(1))
        if ".nn(" in body:
            raise SystemExit("crowd_bank: model %s uses a net, which a bank line cannot carry" % name)
        models[name] = e
    return models


def reference_lines(models_src, estimator_src, wave_src):
    """The reference's bank in our line format, and the members left out."""
    models = parse_models(models_src)
    consts = {k: float(v) for k, v in re.findall(r"private static final double (\w+) = ([-\d.eE]+);", estimator_src)}
    need = ("KERNEL_LAMBDA", "SHADOW_DISCOUNT", "WEIGHT_ROLLING", "WEIGHT_POWER", "FORCE_ACTIVE_WEIGHT")
    missing = [k for k in need if k not in consts]
    if missing:
        raise SystemExit("crowd_bank: the estimator lacks " + ", ".join(missing))
    bins = re.search(r"new GFBins\((\d+)\)", wave_src)
    if not bins:
        raise SystemExit("crowd_bank: the wave source does not say how many bins")
    out = ["crowd settings bins=%s lambda=%s trust=%s renorm=1 keep=%s power=%s proven=%s %s" % (
        bins.group(1), g(consts["KERNEL_LAMBDA"]), g(consts["SHADOW_DISCOUNT"]),
        g(consts["WEIGHT_ROLLING"]), g(consts["WEIGHT_POWER"]), g(consts["FORCE_ACTIVE_WEIGHT"]), SETTINGS_FIXED)]
    skipped = []
    for m in re.finditer(r"new Estimator\(DangerModels\.(\w+)\(bins\),\s*([^)]*)\)", estimator_src):
        name = m.group(1)
        args = [a.strip() for a in m.group(2).split(",")]
        bullets = True
        if args[-1] in ("true", "false"):
            bullets = args[-1] == "true"
            args = args[:-1]
        vals = [float(a) for a in args]
        low, high, factor = (vals[0], 1.0, vals[1]) if len(vals) == 2 else (vals[0], vals[1], vals[2])
        band = "band=%s:%s factor=%s" % (g(low), g(high), g(factor))
        model = models.get(name)
        if model is None:
            raise SystemExit("crowd_bank: no model called " + name)
        if model["kind"] == "rule":
            if name in RULE:
                out.append(RULE[name].format(b=band))
            else:
                skipped.append(name)
            continue
        if not model.get("scale", 0) < 0:
            raise SystemExit("crowd_bank: %s: a neighbour's say is expected to fall with its distance" % name)
        if len(model["params"]) != len(model["inputs"]) or any(len(p) != 1 for p in model["params"]):
            raise SystemExit("crowd_bank: %s: one weight an input expected" % name)
        unknown = [i for i in model["inputs"] if i not in INPUT]
        if unknown:
            raise SystemExit("crowd_bank: %s reads inputs we have no name for: %s" % (name, ", ".join(unknown)))
        ins = ",".join("%s:%s" % (INPUT[i], g(p[0])) for i, p in zip(model["inputs"], model["params"]))
        out.append("knn %s taught=%s %s k=%d least=5 over=%s cap=%d fall=%s in=%s" % (
            name, "bullets" if bullets else "visits", band, int(model.get("k", 50)), g(model.get("over", 1.0)),
            int(model.get("cap", 50000)), g(-model["scale"]), ins))
    if len(out) < 2:
        raise SystemExit("crowd_bank: no member found; has the source's layout changed?")
    return out, skipped


def our_lines(java_src):
    """The lines of CrowdBank.OURS, read from the Java source between its two marks."""
    a, z = java_src.find("// BANK-BEGIN"), java_src.find("// BANK-END")
    if a < 0 or z < a:
        raise SystemExit("crowd_bank: CrowdBank.java has no BANK-BEGIN / BANK-END marks")
    block = java_src[a:z]
    block = block[block.index("{", block.index("OURS")) + 1:block.rindex("}")]
    lines = []
    for entry in re.split(r",\s*\n", block):
        parts = re.findall(r'"((?:[^"\\]|\\.)*)"', entry)
        if parts:
            lines.append("".join(parts))
    if not lines:
        raise SystemExit("crowd_bank: no bank line found in CrowdBank.java")
    return lines


def split(lines):
    """The crowd line's pairs, and the member lines."""
    settings, members = {}, []
    for line in lines:
        parts = line.split()
        if not parts or parts[0].startswith("#"):
            continue
        if parts[0] == "crowd":
            settings = dict(p.split("=", 1) for p in parts[2:])
        else:
            members.append(line.strip())
    return settings, members


def cross(ours, reference, settings_from, members_from):
    """One side's settings with the other side's members; the distance goes with the members."""
    sides = {"ours": split(ours), "reference": split(reference)}
    settings = dict(sides[settings_from][0])
    metric = sides[members_from][0].get("metric")
    if metric is not None:
        settings["metric"] = metric
    else:
        settings.pop("metric", None)
    return ["crowd settings " + " ".join("%s=%s" % kv for kv in settings.items())] + sides[members_from][1]


def read_lines(path):
    with open(path, encoding="utf-8") as f:
        return [l.strip() for l in f if l.strip() and not l.lstrip().startswith("#")]


def read_text(path):
    with open(path, encoding="utf-8") as f:
        return f.read()


def main(argv=None):
    p = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    sub = p.add_subparsers(dest="cmd", required=True)
    r = sub.add_parser("reference")
    r.add_argument("--jar", required=True)
    r.add_argument("--out", required=True)
    c = sub.add_parser("cross")
    c.add_argument("--ours", required=True)
    c.add_argument("--reference", required=True)
    c.add_argument("--settings", choices=("ours", "reference"), required=True)
    c.add_argument("--members", choices=("ours", "reference"), required=True)
    c.add_argument("--out", required=True)
    a = p.parse_args(argv)
    if a.cmd == "reference":
        with zipfile.ZipFile(a.jar) as z:
            names = set(z.namelist())
            for need in (MODELS, ESTIMATOR, WAVE):
                if need not in names:
                    raise SystemExit("crowd_bank: %s is not in %s" % (need, a.jar))
            lines, skipped = reference_lines(z.read(MODELS).decode("utf-8"), z.read(ESTIMATOR).decode("utf-8"),
                                             z.read(WAVE).decode("utf-8"))
        note = "%d members; left out: %s" % (len(lines) - 1, ", ".join(skipped) if skipped else "none")
    else:
        lines = cross(our_lines(read_text(a.ours)), read_lines(a.reference), a.settings, a.members)
        note = "%s settings, %d %s members" % (a.settings, len(lines) - 1, a.members)
    with open(a.out, "w", encoding="utf-8") as f:
        f.write("# the numbers are Kevin Clark's (BeepBoop 2.0, RWPCL), used with credit; shipped as CrowdBankText.REFERENCE\n" + "\n".join(lines) + "\n")
    print("crowd_bank: wrote %s (%s)" % (a.out, note))
    return 0


if __name__ == "__main__":
    sys.exit(main())
