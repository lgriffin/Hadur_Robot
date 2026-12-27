#!/bin/sh
# Run the bench's top-20 set (or another set) locally, with the host's own CPU and parallel
# count (issue #102).
#
#   ./bench-top20.sh
#   ./bench-top20.sh --seeds 10 --parallel 8
#   ./bench-top20.sh --baseline /path/hadur2.Hadur_3.7.jar --baseline-robot "hadur2.Hadur 3.7" --seeds 5
#
# Builds the robot jar (unless --skip-build), fetches the set's opponent jars (unless
# --skip-fetch), then runs hadur.bench.Bench with --set, --seeds, --rounds, --parallel and,
# when given, --robot-jar, --robot, --baseline/--baseline-robot and --cpu-constant. The main
# report goes to --report and one report per opponent goes under --per-opponent. The
# exec:java command is printed before it runs, and the script exits with the bench's own
# exit code.
#
# Options (all optional):
#   --set FILE             opponent set file, default top20.txt
#   --seeds N              battles per opponent, default 5
#   --seed-base B          engine seeds are B+1..B+N, fresh ones for a confirmation run (BENCH-72)
#   --unseeded             no -DRANDOMSEED, as the rumble client runs battles; seeds are labels (BENCH-76)
#   --rounds N              rounds per battle, default 35
#   --parallel N|auto      battles at once, default auto: the queue runner's width (HADUR_BENCH_WORKERS_DUEL),
#                          else hostprofile.py's (12 on the PC, fewer on a smaller machine; BENCH-105),
#                          else a quarter of the logical cores, floored, min 1
#   --robot-jar FILE       the robot jar (bench default follows robot.release)
#   --robot NAME           the robot's name as Robocode lists it
#   --baseline FILE        a baseline jar for a paired A/B run (needs --baseline-robot)
#   --baseline-robot NAME  the baseline robot's name, distinct from --robot
#   --cpu-constant NANOS|auto|live  pin robocode.cpu.constant in every worker home; live = the turn time that
#                          matched LiteRumble (BENCH-245, 1v1 PC cards use it); auto takes the host's
#                          (HADUR_BENCH_CPU_CONSTANT, else hostprofile.py), or calibrates when none is known
#   --label NAME           used in the default --out, --report and --per-opponent, default top20
#   --out DIR              working directory, default work/<label>-<timestamp>
#   --report FILE          also write the report there, default ../docs/bench/local/<date>_<label>.md
#   --per-opponent DIR     one report per opponent, default ../docs/bench/local/<date>_<label>
#   --child-heap SIZE      cap each battle JVM's heap (-Xmx), default 2G, `none` for no cap; --child-cpus N sets the processors each is told it has
#   --force-memory         start even when the memory check says the run will not fit in free memory
#   --repeat K             fight each (jar, opponent, seed) K times and print the score-share SD (BENCH-53); writes repeat.tsv
#   --cold-warm            fight each seed cold, then warm on the shelf the cold battle left (BENCH-54); writes cold-warm.tsv
#   --retries N            run a failed battle again up to N times (BENCH-55), Bench default 1
#   --field WxH            the arena, e.g. 1000x1000, Bench default for the mode
#   --publish              after a finished run, add its analysis to the project site (or HADUR_BENCH_PUBLISH=1); never changes the exit code
#   --dry-run              print what would be built, fetched and run, and run nothing
#   --skip-build           skip `mvn package` at the repo root
#   --skip-fetch           skip fetching the set's opponent jars
#   --engine VERSION       run the battles on this Robocode release from Maven Central; default the bench pom's,
#                          1.12.0, the live clients' engine (BENCH-267)
#   --keep-broken          keep the robots the engine's broken list names (broken-1.12.0.txt, or broken-1.11.2.txt
#                          on a 1.11.x engine, where it is refused); they fail to load, so this is for load checks
#   --arms FILE            a multi-arm run (BENCH-92): every arm in FILE (label | robot | jar) on every
#                          opponent and seed, in a shuffled order; writes arms.tsv. Replaces --robot/--baseline
#   --pin                  bind each battle JVM to its worker's own processors (BENCH-93)
#   --no-resume            a multi-arm rerun fights every battle again (BENCH-95: by default it reads
#                          back the battles a stopped run into the same --out already finished)
#   --pin-offset N         processors left to the OS and the runner before worker 1's, Bench default 2
#   --no-truth-log         duel battles write no truth.log.gz (BENCH-97: ~10% faster on strong pairings,
#                          5-6 MB less disk a battle; only the offline data/tools scripts read it)
#   --shuffle-jobs         with --arms, fight the (opponent, seed) jobs in a seeded random order (BENCH-128),
#                          so a run cut short is a fair sample of the panel and the queue's watch can read it
#   --failed-ok            with --arms, exit 0 when fewer than 1 battle in 20 failed (BENCH-187): a robot that
#                          will not load leaves failed rows, which the readers skip, instead of failing the step
#                          (BENCH-265); an opponent whose jar is missing (an archive 404) is dropped and logged
set -u

