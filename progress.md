# Queue pc-late-exit-bh: progress

Updated 2026-12-26 11:01:39 PC time (11:01 UTC), runner pid 201504.

- `prep` done, exit 0 in 2 min
- `livematch` failed, exit 2 in 0 min
- `half` pending
- `quarter` pending
- `live` pending
- `read` pending
- `pr` pending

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

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 977 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 964 h before this step started: check it is not stale

### Queue log (last lines)

```
10:59:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
10:59:36 start prep
10:59:40 progress pushed to origin claude/pc-late-exit-bh-progress (every 15 min)
11:01:34 prep exit=0 in 117 s
11:01:34 start livematch
11:01:34 watching livematch: 3 stop rule(s)
11:01:39 livematch exit=2 in 4 s
11:01:39   livematch: mvn -q  compile exec:java -Dexec.args="--set panel-r31.txt --seeds 4 --rounds 35 --parallel 16 --out work/pc-late-exit-bh-livematch --report ../docs/bench/local/2026-12-26_pc-late-exit-bh-livematch.md --per-opponent ../docs/bench/local/2026-12-26_pc-late-exit-bh-livematch --cpu-constant live --seed-
11:01:39   livematch: memory: 16 battle JVMs with heap 2G need about 37568 MB but only 35221 MB is free and a run may plan to use 70% of it. Try --parallel 10, a smaller --child-heap, or --force-memory true to go anyway
11:01:39   livematch: refusing to start: 16 battle JVMs with heap 2G need about 37568 MB but only 35221 MB is free and a run may plan to use 70% of it. Try --parallel 10, a smaller --child-heap, or --force-memory true to go anyway
11:01:39   livematch: report: ../docs/bench/local/2026-12-26_pc-late-exit-bh-livematch.md
11:01:39   livematch: per-opponent reports: ../docs/bench/local/2026-12-26_pc-late-exit-bh-livematch
```
