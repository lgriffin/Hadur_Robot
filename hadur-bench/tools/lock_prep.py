#!/usr/bin/env python3
"""BENCH-244: turn a screen's per-robot picks into a fresh-seed lock run, per lever arm.

  python3 tools/lock_prep.py PICK.tsv PANEL.txt BASE.arms OUTDIR

PICK.tsv is mode_table.py's --out-tsv (robot, arm, gain, ...); PANEL.txt the screen's panel (name | note | jar);
BASE.arms the screen's arms file. Writes into OUTDIR:
  picks-panel.txt   the picked robots' panel lines (empty when nothing is picked)
  <arm>.list        the robots picked for each arm, one per line
  lock.arms         c, aa and every arm with at least one pick, from BASE.arms
  build.sh          the build-ablation.sh calls that rebuild each picked arm with only its own robots
Always exits 0, so a card with no pick carries on to its results PR; the lock and gate steps test
picks-panel.txt for content.

  python3 tools/lock_prep.py --restrict ARMS.tsv OUTDIR PICKED.tsv

keeps the lock's c and aa rows and, for each lever arm, only the rows of the robots picked for it
(OUTDIR/<arm>.list), so the gate judges each robot on its own pick and never on an arm that carries
no line for it.
"""
import os
import re
import sys

# Lever arm suffix -> (build-ablation flavours, the list variables they read).
LEVERS = {
    "mtzl": ("slistadd,szlist", ("SHIELD_ADD", "SHIELD_STILL")),
    "mt": ("slistadd", ("SHIELD_ADD",)),
    "zl": ("szlist", ("SHIELD_STILL",)),  # SHIELD-20 still shot plans alone
    "fq": ("fllist", ("FLAT_ON",)),
    "gl": ("gslist", ("GUN_STACK",)),
    "mq": ("mmlist", ("MIMIC_ON",)),
    "x5": ("x5list", ("X5_POWER",)),
    "wl": ("sgolist", ("STOP_GO",)),
    "hl": ("hjlist", ("HEAT_JIT",)),
    "hf": ("hflist", ("HARD_FIRE",)),
    "fp": ("fplist", ("FULL_OFF",)),
    "rp": ("rplist", ("RACE_POWER",)),
    "p5": ("pcap5list", ("POWER_CAP5",)),  # POW-18 0.5 duel power cap
    "rppb": ("rplist,pblist", ("RACE_POWER", "POWER_BAND")),  # POW-17 race power with POW-20 bands (power-band-lines.txt)
    "dg": ("sdodgelist", ("SHOT_DODGE",)),
    "pb": ("pblist", ("POWER_BAND",)),
    "x0": ("sx0list", ("SHIELD_EXIT0",)),
    "mtx0": ("slistadd,sx0list", ("SHIELD_ADD", "SHIELD_EXIT0")),
    "mtmv": ("slistadd,smovelist", ("SHIELD_ADD", "SHIELD_MOVE")),
    "mtty": ("slistadd,stinylist", ("SHIELD_ADD", "SHIELD_TINY")),  # shield list plus SHIELD-33 tiny-shot waves
    "mv": ("smovelist", ("SHIELD_MOVE",)),
    "md": ("slistdrop", ("SHIELD_DROP",)),
    "pk": ("pcaplist", ("POWER_CAP",)),  # POW-18 0.2 duel power cap
    "vj": ("vjlist", ("VEL_JITTER",)),
    "sb": ("sblist", ("SPEED_BAND",)),
    "dn": ("dplist", ("DIST_PIN",)),  # dplist builds suffix dn (#891); dp is sdplanlist's
    "hp": ("hplist", ("HARD_PIN",)),  # MOVE-79 hard distance pin, lines as dn's (dist-pin-lines.txt)
    "ct": ("cslist", ("CONTACT_SLIDE",)),  # MOVE-78 contact slide
    "kl": ("sklist", ("SURF_KEY",)),
    "rh": ("rhlist", ("RAM_HEAVY",)),
    "rwl": ("rwlist", ("RAM_WAIT",)),
    "rf": ("rflist", ("RAM_FLEE",)),
    "rfn": ("rfanlist", ("RAM_FAN",)),
    "rbd": ("rbendlist", ("RAM_BEND",)),
    "rln": ("rlearnlist", ("RAM_LEARN",)),  # RAM-20 learned shot model
    "rkn": ("rknownlist", ("RAM_KNOWN",)),  # RAM-21 known rammer
    "rlnrkn": ("rlearnlist,rknownlist", ("RAM_LEARN", "RAM_KNOWN")),  # RAM-20 and RAM-21 together
    "pm": ("pmlist", ("PM_MIMIC",)),  # MOVE-56 pattern-matcher mimic
    "pmx": ("pmxlist", ("PM_MEGAS",)),  # MOVE-58 cw.megas-form pattern-matcher mimic
    "qw": ("aimwlist", ("AIM_WEIGHT",)),  # MOVE-67 per-opponent aim weight 1.0
    "hof": ("hoflist", ("HEAD_ON_FLOOR",)),  # MOVE-71 per-opponent head-on floor
    "fgl": ("fglist", ("FREE_GUN_LIST",)),  # GUN-12 per-opponent free gun
    "cpl": ("copylist", ("COPY_LIST",)),  # COPY-2 per-opponent bred gun copy
    "ty": ("stinylist", ("SHIELD_TINY",)),  # SHIELD-33 tiny-shot shield waves
    "ta": ("tinyauto", ()),  # SHIELD-41 tiny-shot waves after three sub-0.1 hits, field-wide
    "kb": ("sbklist", ("SHIELD_BREAK",)),  # SHIELD-27 close-start break-off
    "ky": ("syldlist", ("SHIELD_YIELD",)),  # SHIELD-35 close-range yield
    "mtky": ("slistadd,syldlist", ("SHIELD_ADD", "SHIELD_YIELD")),  # shield list add plus SHIELD-35 close-range yield
    "or": ("orlist", ("STEADY_ORBIT",)),
    "sp2": ("sdplanlist", ("SHOT_DODGE_PLAN",)),
    "fgp": ("fgaplist", ("FIRE_GAP",)),  # POW-21 per-opponent least gap between real shots (fire-gap-lines.txt)
    "gmx": ("gmxlist", ("GUN_MIX",)),  # GUN-30 per-opponent main and anti-surfer gun mix
    "hfl": ("hfllist", ("HOLD_FLAT",)),  # MOVE-90 per-opponent flattener while the fire gap holds (needs an fgp line)
    "rs": ("rslist", ("REGIME_SWITCH",)),  # MOVE-80 per-opponent movement regimes (regime-switch-lines.txt)
    "sgf": ("sgflist", ("STATIC_GF",)),  # GUN-28 per-opponent static guess-factor gun (static-gf-lines.txt)
    "rb": ("srblist", ("SHIELD_BAIL",)),  # SHIELD-36 round bail from the stay
    "rbx4": ("srblist,sx4list", ("SHIELD_BAIL", "SHIELD_EXIT4")),  # SHIELD-36 round bail with SHIELD-19's 400 exit
    "sfi": ("sfirelist", ("SHIELD_FIRE",)),  # SHIELD-40 per-opponent shield fire (hold lifted)
    "sfr": ("slistadd,sx4list,srblist,sfirelist", ("SHIELD_ADD", "SHIELD_EXIT4", "SHIELD_BAIL", "SHIELD_FIRE")),  # shield list, SHIELD-19 exit at 400, SHIELD-36 bail, SHIELD-40 fire
    "stp": ("ssteplist", ("SHIELD_STEP",)),  # SHIELD-38 per-opponent shield step aside (shield-step-lines.txt)
    "td": ("tdrop", ("LINE_DROP",)),  # line audit: the robot's shipped line leaves its table (td-lines file)
}

