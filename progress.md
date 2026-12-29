# Queue pc-yield-open: progress

Updated 2026-12-29 23:34:14 PC time (23:34 UTC), runner pid 54832.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 8 min
- `select` done, exit 0 in 0 min
- `scan` done, exit 0 in 12 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1089 battles/h, about 0 min left (ends ~23:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 6.5, last 100 7.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.87 | - | - | - | 13.0 |
| bb | 124 | 0 | 83.23 | +0.31 (31 robots) | ±0.06 | +0.22 .. +0.41 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1061 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1048 h before this step started: check it is not stale

### screen

**576 of 576 battles** (100%), 0 failed. Running 8 min, 4433 battles/h, about 0 min left (ends ~23:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.7 overall, first 100 17.7, last 100 16.2; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 288 | 0 | 97.45 | - | - | - | 16.5 |
| ln | 288 | 0 | 97.58 | +0.13 (36 robots) | ±0.76 | -1.02 .. +1.29 | 16.9 |

APS = mean difference over the robots read x 36 panel robots / 36 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.2 a battle over the last 24 (first 24: 19.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan

**864 of 864 battles** (100%), 0 failed. Running 12 min, 4421 battles/h, about 0 min left (ends ~23:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.0 overall, first 100 16.4, last 100 15.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 288 | 0 | 96.64 | - | - | - | 16.0 |
| aa | 288 | 0 | 96.50 | -0.13 (12 robots) | ±0.33 | -0.64 .. +0.39 | 15.9 |
| ln | 288 | 0 | 98.22 | +1.52 (12 robots) | ±0.80 | +0.29 .. +2.75 | 16.0 |

APS = mean difference over the robots read x 12 panel robots / 13 pairings.
A/A: aa - c -0.14 pts over 12 robots; 1% band ±0.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 864 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.2 a battle over the last 24 (first 24: 17.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:14:33 livematch exit=0 in 819 s
23:14:33 start screen
23:14:33 watching screen: 4 stop rule(s)
23:22:20 screen exit=0 in 467 s
23:22:20 start select
23:22:21 select exit=0 in 0 s
23:22:21 start scan
23:22:21 watching scan: 4 stop rule(s)
23:31:20 progress scan: 671/864 (78%) battles, 4482/h, ETA 3 min, 0 failed, skips 15.4/battle (last 100), aa -0.23, ln +1.44
23:34:04 scan exit=0 in 703 s
23:34:04 start read
23:34:08 read exit=0 in 3 s
23:34:08 start pr
23:34:14 pr exit=0 in 6 s
23:34:14 ALLDONE
```
