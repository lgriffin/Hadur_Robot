# Queue pc-lines-zj: progress

Updated 2026-12-26 14:26:17 PC time (14:26 UTC), runner pid 860.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1133 battles/h, about 0 min left (ends ~14:26 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.9, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.82 | - | - | - | 11.5 |
| bb | 123 | 0 | 83.94 | +0.33 (31 robots) | ±0.05 | +0.25 .. +0.42 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 981 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 968 h before this step started: check it is not stale

### Queue log (last lines)

```
10:59:27   livematch: refusing to start: 16 battle JVMs with heap 2G need about 37568 MB but only 35298 MB is free and a run may plan to use 70% of it. Try --parallel 10, a smaller --child-heap, or --force-memory true to go anyway
10:59:27   livematch: report: ../docs/bench/local/2026-12-26_pc-lines-zj-livematch.md
10:59:27   livematch: per-opponent reports: ../docs/bench/local/2026-12-26_pc-lines-zj-livematch
10:59:29 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2758
10:59:29 skip scan (after livematch, which has not finished exit=0)
10:59:29 skip read (after scan, which has not finished exit=0)
10:59:29 skip pr (after read, which has not finished exit=0)
10:59:29 ALLDONE
14:11:09 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:11:09 start prep
14:11:12 progress pushed to origin claude/pc-lines-zj-progress (every 15 min)
14:13:18 prep exit=0 in 129 s
14:13:18 start livematch
14:13:18 watching livematch: 3 stop rule(s)
14:14:11 progress livematch: 32/248 (13%) battles, 2203/h, ETA 6 min, 0 failed, skips 6.8/battle (last 100), bb +0.34
```
