# Queue pc-nv-pair: progress

Updated 2026-12-25 14:48:08 PC time (14:48 UTC), runner pid 171920.

- `prep` done, exit 0 in 2 min
- `livematch` failed, exit 2 in 0 min
- `scan` skipped
- `read` skipped
- `pr` skipped

### livematch

**0 of 248 battles** (0%), 0 failed. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 0 | 0 | - | - | - | - | - |
| bb | 0 | 0 | - | - | - | - | - |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 248 battles unrun; every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 957 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 944 h before this step started: check it is not stale

### Queue log (last lines)

```
14:45:58 progress pushed to origin claude/pc-nv-pair-progress (every 15 min)
14:48:02 prep exit=0 in 126 s
14:48:02 start livematch
14:48:02 watching livematch: 3 stop rule(s)
14:48:06 livematch exit=2 in 4 s
14:48:06   livematch: mvn -q  compile exec:java -Dexec.args="--set panel-r31.txt --seeds 4 --rounds 35 --parallel 16 --out work/pc-nv-pair-livematch --report ../docs/bench/local/2026-12-25_pc-nv-pair-livematch.md --per-opponent ../docs/bench/local/2026-12-25_pc-nv-pair-livematch --cpu-constant live --seed-base 23950 --ch
14:48:06   livematch: memory: 16 battle JVMs with heap 2G need about 37568 MB but only 53399 MB is free and a run may plan to use 70% of it. Try --parallel 15, a smaller --child-heap, or --force-memory true to go anyway
14:48:06   livematch: refusing to start: 16 battle JVMs with heap 2G need about 37568 MB but only 53399 MB is free and a run may plan to use 70% of it. Try --parallel 15, a smaller --child-heap, or --force-memory true to go anyway
14:48:06   livematch: report: ../docs/bench/local/2026-12-25_pc-nv-pair-livematch.md
14:48:06   livematch: per-opponent reports: ../docs/bench/local/2026-12-25_pc-nv-pair-livematch
14:48:08 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2686
14:48:08 skip scan (after livematch, which has not finished exit=0)
14:48:08 skip read (after scan, which has not finished exit=0)
14:48:08 skip pr (after read, which has not finished exit=0)
14:48:08 ALLDONE
```
