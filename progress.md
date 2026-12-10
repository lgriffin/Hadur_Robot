# Queue pc-shield-hold: progress

Updated 2026-12-10 10:52:10 PC time (10:52 UTC), runner pid 142164.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `pin` failed, exit 1 in 0 min
- `mid` skipped
- `tight` skipped
- `read` skipped
- `pr` skipped

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 925 battles/h, about 0 min left (ends ~10:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 100 5.2, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.36 | - | - | - | 10.0 |
| bb | 62 | 0 | 84.53 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.47 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 593 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 580 h before this step started: check it is not stale

### pin

**0 of 900 battles** (0%), 0 failed. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 0 | 0 | - | - | - | - | - |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 900 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:43:38 progress pushed to origin claude/pc-shield-hold-progress (every 15 min)
10:44:01 prep exit=0 in 26 s
10:44:01 start livematch
10:44:01 watching livematch: 3 stop rule(s)
10:44:36 progress livematch: 15/124 (12%) battles, 1573/h, ETA 4 min, 0 failed, skips 5.1/battle (last 100), bb +0.17
10:52:04 livematch exit=0 in 482 s
10:52:04 start pin
10:52:04 watching pin: 3 stop rule(s)
10:52:07 pin exit=1 in 3 s
10:52:10 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1376
10:52:10 skip mid (after pin, which has not finished exit=0)
10:52:10 skip tight (after mid, which has not finished exit=0)
10:52:10 skip read (after tight, which has not finished exit=0)
10:52:10 skip pr (after read, which has not finished exit=0)
10:52:10 ALLDONE
```