HERE=$(cd "$(dirname "$0")" && pwd)
cd "$HERE" || exit 1

SET="top20.txt"
SEEDS=5
ROUNDS=35
PARALLEL=0
ROBOT_JAR=""
ROBOT=""
BASELINE=""
BASELINE_ROBOT=""
CPU_CONSTANT="live"   # BENCH-611: the live turn time unless a run says otherwise; auto restores the host calibration
LABEL="top20"
OUT=""
REPORT=""
PER_OPPONENT=""
SKIP_BUILD=0
SKIP_FETCH=0
REPEAT=""
COLD_WARM=0
RETRIES=""
FIELD=""
DRY_RUN=0
PUBLISH=0
if [ "${HADUR_BENCH_PUBLISH:-}" = "1" ]; then PUBLISH=1; fi
ENGINE=""
CHILD_HEAP=""
CHILD_CPUS=""
SEED_BASE=""
UNSEEDED=0
FORCE_MEMORY=0
ARMS=""
PIN=0
RESUME=1
PIN_OFFSET=""
TRUTH_LOG=1
SHUFFLE_JOBS=0
FAILED_OK=0
KEEP_BROKEN=0

while [ $# -gt 0 ]; do
    case "$1" in
        --set) SET="${2:?--set needs a file}"; shift 2 ;;
        --seeds) SEEDS="${2:?--seeds needs a number}"; shift 2 ;;
        --seed-base) SEED_BASE="${2:?--seed-base needs a number}"; shift 2 ;;
        --unseeded) UNSEEDED=1; shift ;;
        --rounds) ROUNDS="${2:?--rounds needs a number}"; shift 2 ;;
        --parallel) PARALLEL="${2:?--parallel needs a number}"; shift 2 ;;
        --robot-jar) ROBOT_JAR="${2:?--robot-jar needs a file}"; shift 2 ;;
        --robot) ROBOT="${2:?--robot needs a name}"; shift 2 ;;
        --baseline) BASELINE="${2:?--baseline needs a jar}"; shift 2 ;;
        --baseline-robot) BASELINE_ROBOT="${2:?--baseline-robot needs a name}"; shift 2 ;;
        --cpu-constant) CPU_CONSTANT="${2:?--cpu-constant needs nanoseconds}"; shift 2 ;;
        --label) LABEL="${2:?--label needs a name}"; shift 2 ;;
        --out) OUT="${2:?--out needs a directory}"; shift 2 ;;
        --report) REPORT="${2:?--report needs a file}"; shift 2 ;;
        --per-opponent) PER_OPPONENT="${2:?--per-opponent needs a directory}"; shift 2 ;;
        --skip-build) SKIP_BUILD=1; shift ;;
        --skip-fetch) SKIP_FETCH=1; shift ;;
        --repeat) REPEAT="${2:?--repeat needs a number}"; shift 2 ;;
        --cold-warm) COLD_WARM=1; shift ;;
        --retries) RETRIES="${2:?--retries needs a number}"; shift 2 ;;
        --field) FIELD="${2:?--field needs WIDTHxHEIGHT}"; shift 2 ;;
        --dry-run) DRY_RUN=1; shift ;;
        --publish) PUBLISH=1; shift ;;
        --child-heap) CHILD_HEAP="${2:?--child-heap needs a size such as 2G, or none}"; shift 2 ;;
        --child-cpus) CHILD_CPUS="${2:?--child-cpus needs a number}"; shift 2 ;;
        --force-memory) FORCE_MEMORY=1; shift ;;
        --engine) ENGINE="${2:?--engine needs a Robocode version}"; shift 2 ;;
        --keep-broken) KEEP_BROKEN=1; shift ;;
        --arms) ARMS="${2:?--arms needs a file}"; shift 2 ;;
        --pin) PIN=1; shift ;;
        --no-resume) RESUME=0; shift ;;
        --pin-offset) PIN_OFFSET="${2:?--pin-offset needs a number}"; shift 2 ;;
        --no-truth-log) TRUTH_LOG=0; shift ;;
        --shuffle-jobs) SHUFFLE_JOBS=1; shift ;;
        --failed-ok) FAILED_OK=1; shift ;;
        -h|--help) sed -n '2,/^set -u$/p' "$0" | sed '$d' | sed 's/^# \{0,1\}//'; exit 0 ;;
        *) echo "unknown option: $1" >&2; exit 2 ;;
    esac
