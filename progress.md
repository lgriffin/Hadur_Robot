# Queue pc-rail: progress

Updated 2026-12-10 23:13:17 PC time (23:13 UTC), runner pid 141868.

- `prep` done, exit 0 in 9 min
- `livematch` done, exit 0 in 8 min
- `screen` done, exit 0 in 2.3 h
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~20:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.1, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.98 | - | - | - | 13.5 |
| bb | 62 | 0 | 83.67 | +0.35 (31 robots) | ±0.07 | +0.23 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 603 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 590 h before this step started: check it is not stale

### screen

**2800 of 2800 battles** (100%), 0 failed. Running 2.3 h, 48 battles/h, about 0 min left (ends ~23:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.3 overall, first 100 17.4, last 100 10.8; engine disables 22.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 200 | 0 | 81.62 | - | - | - | 13.3 |
| aa | 200 | 0 | 81.93 | +0.01 (25 robots) | ±0.02 | -0.02 .. +0.03 | 13.8 |
| r01 | 200 | 0 | 81.28 | -0.01 (25 robots) | ±0.01 | -0.03 .. +0.01 | 13.5 |
| r02 | 200 | 0 | 81.13 | -0.01 (25 robots) | ±0.02 | -0.04 .. +0.01 | 13.4 |
| r03 | 200 | 0 | 81.85 | +0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 13.1 |
| r04 | 200 | 0 | 81.78 | +0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 12.6 |
| r05 | 200 | 0 | 81.50 | -0.01 (25 robots) | ±0.01 | -0.03 .. +0.02 | 13.5 |
| r06 | 200 | 0 | 81.19 | -0.01 (25 robots) | ±0.02 | -0.04 .. +0.01 | 13.5 |
| r07 | 200 | 0 | 81.16 | -0.01 (25 robots) | ±0.02 | -0.04 .. +0.01 | 13.4 |
| r08 | 200 | 0 | 81.74 | -0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 13.5 |
| r09 | 200 | 0 | 82.00 | +0.00 (25 robots) | ±0.01 | -0.02 .. +0.03 | 13.1 |
| r10 | 200 | 0 | 82.25 | +0.01 (25 robots) | ±0.01 | -0.01 .. +0.03 | 13.4 |
| r11 | 200 | 0 | 81.70 | -0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 13.5 |
| r12 | 200 | 0 | 80.77 | -0.02 (25 robots) | ±0.02 | -0.06 .. +0.01 | 13.0 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c +0.31 pts over 25 robots; 1% band ±0.83 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2800 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.2 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:44:51 watching livematch: 3 stop rule(s)
20:45:32 progress livematch: 20/124 (16%) battles, 1740/h, ETA 4 min, 0 failed, skips 9.3/battle (last 100), bb +0.11
20:53:11 livematch exit=0 in 500 s
20:53:11 start screen
20:53:11 watching screen: 4 stop rule(s)
21:15:55 progress screen: 912/2800 (33%) battles, 2408/h, ETA 47 min, 0 failed, skips 12.4/battle (last 100), aa +0.03, r01 -0.00, r02 -0.02, r03 +0.01, r04 +0.01, r05 +0.00, r06 +0.00, r07 -0.01, r08 -0.01, r09 +0.01, r10 +0.02, r11 +0.01, r12 -0.01
21:46:21 progress screen: 2077/2800 (74%) battles, 2298/h, ETA 19 min, 0 failed, skips 12.9/battle (last 100), aa +0.01, r01 -0.01, r02 -0.01, r03 +0.01, r04 +0.01, r05 -0.00, r06 -0.01, r07 -0.01, r08 -0.01, r09 +0.01, r10 +0.01, r11 +0.00, r12 -0.02
22:16:45 progress screen: 2741/2800 (98%) battles, 1296/h, ETA 3 min, 0 failed, skips 11.2/battle (last 100), aa +0.01, r01 -0.01, r02 -0.01, r03 +0.00, r04 -0.00, r05 -0.01, r06 -0.01, r07 -0.01, r08 -0.00, r09 +0.00, r10 +0.01, r11 -0.00, r12 -0.02
22:47:04 progress screen: 2778/2800 (99%) battles, 74/h, ETA 18 min, 0 failed, skips 10.9/battle (last 100), aa +0.01, r01 -0.01, r02 -0.01, r03 +0.00, r04 -0.00, r05 -0.01, r06 -0.01, r07 -0.01, r08 -0.00, r09 +0.00, r10 +0.01, r11 -0.00, r12 -0.02
23:13:03 screen exit=0 in 8392 s
23:13:03 start gate
23:13:09 gate exit=0 in 5 s
23:13:09 start pr
23:13:17 pr exit=0 in 8 s
23:13:17 ALLDONE
```
