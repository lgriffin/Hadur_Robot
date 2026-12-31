# Queue pc-span-aim: progress

Updated 2026-12-31 02:17:17 PC time (02:17 UTC), runner pid 20368.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 1.0 h
- `select` done, exit 0 in 0 min
- `scan-sp` done, exit 0 in 55 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~00:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.5 overall, first 100 7.2, last 100 9.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.23 | - | - | - | 13.4 |
| bb | 124 | 0 | 83.72 | +0.34 (31 robots) | ±0.08 | +0.22 .. +0.46 | 3.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1086 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1073 h before this step started: check it is not stale

### screen

**1548 of 1548 battles** (100%), 0 failed. Running 1.0 h, 1388 battles/h, about 0 min left (ends ~01:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.8 overall, first 100 24.7, last 100 17.6; engine disables 98.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 516 | 0 | 78.78 | - | - | - | 19.5 |
| aa | 516 | 0 | 78.79 | +0.01 (129 robots) | ±0.44 | -0.67 .. +0.68 | 18.9 |
| sp | 516 | 0 | 79.44 | +0.66 (129 robots) | ±0.40 | +0.04 .. +1.27 | 18.1 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c +0.01 pts over 129 robots; 1% band ±0.51 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1548 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms sp` | halt | ok | 18.7 a battle over the last 100 (first 100: 20.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan-sp

**1008 of 1008 battles** (100%), 0 failed. Running 55 min, 912 battles/h, about 0 min left (ends ~02:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.6 overall, first 100 14.2, last 100 12.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 336 | 0 | 77.00 | - | - | - | 12.6 |
| aa | 336 | 0 | 76.96 | -0.01 (14 robots) | ±0.16 | -0.25 .. +0.23 | 12.6 |
| sp | 336 | 0 | 78.67 | +0.59 (14 robots) | ±0.22 | +0.26 .. +0.93 | 12.7 |

APS = mean difference over the robots read x 14 panel robots / 40 pairings.
A/A: aa - c -0.04 pts over 14 robots; 1% band ±0.64 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1008 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms sp` | halt | ok | 12.4 a battle over the last 24 (first 24: 14.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
00:37:41 progress screen: 503/1548 (32%) battles, 1731/h, ETA 36 min, 0 failed, skips 16.3/battle (last 100), aa +0.30, sp +0.43
01:07:58 progress screen: 1327/1548 (86%) battles, 1638/h, ETA 8 min, 0 failed, skips 17.3/battle (last 100), aa +0.33, sp +0.55
01:22:09 screen exit=0 in 3714 s
01:22:09 start select
01:22:09 select exit=0 in 0 s
01:22:09 start scan-sp
01:22:09 watching scan-sp: 4 stop rule(s)
01:38:15 progress scan-sp: 392/1008 (39%) battles, 1462/h, ETA 25 min, 0 failed, skips 12.1/battle (last 100), aa +0.02, sp +0.72
02:08:30 progress scan-sp: 994/1008 (99%) battles, 1198/h, ETA 1 min, 0 failed, skips 12.6/battle (last 100), aa -0.02, sp +0.60
02:17:06 scan-sp exit=0 in 3296 s
02:17:06 start read
02:17:10 read exit=0 in 4 s
02:17:10 start pr
02:17:17 pr exit=0 in 7 s
02:17:17 ALLDONE
```
