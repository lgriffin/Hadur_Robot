# Queue pc-crossv: progress

Updated 2026-12-08 15:15:38 PC time (15:15 UTC), runner pid 112432.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 10 min
- `pilot` done, exit 0 in 4 min
- `screen` done, exit 0 in 1.3 h
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 10 min, 746 battles/h, about 0 min left (ends ~13:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.0 overall, first 100 1.9, last 100 2.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.38 | - | - | - | 4.0 |
| bb | 62 | 0 | 84.65 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.46 | 0.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 548 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 535 h before this step started: check it is not stale

### pilot

**64 of 64 battles** (100%), 0 failed. Running 4 min, 974 battles/h, about 0 min left (ends ~13:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 64 6.5, last 64 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 78.52 | - | - | - | 7.2 |
| aa | 16 | 0 | 75.61 | -2.91 (8 robots) | ±3.72 | -8.61 .. +2.79 | 3.8 |
| cx | 16 | 0 | 83.03 | +5.97 (8 robots) | ±13.10 | -14.08 .. +26.01 | 6.2 |
| cv | 16 | 0 | 80.95 | +3.89 (8 robots) | ±13.44 | -16.69 .. +24.46 | 8.9 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -2.91 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### screen

**3180 of 3180 battles** (100%), 0 failed. Running 1.3 h, 2048 battles/h, about 0 min left (ends ~15:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.4 overall, first 100 3.8, last 100 4.3; engine disables 7.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 636 | 0 | 84.53 | - | - | - | 10.4 |
| aa | 636 | 0 | 84.65 | +0.13 (53 robots) | ±0.36 | -0.43 .. +0.68 | 10.2 |
| cx | 636 | 0 | 78.30 | -6.29 (53 robots) | ±3.64 | -11.86 .. -0.72 | 10.7 |
| cv | 636 | 0 | 77.70 | -6.89 (53 robots) | ±3.83 | -12.74 .. -1.03 | 10.6 |
| ru | 636 | 0 | 89.71 | +5.12 (53 robots) | ±1.75 | +2.44 .. +7.80 | 0.0 |

APS = mean difference over the robots read x 53 panel robots / 53 pairings.
A/A: aa - c +0.13 pts over 53 robots; 1% band ±0.46 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3180 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 7.5 a battle over the last 100 (first 100: 6.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm ru's jar opponents/rival.jar was built 72 h before this step started: check it is not stale

### Queue log (last lines)

```
13:45:43 progress livematch: 0/124 (0%) battles, 0 failed
13:55:32 livematch exit=0 in 598 s
13:55:32 start pilot
13:55:32 watching pilot: 3 stop rule(s)
13:59:29 pilot exit=0 in 236 s
13:59:29 start screen
13:59:29 watching screen: 4 stop rule(s)
14:16:05 progress screen: 865/3180 (27%) battles, 3129/h, ETA 44 min, 0 failed, skips 9.5/battle (last 100), aa -0.12, cx -5.50, cv -7.01, ru +5.39
14:46:30 progress screen: 2201/3180 (69%) battles, 2636/h, ETA 22 min, 0 failed, skips 9.5/battle (last 100), aa +0.11, cx -6.31, cv -7.09, ru +5.11
15:15:28 screen exit=0 in 4558 s
15:15:28 start read
15:15:29 read exit=0 in 1 s
15:15:29 start pr
15:15:38 pr exit=0 in 8 s
15:15:38 ALLDONE
```
