# Queue pc-locks78: progress

Updated 2026-12-15 11:30:51 PC time (11:30 UTC), runner pid 144924.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-ah1` done, exit 0 in 1 min
- `lock-ah2` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 938 battles/h, about 0 min left (ends ~10:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.5, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.98 | - | - | - | 11.7 |
| bb | 62 | 0 | 84.03 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.43 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 713 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 700 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 30 min, 2304 battles/h, about 0 min left (ends ~11:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.3 overall, first 100 11.7, last 100 11.3; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 78.95 | - | - | - | 11.5 |
| aa | 576 | 0 | 78.62 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.00 | 11.1 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.33 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.8 a battle over the last 24 (first 24: 13.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ah1

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 2478 battles/h, about 0 min left (ends ~11:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.7 overall, first 48 16.7, last 48 16.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 91.82 | - | - | - | 12.1 |
| ah1 | 48 | 0 | 86.70 | -0.00 (1 robots) | - | - | 16.7 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.3 a battle over the last 24 (first 24: 19.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ah2

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3741 battles/h, about 0 min left (ends ~11:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.5 overall, first 48 19.5, last 48 19.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 75.02 | - | - | - | 12.4 |
| ah2 | 48 | 0 | 78.31 | +0.00 (1 robots) | - | - | 19.5 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 18.2 a battle over the last 24 (first 24: 20.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:21:33 progress lock: 911/1152 (79%) battles, 2380/h, ETA 6 min, 0 failed, skips 11.2/battle (last 100), aa -0.00
11:28:43 lock exit=0 in 1807 s
11:28:43 start stage
11:28:45 stage exit=0 in 2 s
11:28:45 start lock-ah1
11:28:45 watching lock-ah1: 4 stop rule(s)
11:29:55 lock-ah1 exit=0 in 69 s
11:29:55 start lock-ah2
11:29:55 watching lock-ah2: 4 stop rule(s)
11:30:41 lock-ah2 exit=0 in 46 s
11:30:41 start gate
11:30:43 gate exit=0 in 1 s
11:30:43 start pr
11:30:51 pr exit=0 in 7 s
11:30:51 ALLDONE
```
