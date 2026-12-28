# Queue pc-lines-zu: progress

Updated 2026-12-28 20:28:32 PC time (20:28 UTC), runner pid 9040.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 21 min
- `select` done, exit 0 in 0 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1100 battles/h, about 0 min left (ends ~19:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 6.6, last 100 8.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.39 | - | - | - | 11.9 |
| bb | 124 | 0 | 83.85 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 3.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1034 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1021 h before this step started: check it is not stale

### screen

**1568 of 1568 battles** (100%), 0 failed. Running 21 min, 4578 battles/h, about 0 min left (ends ~20:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.9 overall, first 100 18.5, last 100 18.3; engine disables 53.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 784 | 0 | 94.20 | - | - | - | 18.7 |
| ln | 784 | 0 | 93.57 | -0.63 (196 robots) | ±0.40 | -1.24 .. -0.02 | 19.1 |

APS = mean difference over the robots read x 196 panel robots / 196 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1568 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.5 a battle over the last 24 (first 24: 18.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan

**1815 of 1872 battles** (97%), 0 failed. Running 18 min, 5888 battles/h, about 1 min left (ends ~20:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.2 overall, first 100 16.1, last 100 16.4; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 603 | 0 | 93.45 | - | - | - | 16.1 |
| aa | 606 | 0 | 93.60 | +0.09 (26 robots) | ±0.10 | -0.06 .. +0.24 | 16.2 |
| ln | 606 | 0 | 94.10 | +0.35 (26 robots) | ±0.24 | -0.02 .. +0.71 | 16.1 |

APS = mean difference over the robots read x 26 panel robots / 43 pairings.
A/A: aa - c +0.15 pts over 26 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1815 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.2 a battle over the last 24 (first 24: 16.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 57 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:33:54 start prep
19:33:56 progress pushed to origin claude/pc-lines-zu-progress (every 15 min)
19:35:57 prep exit=0 in 122 s
19:35:57 start livematch
19:35:57 watching livematch: 3 stop rule(s)
19:36:55 progress livematch: 22/248 (9%) battles, 1356/h, ETA 10 min, 0 failed, skips 7.7/battle (last 100), bb +0.33
19:49:28 livematch exit=0 in 811 s
19:49:28 start screen
19:49:28 watching screen: 4 stop rule(s)
20:07:16 progress screen: 1358/1568 (87%) battles, 4581/h, ETA 3 min, 0 failed, skips 20.9/battle (last 100), ln -0.67
20:10:01 screen exit=0 in 1233 s
20:10:01 start select
20:10:02 select exit=0 in 0 s
20:10:02 start scan
20:10:02 watching scan: 4 stop rule(s)
```
