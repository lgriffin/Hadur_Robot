# Queue pc-beep-score: progress

Updated 2026-12-10 19:01:16 PC time (19:01 UTC), runner pid 110688.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 8 min
- `screen` done, exit 0 in 1.9 h
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 929 battles/h, about 0 min left (ends ~17:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.9, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.78 | - | - | - | 12.8 |
| bb | 62 | 0 | 83.52 | +0.32 (31 robots) | ±0.08 | +0.21 .. +0.44 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 599 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 586 h before this step started: check it is not stale

### screen

**264 of 264 battles** (100%), 0 failed. Running 1.9 h, 106 battles/h, about 0 min left (ends ~19:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 8.6, last 100 7.0; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 42.43 | - | - | - | 9.6 |
| aa | 24 | 0 | 43.58 | +1.15 (1 robots) | - | - | 11.8 |
| ad | 24 | 0 | 18.83 | -24.17 (1 robots) | - | - | 6.8 |
| bd | 24 | 0 | 20.42 | -22.59 (1 robots) | - | - | 7.2 |
| cd | 24 | 0 | 40.72 | -2.28 (1 robots) | - | - | 9.3 |
| ab | 24 | 0 | 21.52 | -21.49 (1 robots) | - | - | 6.8 |
| ac | 24 | 0 | 20.06 | -22.94 (1 robots) | - | - | 5.5 |
| bc | 24 | 0 | 21.49 | -21.51 (1 robots) | - | - | 6.9 |
| abcd | 24 | 0 | 21.70 | -21.31 (1 robots) | - | - | 8.4 |
| g60 | 24 | 0 | 22.42 | -20.58 (1 robots) | - | - | 6.6 |
| g160 | 24 | 0 | 20.98 | -22.02 (1 robots) | - | - | 6.3 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +1.15 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 264 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 6.7 a battle over the last 24 (first 24: 11.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:00:41 start livematch
17:00:41 watching livematch: 3 stop rule(s)
17:01:11 progress livematch: 7/124 (6%) battles, 833/h, ETA 8 min, 0 failed, skips 14.3/battle (last 100)
17:08:41 livematch exit=0 in 480 s
17:08:41 start screen
17:08:41 watching screen: 4 stop rule(s)
17:31:26 progress screen: 61/264 (23%) battles, 161/h, ETA 1.3 h, 0 failed, skips 10.0/battle (last 100), aa -5.28, ad -20.14, bd -19.40, cd -0.01, ab -18.80, ac -20.03, bc -19.09, abcd -22.12, g60 -15.63, g160 -19.60
18:01:41 progress screen: 146/264 (55%) battles, 170/h, ETA 42 min, 0 failed, skips 7.5/battle (last 100), aa -0.48, ad -23.26, bd -20.52, cd -2.45, ab -20.51, ac -21.37, bc -19.29, abcd -21.46, g60 -20.06, g160 -20.65
18:31:55 progress screen: 214/264 (81%) battles, 136/h, ETA 22 min, 0 failed, skips 7.4/battle (last 100), aa +0.85, ad -23.42, bd -21.16, cd -2.20, ab -21.07, ac -22.13, bc -20.60, abcd -20.79, g60 -19.69, g160 -21.39
19:01:02 screen exit=0 in 6740 s
19:01:02 start gate
19:01:05 gate exit=0 in 3 s
19:01:05 start pr
19:01:16 pr exit=0 in 10 s
19:01:16 ALLDONE
```