# POW-20: a power-band pick carries its fitted line ("m20 m40 m60 m80 name") from this file, so pb.list
# holds whole lines rather than names.
PB_LINES = os.environ.get("LOCK_PB_LINES") or os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "plans", "power-band-lines.txt")


def _pb_name(line):
    p = line.strip().split(" ", 4)
    return p[4] if len(p) == 5 else line.strip()


def _pb_lines(names):
    lines = {_pb_name(l): l.strip() for l in open(PB_LINES) if l.strip() and not l.startswith("#")}
    missing = [n for n in names if n not in lines]
    if missing:
        raise SystemExit("lock_prep: no power-band line for %s in %s" % (", ".join(missing), PB_LINES))
    return [lines[n] for n in names]


# DIST-4: a distance-pin pick carries its pinned distance ("px name") from this file, so dp.list holds whole lines.
DP_LINES = os.environ.get("LOCK_DP_LINES") or os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "plans", "dist-pin-lines.txt")


def _dp_name(line):
    p = line.strip().split(" ", 1)
    return p[1] if len(p) == 2 else line.strip()


def _dp_lines(names):
    lines = {_dp_name(l): l.strip() for l in open(DP_LINES) if l.strip() and not l.startswith("#")}
    missing = [n for n in names if n not in lines]
    if missing:
        raise SystemExit("lock_prep: no distance-pin line for %s in %s" % (", ".join(missing), DP_LINES))
    return [lines[n] for n in names]


