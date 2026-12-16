# Queue pc-nearmiss: progress

Updated 2026-12-16 00:14:37 PC time (00:14 UTC), runner pid 98748.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1127 battles/h, about 0 min left (ends ~23:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.8, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.72 | - | - | - | 10.1 |
| bb | 124 | 0 | 83.93 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.46 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 726 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 713 h before this step started: check it is not stale

### scan

**566 of 4032 battles** (14%), 0 failed. Running 28 min, 1197 battles/h, about 2.9 h left (ends ~03:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.2 overall, first 100 14.2, last 100 11.2; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 93 | 0 | 67.75 | - | - | - | 10.8 |
| aa | 93 | 0 | 67.58 | -0.17 (7 robots) | ±1.42 | -2.35 .. +2.00 | 10.9 |
| cp | 93 | 0 | 67.77 | +0.10 (7 robots) | ±2.17 | -3.22 .. +3.43 | 10.6 |
| tp | 92 | 0 | 68.20 | +0.54 (7 robots) | ±1.10 | -1.14 .. +2.22 | 10.5 |
| v3 | 97 | 0 | 67.68 | +0.02 (7 robots) | ±1.45 | -2.20 .. +2.24 | 13.2 |
| v15 | 98 | 0 | 66.98 | -0.68 (7 robots) | ±1.11 | -2.38 .. +1.02 | 11.3 |

APS = mean difference over the robots read x 7 panel robots / 7 pairings.
A/A: aa - c -0.17 pts over 7 robots; 1% band ±1.21 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 566 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.2 a battle over the last 24 (first 24: 19.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3466 battles unrun (about 2.9 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:29:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:29:15 start prep
23:29:18 progress pushed to origin claude/pc-nearmiss-progress (every 15 min)
23:33:02 prep exit=0 in 227 s
23:33:02 start livematch
23:33:02 watching livematch: 3 stop rule(s)
23:33:17 progress livematch: 1/248 (0%) battles, 256/h, ETA 58 min, 0 failed, skips 1.0/battle (last 100)
23:46:15 livematch exit=0 in 792 s
23:46:15 start scan
23:46:15 watching scan: 4 stop rule(s)
00:03:32 progress scan: 378/4032 (9%) battles, 1313/h, ETA 2.8 h, 0 failed, skips 10.6/battle (last 100), aa -1.14, cp -0.25, tp +0.10, v3 -0.20, v15 -0.65
```
