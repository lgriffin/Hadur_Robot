# Queue pc-matrix-low: progress

Updated 2026-12-28 02:12:38 PC time (02:12 UTC), runner pid 52408.

- `prep` done, exit 0 in 7 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 907 battles/h, about 0 min left (ends ~01:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.3, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.72 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.81 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1016 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1003 h before this step started: check it is not stale

### scan

**947 of 1512 battles** (63%), 0 failed. Running 22 min, 2534 battles/h, about 13 min left (ends ~02:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 100 14.3, last 100 12.9; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 102 | 0 | 83.31 | - | - | - | 14.1 |
| aa | 107 | 0 | 83.18 | -0.13 (21 robots) | ±1.58 | -2.55 .. +2.30 | 13.7 |
| q1 | 101 | 0 | 80.22 | -3.03 (21 robots) | ±2.03 | -6.13 .. +0.08 | 13.1 |
| q2 | 107 | 0 | 80.12 | -3.13 (21 robots) | ±2.07 | -6.30 .. +0.03 | 13.7 |
| q3 | 107 | 0 | 83.10 | -0.15 (21 robots) | ±1.15 | -1.92 .. +1.62 | 13.3 |
| q4 | 106 | 0 | 84.08 | +0.84 (21 robots) | ±0.95 | -0.62 .. +2.29 | 13.9 |
| q5 | 105 | 0 | 80.98 | -2.27 (21 robots) | ±1.39 | -4.39 .. -0.14 | 13.5 |
| q6 | 107 | 0 | 80.38 | -2.87 (21 robots) | ±1.88 | -5.75 .. +0.01 | 13.8 |
| q7 | 105 | 0 | 83.34 | +0.09 (21 robots) | ±0.86 | -1.22 .. +1.40 | 13.7 |

APS = mean difference over the robots read x 21 panel robots / 21 pairings.
A/A: aa - c -0.13 pts over 21 robots; 1% band ±1.14 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 947 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.4 a battle over the last 24 (first 24: 14.3) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 565 battles unrun (about 13 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:27:13 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
01:27:13 start prep
01:27:16 progress pushed to origin claude/pc-matrix-low-progress (every 15 min)
01:33:49 prep exit=0 in 395 s
01:33:49 start livematch
01:33:49 watching livematch: 3 stop rule(s)
01:34:17 progress livematch: 11/248 (4%) battles, 1405/h, ETA 10 min, 0 failed, skips 6.3/battle (last 100), bb +0.33
01:50:13 livematch exit=0 in 984 s
01:50:13 start scan
01:50:13 watching scan: 4 stop rule(s)
02:04:33 progress scan: 594/1512 (39%) battles, 2486/h, ETA 22 min, 0 failed, skips 13.4/battle (last 100), aa -0.80, q1 -3.40, q2 -3.26, q3 -0.10, q4 +2.06, q5 -2.34, q6 -1.83, q7 +0.47
```