# SKEY-2: a surf-key pick carries its fitted key ("m1 ... m9 bw name") from this file, so kl.list holds whole lines.
KL_LINES = os.environ.get("LOCK_KL_LINES") or os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "plans", "surf-key-lines.txt")


def _kl_name(line):
    p = line.strip().split(" ", 10)
    return p[10] if len(p) == 11 else line.strip()


def _kl_lines(names):
    lines = {_kl_name(l): l.strip() for l in open(KL_LINES) if l.strip() and not l.startswith("#")}
    missing = [n for n in names if n not in lines]
    if missing:
        raise SystemExit("lock_prep: no surf-key line for %s in %s" % (", ".join(missing), KL_LINES))
    return [lines[n] for n in names]


# COPY-2: a copy pick carries its bred genome ("genome name", as copy_breed.py --lines writes it) from this file,
# so cpl.list holds whole lines.
CPL_LINES = os.environ.get("LOCK_CPL_LINES") or os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "plans", "copy-lines.txt")


def _cpl_name(line):
    p = line.strip().split(" ", 1)
    return p[1] if len(p) == 2 else line.strip()


def _cpl_lines(names):
    lines = {_cpl_name(l): l.strip() for l in open(CPL_LINES) if l.strip() and not l.startswith("#")}
    missing = [n for n in names if n not in lines]
    if missing:
        raise SystemExit("lock_prep: no copy line for %s in %s" % (", ".join(missing), CPL_LINES))
    return [lines[n] for n in names]


# A card whose line for a robot differs from an earlier card's sets LOCK_<KIND>_LINES to its own file, so rerunning
# the earlier card still builds the earlier line (the shared files keep one line per robot name).
# POW-21: a fire-gap pick carries its gap in ticks ("ticks name") from this file, so fgp.list holds whole lines.
FG_LINES = os.environ.get("LOCK_FG_LINES") or os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "plans", "fire-gap-lines.txt")


def _fg_lines(names):
    lines = {_dp_name(l): l.strip() for l in open(FG_LINES) if l.strip() and not l.startswith("#")}
    missing = [n for n in names if n not in lines]
    if missing:
        raise SystemExit("lock_prep: no fire-gap line for %s in %s" % (", ".join(missing), FG_LINES))
    return [lines[n] for n in names]


# SHIELD-38: a shield-step pick carries its step in px ("px name") from this file, so stp.list holds whole lines.
ST_LINES = os.environ.get("LOCK_ST_LINES") or os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "plans", "shield-step-lines.txt")


def _st_lines(names):
    lines = {_dp_name(l): l.strip() for l in open(ST_LINES) if l.strip() and not l.startswith("#")}
    missing = [n for n in names if n not in lines]
    if missing:
        raise SystemExit("lock_prep: no shield-step line for %s in %s" % (", ".join(missing), ST_LINES))
    return [lines[n] for n in names]