done

if [ -n "$BASELINE" ] && [ -z "$BASELINE_ROBOT" ]; then
    echo "--baseline needs --baseline-robot too" >&2
    exit 2
fi

# --keep-broken keeps the engine's broken list (BENCH-267: broken-1.12.0.txt on the default 1.12.0, the few robots
# 1.12.0 rejects). On a 1.11.x engine the list's robots cannot load at all, so it is refused there.
# Same rule as Broken.file: 1.0 to 1.11.x read broken-1.11.2.txt.
case "$ENGINE" in
    1.[0-9]|1.[0-9].*|1.10|1.10.*|1.11|1.11.*)
        if [ "$KEEP_BROKEN" -eq 1 ]; then
            echo "--keep-broken cannot run on $ENGINE, which will not load broken-1.11.2.txt's robots (drop --engine: the default is 1.12.0)" >&2; exit 2
        fi ;;
esac
HERE_DIR=$(cd "$(dirname "$0")" && pwd)
PYTHON=$(command -v python3 || command -v python || true)
if [ "$PARALLEL" = "auto" ] || [ "$PARALLEL" = "0" ]; then
    PARALLEL="${HADUR_BENCH_WORKERS_DUEL:-}"
    if [ -z "$PARALLEL" ] && [ -n "$PYTHON" ]; then PARALLEL=$("$PYTHON" "$HERE_DIR/hostprofile.py" --get duel 2>/dev/null | tr -d '\r'); fi
    if [ -z "$PARALLEL" ]; then
        CORES=$(nproc 2>/dev/null || sysctl -n hw.ncpu 2>/dev/null || echo 2)
        PARALLEL=$((CORES / 4))
        if [ "$PARALLEL" -lt 1 ]; then PARALLEL=1; fi
    fi
    echo "parallel $PARALLEL (auto)"
fi
if [ "$CPU_CONSTANT" = "auto" ]; then
    CPU_CONSTANT="${HADUR_BENCH_CPU_CONSTANT-}"
    if [ -z "${HADUR_BENCH_CPU_CONSTANT+x}" ] && [ -n "$PYTHON" ]; then CPU_CONSTANT=$("$PYTHON" "$HERE_DIR/hostprofile.py" --get cpu-constant 2>/dev/null | tr -d '\r'); fi
    echo "cpu constant ${CPU_CONSTANT:-calibrated by the engine} (auto)"
fi

# --dry-run prints each build, fetch and run step instead of running it.
step() {
    if [ "$DRY_RUN" -eq 1 ]; then
        echo "dry run, would run: $*"
        return 0
    fi
    "$@"
}

STAMP=$(date +%Y%m%d-%H%M%S)
if [ -z "$OUT" ]; then OUT="work/$LABEL-$STAMP"; fi
DAY=$(date +%Y-%m-%d)
if [ -z "$REPORT" ]; then REPORT="../docs/bench/local/${DAY}_${LABEL}.md"; fi
if [ -z "$PER_OPPONENT" ]; then PER_OPPONENT="../docs/bench/local/${DAY}_${LABEL}"; fi

if [ "$SKIP_BUILD" -eq 0 ]; then
    echo "mvn -q package -DskipTests -Dmaven.javadoc.skip (repo root)"
    (cd .. && step mvn -q package -DskipTests -Dmaven.javadoc.skip)
    status=$?
    if [ "$status" -ne 0 ]; then exit "$status"; fi
fi

