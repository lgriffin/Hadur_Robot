# Queue pc-plan-screen: progress

Updated 2026-12-07 00:59:46 PC time (00:59 UTC), runner pid 127428.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `pilot` failed, exit 3 in 24 min
- `learner` skipped
- `field` skipped
- `read` skipped
- `pr` skipped

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 939 battles/h, about 0 min left (ends ~00:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.2, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.46 | - | - | - | 10.2 |
| bb | 62 | 0 | 83.73 | +0.36 (31 robots) | ±0.06 | +0.28 .. +0.45 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 511 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 498 h before this step started: check it is not stale

### pilot

**672 of 672 battles** (100%), 0 failed. Running 24 min, 1707 battles/h, about 0 min left (ends ~00:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.9 overall, first 100 13.7, last 100 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 84.36 | - | - | - | 11.6 |
| aa | 96 | 0 | 84.92 | +0.55 (24 robots) | ±1.27 | -1.39 .. +2.50 | 11.8 |
| pla | 96 | 0 | 80.61 | -4.03 (24 robots) | ±2.36 | -7.65 .. -0.42 | 11.4 |
| plb | 96 | 0 | 79.53 | -5.11 (24 robots) | ±2.18 | -8.44 .. -1.78 | 12.0 |
| plc | 96 | 0 | 80.05 | -4.59 (24 robots) | ±1.72 | -7.23 .. -1.96 | 12.1 |
| pld | 96 | 0 | 80.59 | -4.05 (24 robots) | ±2.30 | -7.57 .. -0.53 | 12.1 |
| ple | 96 | 0 | 81.06 | -3.58 (24 robots) | ±1.80 | -6.33 .. -0.83 | 12.3 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.55 pts over 24 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 672 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 96 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:28:11 prep exit=0 in 262 s
00:28:11 start livematch
00:28:11 watching livematch: 3 stop rule(s)
00:28:51 progress livematch: 18/124 (15%) battles, 1649/h, ETA 4 min, 0 failed, skips 5.1/battle (last 100), bb +0.23
00:36:07 livematch exit=0 in 475 s
00:36:07 start pilot
00:36:07 watching pilot: 4 stop rule(s)
00:59:08 progress pilot: 671/672 (100%) battles, 1748/h, ETA 0 min, 0 failed, skips 10.7/battle (last 100), aa +0.55, pla -4.03, plb -5.11, plc -4.65, pld -4.05, ple -3.58
00:59:44 pilot exit=3 in 1417 s
00:59:46 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1255
00:59:46 skip learner (after pilot, which has not finished exit=0)
00:59:46 skip field (after learner, which has not finished exit=0)
00:59:46 skip read (after field, which has not finished exit=0)
00:59:46 skip pr (after read, which has not finished exit=0)
00:59:46 ALLDONE
```