# MOVE-80: a regime-switch pick carries its regime length ("ticks name") from this file, so rs.list holds whole lines.
RS_LINES = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "plans", "regime-switch-lines.txt")


def _rs_lines(names):
    lines = {_dp_name(l): l.strip() for l in open(RS_LINES) if l.strip() and not l.startswith("#")}
    missing = [n for n in names if n not in lines]
    if missing:
        raise SystemExit("lock_prep: no regime-switch line for %s in %s" % (", ".join(missing), RS_LINES))
    return [lines[n] for n in names]


# Line audit: a drop pick carries the line it removes ("method<TAB>entry", as tdrop reads it) from this file, so
# td.list holds whole lines; the robot is the entry without its leading numbers.
TD_LINES = os.environ.get("LOCK_TD_LINES") or os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "plans", "line-drop-lines.txt")


def _td_name(line):
    entry = line.rstrip("\n").split("\t", 1)[-1].strip()
    return re.sub(r"^(-?[0-9.]+ )+", "", entry)


def _td_lines(names):
    lines = {}
    for l in open(TD_LINES):
        if l.strip() and not l.startswith("#"):
            lines.setdefault(_td_name(l), []).append(l.rstrip("\n"))
    missing = [n for n in names if n not in lines]
    if missing:
        raise SystemExit("lock_prep: no line-drop line for %s in %s" % (", ".join(missing), TD_LINES))
    return [x for n in names for x in lines[n]]


# GUN-28: a static-gf pick carries its wave count ("waves name") from this file, so sgf.list holds whole lines.
SGF_LINES = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "plans", "static-gf-lines.txt")


def _sgf_lines(names):
    lines = {_dp_name(l): l.strip() for l in open(SGF_LINES) if l.strip() and not l.startswith("#")}
    missing = [n for n in names if n not in lines]
    if missing:
        raise SystemExit("lock_prep: no static-gf line for %s in %s" % (", ".join(missing), SGF_LINES))
    return [lines[n] for n in names]


def _list_lines(arm, names):
    return (_pb_lines(names) if arm == "pb" else _dp_lines(names) if arm in ("dn", "hp") else _kl_lines(names) if arm == "kl"
            else _cpl_lines(names) if arm == "cpl" else _fg_lines(names) if arm == "fgp" else _td_lines(names) if arm == "td"
            else _sgf_lines(names) if arm == "sgf" else _rs_lines(names) if arm == "rs" else _st_lines(names) if arm == "stp" else names)


def _list_name(arm, line):
    return (_pb_name(line) if arm == "pb" else _dp_name(line) if arm in ("dn", "hp") else _kl_name(line) if arm == "kl"
            else _cpl_name(line) if arm == "cpl" else _dp_name(line) if arm in ("fgp", "rs", "stp", "sgf") else _td_name(line) if arm == "td"
            else line.strip())


