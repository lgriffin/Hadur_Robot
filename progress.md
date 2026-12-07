# Queue pc-transplant: progress

Updated 2026-12-07 09:25:38 PC time (09:25 UTC), runner pid 47456.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `pilot` done, exit 0 in 1.1 h
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 969 battles/h, about 0 min left (ends ~07:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 5.6, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.72 | - | - | - | 10.9 |
| bb | 62 | 0 | 84.02 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 518 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 505 h before this step started: check it is not stale

### pilot

**480 of 480 battles** (100%), 1 failed. Running 1.1 h, 8 battles/h, about 0 min left (ends ~08:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 100 13.9, last 100 13.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 80 | 0 | 71.98 | - | - | - | 13.4 |
| aa | 80 | 0 | 72.45 | +0.47 (40 robots) | ±1.11 | -1.23 .. +2.18 | 13.7 |
| hp | 80 | 0 | 71.75 | -0.47 (40 robots) | ±1.31 | -2.47 .. +1.54 | 15.1 |
| bm | 80 | 1 | 66.31 | -5.91 (40 robots) | ±3.94 | -11.94 .. +0.13 | 23.7 |
| mb | 80 | 0 | 62.27 | -9.94 (40 robots) | ±2.32 | -13.49 .. -6.39 | 12.8 |
| bb | 80 | 0 | 79.70 | +7.48 (40 robots) | ±2.44 | +3.75 .. +11.21 | 4.7 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +0.47 pts over 40 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 1 failed of 480 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 505 h before this step started: check it is not stale

### scan

**842 of 12258 battles** (7%), 0 failed. Running 29 min, 1723 battles/h, about 6.6 h left (ends ~16:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 28.3 overall, first 100 28.7, last 100 22.9; engine disables 187.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 139 | 0 | 91.11 | - | - | - | 30.7 |
| aa | 142 | 0 | 91.59 | +0.50 (127 robots) | ±0.73 | -0.63 .. +1.62 | 31.9 |
| hp | 139 | 0 | 91.02 | -0.50 (125 robots) | ±0.62 | -1.45 .. +0.45 | 34.2 |
| bm | 141 | 0 | 90.05 | -1.26 (126 robots) | ±1.18 | -3.06 .. +0.54 | 35.8 |
| mb | 141 | 0 | 89.94 | -1.58 (124 robots) | ±0.86 | -2.90 .. -0.27 | 36.2 |
| bb | 140 | 0 | 92.29 | +0.83 (124 robots) | ±0.92 | -0.58 .. +2.24 | 1.0 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.
A/A: aa - c +0.50 pts over 127 robots; 1% band ±1.00 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 842 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 139 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 11416 battles unrun (about 6.6 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 506 h before this step started: check it is not stale

### Queue log (last lines)

```
07:39:45 start prep
07:39:47 progress pushed to origin claude/pc-transplant-progress (every 15 min)
07:41:04 prep exit=0 in 78 s
07:41:04 start livematch
07:41:04 watching livematch: 3 stop rule(s)
07:41:46 progress livematch: 19/124 (15%) battles, 1617/h, ETA 4 min, 0 failed, skips 5.9/battle (last 100), bb +0.11
07:48:44 livematch exit=0 in 460 s
07:48:44 start pilot
07:48:44 watching pilot: 3 stop rule(s)
08:12:02 progress pilot: 394/480 (82%) battles, 1015/h, ETA 5 min, 0 failed, skips 14.5/battle (last 100), aa +0.29, hp -0.75, bm -6.51, mb -10.54, bb +7.21
08:42:14 progress pilot: 477/480 (99%) battles, 166/h, ETA 1 min, 0 failed, skips 13.4/battle (last 100), aa +0.47, hp -0.47, bm -5.91, mb -9.87, bb +7.44
08:56:18 pilot exit=0 in 4054 s
08:56:18 start scan
08:56:18 watching scan: 4 stop rule(s)
09:12:30 progress scan: 484/12258 (4%) battles, 1795/h, ETA 6.6 h, 0 failed, skips 27.8/battle (last 100), aa +0.57, hp -0.56, bm -0.80, mb -1.55, bb +0.64
```
