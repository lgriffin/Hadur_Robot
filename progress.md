# Queue pc-ram25: progress

Updated 2026-12-12 20:47:57 PC time (20:47 UTC), runner pid 151532.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 9 min
- `scan` done, exit 0 in 13 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 865 battles/h, about 0 min left (ends ~20:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.2, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.95 | - | - | - | 13.0 |
| bb | 62 | 0 | 84.05 | +0.31 (31 robots) | ±0.07 | +0.20 .. +0.42 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 651 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 638 h before this step started: check it is not stale

### scan

**1680 of 1680 battles** (100%), 0 failed. Running 13 min, 7964 battles/h, about 0 min left (ends ~20:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 100 17.8, last 100 16.2; engine disables 9.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 336 | 0 | 82.37 | - | - | - | 16.9 |
| aa | 336 | 0 | 82.25 | -0.13 (14 robots) | ±0.26 | -0.52 .. +0.27 | 17.1 |
| n1 | 336 | 0 | 76.01 | -6.30 (14 robots) | ±2.11 | -9.54 .. -3.07 | 16.8 |
| n2 | 336 | 0 | 76.66 | -5.65 (14 robots) | ±2.12 | -8.91 .. -2.40 | 17.0 |
| n3 | 336 | 0 | 76.62 | -5.69 (14 robots) | ±1.97 | -8.71 .. -2.67 | 16.9 |

APS = mean difference over the robots read x 14 panel robots / 14 pairings.
A/A: aa - c -0.13 pts over 14 robots; 1% band ±0.64 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1680 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.6 a battle over the last 24 (first 24: 21.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:22:44 start prep
20:22:47 progress pushed to origin claude/pc-ram25-progress (every 15 min)
20:26:30 prep exit=0 in 226 s
20:26:30 start livematch
20:26:30 watching livematch: 3 stop rule(s)
20:26:46 progress livematch: 2/124 (2%) battles, 476/h, ETA 15 min, 0 failed, skips 0.0/battle (last 100)
20:35:07 livematch exit=0 in 516 s
20:35:07 start scan
20:35:07 watching scan: 4 stop rule(s)
20:47:46 scan exit=0 in 759 s
20:47:46 start read
20:47:49 read exit=0 in 2 s
20:47:49 start pr
20:47:57 pr exit=0 in 7 s
20:47:57 ALLDONE
```