if [ "$SKIP_FETCH" -eq 0 ]; then
    echo "./fetch-opponents.sh --set $SET"
    step ./fetch-opponents.sh --set "$SET"
    status=$?
    if [ "$status" -ne 0 ]; then exit "$status"; fi
fi

ARGS="--set $SET --seeds $SEEDS --rounds $ROUNDS --parallel $PARALLEL --out $OUT --report $REPORT --per-opponent $PER_OPPONENT"
if [ -n "$ROBOT_JAR" ]; then ARGS="$ARGS --robot-jar $ROBOT_JAR"; fi
if [ -n "$ROBOT" ]; then ARGS="$ARGS --robot \"$ROBOT\""; fi
if [ -n "$BASELINE" ]; then ARGS="$ARGS --baseline $BASELINE --baseline-robot \"$BASELINE_ROBOT\""; fi
if [ -n "$CPU_CONSTANT" ]; then ARGS="$ARGS --cpu-constant $CPU_CONSTANT"; fi
if [ -n "$SEED_BASE" ]; then ARGS="$ARGS --seed-base $SEED_BASE"; fi
if [ "$UNSEEDED" -eq 1 ]; then ARGS="$ARGS --unseeded true"; fi
if [ -n "$REPEAT" ]; then ARGS="$ARGS --repeat $REPEAT"; fi
if [ "$COLD_WARM" -eq 1 ]; then ARGS="$ARGS --cold-warm true"; fi
if [ -n "$RETRIES" ]; then ARGS="$ARGS --retries $RETRIES"; fi
if [ -n "$FIELD" ]; then ARGS="$ARGS --field $FIELD"; fi
if [ -n "$CHILD_HEAP" ]; then ARGS="$ARGS --child-heap $CHILD_HEAP"; fi
if [ -n "$CHILD_CPUS" ]; then ARGS="$ARGS --child-cpus $CHILD_CPUS"; fi
if [ "$FORCE_MEMORY" -eq 1 ]; then ARGS="$ARGS --force-memory true"; fi
if [ -n "$ARMS" ]; then ARGS="$ARGS --arms $ARMS"; fi
if [ "$PIN" -eq 1 ]; then ARGS="$ARGS --pin true"; fi
if [ "$RESUME" -eq 0 ]; then ARGS="$ARGS --resume false"; fi
if [ -n "$PIN_OFFSET" ]; then ARGS="$ARGS --pin-offset $PIN_OFFSET"; fi
if [ "$TRUTH_LOG" -eq 0 ]; then ARGS="$ARGS --truth-log false"; fi
if [ "$SHUFFLE_JOBS" -eq 1 ]; then ARGS="$ARGS --job-order shuffled"; fi
if [ "$FAILED_OK" -eq 1 ]; then ARGS="$ARGS --failed-ok true"; fi
if [ "$KEEP_BROKEN" -eq 1 ]; then ARGS="$ARGS --keep-broken true"; fi

# The engine is the bench's own Maven dependency, so another release is a property away;
# the bench's classpath file is rebuilt with it on this compile (issue #109).
ENGINE_PROP=""
if [ -n "$ENGINE" ]; then ENGINE_PROP="-Drobocode.version=$ENGINE"; fi

echo "mvn -q $ENGINE_PROP compile exec:java -Dexec.args=\"$ARGS\""
step mvn -q $ENGINE_PROP compile exec:java -Dexec.args="$ARGS"
code=$?

if [ "$DRY_RUN" -eq 1 ]; then echo "dry run: nothing was built, fetched or run"; exit 0; fi
echo "report: $REPORT"
echo "per-opponent reports: $PER_OPPONENT"

# --publish (or HADUR_BENCH_PUBLISH=1): add this run's analysis to the project site (issue #102).
# A failure here never changes the run's exit code.
if [ "$PUBLISH" -eq 1 ] && [ "$DRY_RUN" -eq 0 ] && [ "$code" -eq 0 ]; then
    PUB_PY=$(command -v python3 || command -v python || true)
    if [ -n "$PUB_PY" ]; then
        "$PUB_PY" ../data/tools/publish_run.py run --work "$OUT" --set "$SET" --label "$LABEL" || echo "publish failed; the run is unaffected" >&2
    else
        echo "publish skipped: python not found" >&2
    fi
fi
exit "$code"
