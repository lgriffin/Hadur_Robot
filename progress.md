# Queue pc-nv-pair: progress

Updated 2026-12-25 20:35:09 PC time (20:35 UTC), runner pid 164276.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` skipped
- `read` skipped
- `pr` skipped

### livematch

**246 of 248 battles** (99%), 0 failed. Running 15 min, 973 battles/h, about 0 min left (ends ~20:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 6.2, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.18 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.71 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 963 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 950 h before this step started: check it is not stale

### Queue log (last lines)

```
14:48:06   livematch: memory: 16 battle JVMs with heap 2G need about 37568 MB but only 53399 MB is free and a run may plan to use 70% of it. Try --parallel 15, a smaller --child-heap, or --force-memory true to go anyway
14:48:06   livematch: refusing to start: 16 battle JVMs with heap 2G need about 37568 MB but only 53399 MB is free and a run may plan to use 70% of it. Try --parallel 15, a smaller --child-heap, or --force-memory true to go anyway
14:48:06   livematch: report: ../docs/bench/local/2026-12-25_pc-nv-pair-livematch.md
14:48:06   livematch: per-opponent reports: ../docs/bench/local/2026-12-25_pc-nv-pair-livematch
14:48:08 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2686
14:48:08 skip scan (after livematch, which has not finished exit=0)
14:48:08 skip read (after scan, which has not finished exit=0)
14:48:08 skip pr (after read, which has not finished exit=0)
14:48:08 ALLDONE
20:19:59 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:19:59 skip prep (already exit=0)
20:19:59 start livematch
20:19:59 watching livematch: 3 stop rule(s)
20:20:02 progress pushed to origin claude/pc-nv-pair-progress (every 15 min)
20:21:00 progress livematch: 28/248 (11%) battles, 1664/h, ETA 8 min, 0 failed, skips 6.6/battle (last 100), bb +0.25
```
