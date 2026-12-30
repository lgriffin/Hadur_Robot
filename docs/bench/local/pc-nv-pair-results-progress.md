# Queue pc-nv-pair: progress

Updated 2026-12-25 20:43:14 PC time (20:43 UTC), runner pid 164276.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` skipped
- `pr` skipped

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 904 battles/h, about 0 min left (ends ~20:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 6.2, last 100 7.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.21 | - | - | - | 11.6 |
| bb | 124 | 0 | 83.71 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 963 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 950 h before this step started: check it is not stale

### scan

**71 of 72 battles** (99%), 0 failed. Running 7 min, 628 battles/h, about 0 min left (ends ~20:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 71 7.7, last 71 7.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 27.11 | - | - | - | 6.9 |
| aa | 23 | 0 | 26.52 | -0.59 (1 robots) | - | - | 6.6 |
| pr | 24 | 0 | 40.46 | +13.64 (1 robots) | - | - | 9.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.59 pts over 1 robots; 1% band ±2.41 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 71 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 6.8 a battle over the last 24 (first 24: 8.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
20:36:26 livematch exit=0 in 987 s
20:36:26 start scan
20:36:26 watching scan: 4 stop rule(s)
```
