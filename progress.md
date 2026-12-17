# Queue pc-transplant-2: progress

Updated 2026-12-17 04:26:22 PC time (04:26 UTC), runner pid 199724.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 0 min
- `pilot` failed, exit 1 in 11 min
- `scan` skipped
- `read` skipped
- `pr` skipped

### livematch

**248 of 248 battles** (100%), 0 failed, 248 read back from an earlier run. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.45 | - | - | - | 26.5 |
| bb | 124 | 0 | 83.96 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun; every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 755 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 742 h before this step started: check it is not stale

### pilot

**820 of 400 battles** (205%), 0 failed, 500 read back from an earlier run. Running 11 min, 1743 battles/h, about -14 min left (ends ~04:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.1 overall, first 100 19.3, last 100 15.5; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 148 | 0 | 79.58 | - | - | - | 15.4 |
| aa | 148 | 0 | 79.42 | -0.16 (74 robots) | ±0.81 | -1.40 .. +1.08 | 15.3 |
| hp | 148 | 0 | 80.10 | +0.60 (74 robots) | ±0.82 | -0.66 .. +1.86 | 17.9 |
| bm | 148 | 1 | 77.07 | -2.42 (74 robots) | ±2.48 | -6.22 .. +1.37 | 21.3 |
| bb | 148 | 0 | 84.53 | +5.03 (74 robots) | ±1.68 | +2.46 .. +7.61 | 4.9 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c -0.16 pts over 74 robots; 1% band ±0.96 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 820 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave -420 battles unrun (about -14 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 742 h before this step started: check it is not stale

### Queue log (last lines)

```
04:13:52 start prep
04:13:54 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
04:15:09 prep exit=0 in 77 s
04:15:09 start livematch
04:15:09 watching livematch: 3 stop rule(s)
04:15:19 livematch exit=0 in 9 s
04:15:19 start pilot
04:15:19 watching pilot: 3 stop rule(s)
04:15:53 progress pilot: 519/400 (130%) battles, 1995/h, ETA -4 min, 0 failed, skips 19.5/battle (last 100), aa +0.03, hp +0.16, bm -6.31, bb +6.69
04:26:20 pilot exit=1 in 660 s
04:26:22 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1971
04:26:22 skip scan (after pilot, which has not finished exit=0)
04:26:22 skip read (after scan, which has not finished exit=0)
04:26:22 skip pr (after read, which has not finished exit=0)
04:26:22 ALLDONE
```
