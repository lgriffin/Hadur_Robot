# Queue pc-pow-bait: progress

Updated 2026-12-12 22:07:54 PC time (22:07 UTC), runner pid 132596.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 9 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 865 battles/h, about 0 min left (ends ~21:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 7.6, last 100 6.8; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.54 | - | - | - | 13.3 |
| bb | 62 | 0 | 83.23 | +0.30 (31 robots) | ±0.08 | +0.18 .. +0.42 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 652 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 639 h before this step started: check it is not stale

### scan

**326 of 336 battles** (97%), 0 failed. Running 46 min, 436 battles/h, about 1 min left (ends ~22:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.2 overall, first 100 8.3, last 100 8.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 47 | 0 | 41.59 | - | - | - | 8.0 |
| aa | 46 | 0 | 43.28 | +1.69 (2 robots) | ±0.19 | +1.40 .. +1.98 | 9.3 |
| b20 | 46 | 0 | 38.85 | -3.58 (2 robots) | ±0.49 | -4.34 .. -2.83 | 7.8 |
| b40 | 47 | 0 | 32.82 | -9.61 (2 robots) | ±5.95 | -18.72 .. -0.51 | 8.9 |
| b80 | 47 | 0 | 25.84 | -16.59 (2 robots) | ±6.28 | -26.21 .. -6.98 | 8.7 |
| r2 | 47 | 0 | 27.97 | -14.46 (2 robots) | ±0.95 | -15.92 .. -13.00 | 7.6 |
| r4 | 46 | 0 | 25.93 | -16.50 (2 robots) | ±1.78 | -19.23 .. -13.78 | 6.9 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +1.69 pts over 2 robots; 1% band ±1.71 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 326 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 7.6 a battle over the last 24 (first 24: 8.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 10 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:02:21 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:02:21 start prep
21:02:24 progress pushed to origin claude/pc-pow-bait-progress (every 15 min)
21:07:21 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:07:21 start prep
21:07:24 progress pushed to origin claude/pc-pow-bait-progress (every 15 min)
21:12:50 prep exit=0 in 328 s
21:12:50 start livematch
21:12:50 watching livematch: 3 stop rule(s)
21:13:23 progress livematch: 20/124 (16%) battles, 2144/h, ETA 3 min, 0 failed, skips 11.7/battle (last 100), bb +0.04
21:21:26 livematch exit=0 in 516 s
21:21:26 start scan
21:21:26 watching scan: 4 stop rule(s)
21:43:41 progress scan: 149/336 (44%) battles, 402/h, ETA 28 min, 0 failed, skips 8.0/battle (last 100), aa +0.41, b20 -0.80, b40 -9.11, b80 -18.38, r2 -13.05, r4 -15.93
```
