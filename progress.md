# Queue pc-yield-close: progress

Updated 2026-12-30 01:16:47 PC time (01:16 UTC), runner pid 56560.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 49 min
- `select` done, exit 0 in 0 min
- `scan` done, exit 0 in 25 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1073 battles/h, about 0 min left (ends ~00:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 6.2, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.08 | - | - | - | 12.5 |
| bb | 124 | 0 | 83.50 | +0.32 (31 robots) | ±0.07 | +0.22 .. +0.42 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1062 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1049 h before this step started: check it is not stale

### screen

**2416 of 2416 battles** (100%), 0 failed. Running 49 min, 2918 battles/h, about 0 min left (ends ~00:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.5 overall, first 100 21.4, last 100 21.4; engine disables 267.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1208 | 0 | 96.68 | - | - | - | 22.0 |
| ln | 1208 | 0 | 96.39 | -0.29 (151 robots) | ±0.28 | -0.72 .. +0.14 | 23.0 |

APS = mean difference over the robots read x 151 panel robots / 151 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2416 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 24.8 a battle over the last 24 (first 24: 24.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan

**1368 of 1368 battles** (100%), 0 failed. Running 25 min, 3341 battles/h, about 0 min left (ends ~01:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.5 overall, first 100 15.9, last 100 14.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 456 | 0 | 94.93 | - | - | - | 15.6 |
| aa | 456 | 0 | 94.95 | +0.02 (19 robots) | ±0.16 | -0.23 .. +0.26 | 15.5 |
| ln | 456 | 0 | 95.56 | +0.38 (19 robots) | ±0.30 | -0.09 .. +0.84 | 15.4 |

APS = mean difference over the robots read x 19 panel robots / 31 pairings.
A/A: aa - c +0.02 pts over 19 robots; 1% band ±0.55 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1368 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 14.2 a battle over the last 24 (first 24: 16.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:03:15 start screen
00:03:15 watching screen: 4 stop rule(s)
00:20:39 progress screen: 884/2416 (37%) battles, 3049/h, ETA 30 min, 0 failed, skips 22.6/battle (last 100), ln -0.14
00:51:00 progress screen: 2385/2416 (99%) battles, 2968/h, ETA 1 min, 0 failed, skips 23.0/battle (last 100), ln -0.27
00:52:00 screen exit=0 in 2924 s
00:52:00 start select
00:52:00 select exit=0 in 0 s
00:52:00 start scan
00:52:00 watching scan: 4 stop rule(s)
01:16:35 scan exit=0 in 1474 s
01:16:35 start read
01:16:40 read exit=0 in 5 s
01:16:40 start pr
01:16:47 pr exit=0 in 7 s
01:16:47 ALLDONE
```
