# Surfed-learner benchmark pool

Every movement, gun or power tweak is judged across the same pool, not only on the robot it was
diagnosed on. A gap found on one robot (by reading its code or its logs) is applied to the whole pool
and the pool decides.

| Panel | Robots | Use |
|---|---:|---|
| `panel-surfed-pool.txt` | 156 | the full pool: the robots the 11 Dec danger classes call surfed (learners that shoot at our surf). PC card form. |
| `panel-surfed-screen.txt` | 52 | every third robot of the pool by the 11 Dec damage-taken gap, so each gap size is represented. Cloud screen form. |

The pool keeps the 20 robots that already carry a banked line since 11 Dec: master includes the line, so a
tweak is read against the shipped robot and any interaction shows.

## Run (any box)

Arms: `c` master, `aa` its A/A copy, and the tweak (a jar or a config-line arm built as for any card).

    cd hadur-bench
    ./fetch-opponents.sh --set panel-surfed-screen.txt
    ./bench-top20.sh --skip-build --skip-fetch --rounds 35 --cpu-constant live --child-heap 2G --no-truth-log \
      --parallel 4 --failed-ok --set panel-surfed-screen.txt --seeds 6 --seed-base SEED --arms plans/NAME.arms \
      --out work/NAME --label NAME --shuffle-jobs
    python3 tools/pool_gate.py work/NAME/arms.tsv --panel panel-surfed-screen.txt --seeds 6 --arm x --out ../docs/bench/local/NAME-pool-gate.md

About 52 x 3 x 6 = 936 battles. A PC card uses `--set panel-surfed-pool.txt --seeds 12` (156 x 3 x 12 = 5,616
battles, `--parallel 16`) and the same gate with `--panel panel-surfed-pool.txt --seeds 12`. A rerun needs a new work directory and new seeds.

## Pooled gate (`tools/pool_gate.py`)

All of these, over robots read on every arm:

1. mean over robots of (tweak - c) and of (tweak - aa), each with a 95% bootstrap low end above 0;
2. at least 60% of robots positive against both controls;
3. worst tenth (mean of the lowest tenth of robots) not below the A/A copy's own worst tenth (aa - c) by
   more than 0.5 points. Noise alone puts that tenth below zero, so it is judged against A/A.

Exit 0 pass, 1 fail, 2 too thin to judge (a robot of the panel without every seed on every arm). A screen pass is a lead; credit follows the findings ledger's rule.