def main(pick, panel, base_arms, outdir):
    os.makedirs(outdir, exist_ok=True)
    picks = {}
    cfgs = {}
    for line in (open(pick) if os.path.exists(pick) else []):
        p = line.rstrip("\n").split("\t")
        if len(p) >= 2 and p[0].strip() and not line.startswith("#") and p[1] in LEVERS:
            picks.setdefault(p[1], []).append(p[0].strip())
        elif len(p) >= 3 and p[0].strip() and not line.startswith("#") and p[1].strip() and "=" in p[2]:
            # a config arm (CONF-1): column 3 holds the robot's settings, e.g. mov.dist=300
            picks.setdefault(p[1].strip(), []).append(p[0].strip())
            cfgs.setdefault(p[1].strip(), []).append("%s %s" % (p[2].strip(), p[0].strip()))
    picked = {n for ns in picks.values() for n in ns}
    rows = [l for l in open(panel) if not l.startswith("#") and l.split("|")[0].strip() in picked]
    with open(os.path.join(outdir, "picks-panel.txt"), "w") as f:
        f.writelines(rows)
    arms = [l for l in open(base_arms) if l.strip() and not l.startswith("#")]
    keep = [l for l in arms if l.split("|")[0].strip() in ("c", "aa") or l.split("|")[0].strip() in picks]
    with open(os.path.join(outdir, "lock.arms"), "w") as f:
        f.write("# Lock arms: c, aa and the arms with picks in %s.\n" % pick)
        f.writelines(keep)
    with open(os.path.join(outdir, "build.sh"), "w") as f:
        f.write("set -e\n")
        for arm in sorted(picks):
            path = os.path.join(outdir, arm + ".list")
            with open(path, "w") as g:
                g.write("".join(n + "\n" for n in _list_lines(arm, picks[arm])))
            if arm in cfgs:
                cpath = os.path.join(outdir, arm + ".cfg")
                with open(cpath, "w") as g:
                    g.write("".join(c + "\n" for c in cfgs[arm]))
                # cx (SHIELD-42): the robot joins the shield list and takes a shd.cross=1 line, so the build is slistadd,cfglist
                add = "SHIELD_ADD=%s " % path.replace(os.sep, "/") if arm == "cx" else ""
                # kykz: the robot's config line plus SHIELD-35's close-range yield (jar suffix ky then kz)
                yld = "SHIELD_YIELD=%s " % path.replace(os.sep, "/") if arm in ("kykz", "kbkz") else ""
                # kbkz: config line plus SHIELD-27's close-start break and SHIELD-35's yield (jar suffix kb, ky, then kz)
                brk = "SHIELD_BREAK=%s " % path.replace(os.sep, "/") if arm == "kbkz" else ""
                flav = "sbklist,syldlist,cfglist" if brk else "slistadd,cfglist" if add else "syldlist,cfglist" if yld else "cfglist"
                f.write("%s%s%sCONFIG=%s CONFIG_SUFFIX=%s bash ./build-ablation.sh %s\n" % (add, yld, brk, cpath.replace(os.sep, "/"), "kz" if yld else arm, flav))
                continue
            flavours, envs = LEVERS[arm]
            paths = {}
            for e in envs:
                if e == "POWER_BAND" and arm != "pb":
                    # a stacked arm's bands come from power-band-lines.txt, its other lists stay plain names
                    paths[e] = os.path.join(outdir, arm + "-pb.list")
                    with open(paths[e], "w") as g:
                        g.write("".join(n + "\n" for n in _pb_lines(picks[arm])))
                else:
                    paths[e] = path
            f.write("%s bash ./build-ablation.sh %s\n" % (" ".join("%s=%s" % (e, paths[e].replace(os.sep, "/")) for e in envs), flavours))
    print("lock_prep: %d robots, arms %s" % (len(rows), ",".join(sorted(picks)) or "none"))
    return 0


def restrict(arms_tsv, outdir, out):
    lists = {}
    current = {l.split("|")[0].strip() for l in open(os.path.join(outdir, "lock.arms")) if l.strip() and not l.startswith("#")}
    for fn in sorted(os.listdir(outdir)):
        if not fn.endswith(".list") or fn.endswith("-pb.list") or fn[:-5] not in current:
            continue
        arm = fn[:-5]
        path = os.path.join(outdir, fn)
        lists[arm] = {_list_name(arm, l) for l in open(path) if l.strip()}
    kept = 0
    with open(arms_tsv) as f, open(out, "w") as g:
        head = f.readline()
        g.write(head)
        cols = head.rstrip("\n").split("\t")
        ai, oi = cols.index("arm"), cols.index("opponent")
        for line in f:
            p = line.rstrip("\n").split("\t")
            if p[ai] in ("c", "aa") or p[oi] in lists.get(p[ai], ()):
                g.write(line)
                kept += 1
    print("lock_prep: kept %d rows" % kept)
    return 0


if __name__ == "__main__":
    if sys.argv[1:2] == ["--restrict"]:
        sys.exit(restrict(*sys.argv[2:5]))
    sys.exit(main(*sys.argv[1:5]))
