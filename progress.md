# Queue pc-flat-on3: progress

Updated 2026-12-12 15:47:33 PC time (15:47 UTC), runner pid 124760.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `screen` done, exit 0 in 40 min
- `pick` done, exit 0 in 0 min
- `prep2` done, exit 0 in 1 min
- `confirm` done, exit 0 in 8 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 860 battles/h, about 0 min left (ends ~14:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.7, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.75 | - | - | - | 10.7 |
| bb | 62 | 0 | 84.12 | +0.37 (31 robots) | ±0.08 | +0.25 .. +0.48 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 645 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 632 h before this step started: check it is not stale

### screen

**2124 of 2124 battles** (100%), 0 failed. Running 40 min, 3058 battles/h, about 0 min left (ends ~15:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 100 19.0, last 100 16.2; engine disables 58.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 708 | 0 | 90.44 | - | - | - | 17.6 |
| aa | 708 | 0 | 90.35 | -0.01 (177 robots) | ±0.03 | -0.06 .. +0.04 | 17.4 |
| fo | 708 | 0 | 90.52 | +0.02 (177 robots) | ±0.03 | -0.03 .. +0.07 | 17.8 |

APS = mean difference over the robots read x 177 panel robots / 1217 pairings.
A/A: aa - c -0.09 pts over 177 robots; 1% band ±0.44 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2124 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 40 over 200` | halt | ok | 15.7 a battle over the last 200 (first 200: 18.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.09 pts over 177 robots, stop band ±0.51 |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### confirm

**192 of 192 battles** (100%), 0 failed. Running 8 min, 1424 battles/h, about 0 min left (ends ~15:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.1 overall, first 100 10.8, last 100 9.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 64 | 0 | 69.81 | - | - | - | 10.3 |
| aa | 64 | 0 | 69.41 | -0.00 (4 robots) | ±0.00 | -0.01 .. +0.00 | 10.0 |
| fq | 64 | 0 | 70.33 | +0.00 (4 robots) | ±0.00 | -0.00 .. +0.01 | 10.0 |

APS = mean difference over the robots read x 4 panel robots / 1217 pairings.
A/A: aa - c -0.40 pts over 4 robots; 1% band ±1.46 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 40 over 200` | halt | waiting | 192 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:58:50 watching screen: 5 stop rule(s)
15:21:31 progress screen: 1310/2124 (62%) battles, 3466/h, ETA 14 min, 0 failed, skips 15.6/battle (last 100), aa -0.04, fo +0.03
15:38:31 screen exit=0 in 2381 s
15:38:31 start pick
15:38:32 pick exit=0 in 1 s
15:38:32 start prep2
15:39:19 prep2 exit=0 in 46 s
15:39:19 start confirm
15:39:19 watching confirm: 4 stop rule(s)
15:47:24 confirm exit=0 in 485 s
15:47:24 start gate
15:47:26 gate exit=0 in 1 s
15:47:26 start pr
15:47:33 pr exit=0 in 6 s
15:47:33 ALLDONE
```
