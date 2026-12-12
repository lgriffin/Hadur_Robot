# Queue pc-pow-bait: progress

Updated 2026-12-12 21:52:46 PC time (21:52 UTC), runner pid 132596.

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

**212 of 336 battles** (63%), 0 failed. Running 31 min, 424 battles/h, about 18 min left (ends ~22:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.2 overall, first 100 8.3, last 100 8.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 30 | 0 | 41.77 | - | - | - | 7.9 |
| aa | 30 | 0 | 42.82 | +1.05 (2 robots) | ±1.56 | -1.33 .. +3.44 | 9.4 |
| b20 | 32 | 0 | 39.41 | -2.87 (2 robots) | ±0.78 | -4.07 .. -1.68 | 7.9 |
| b40 | 28 | 0 | 33.40 | -8.88 (2 robots) | ±4.10 | -15.15 .. -2.60 | 9.2 |
| b80 | 31 | 0 | 24.67 | -17.62 (2 robots) | ±5.26 | -25.67 .. -9.57 | 8.0 |
| r2 | 29 | 0 | 28.52 | -13.76 (2 robots) | ±1.72 | -16.40 .. -11.12 | 7.6 |
| r4 | 32 | 0 | 25.95 | -16.33 (2 robots) | ±1.48 | -18.59 .. -14.07 | 7.5 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +1.05 pts over 2 robots; 1% band ±2.13 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 212 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 8.9 a battle over the last 24 (first 24: 8.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 124 battles unrun (about 18 min); every battle already fought is kept and a rerun resumes from it.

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
