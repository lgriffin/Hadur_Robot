# Queue pc-visit-grande: progress

Updated 2026-12-31 05:40:00 PC time (05:40 UTC), runner pid 56108.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 8 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1082 battles/h, about 0 min left (ends ~05:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 6.3, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.51 | - | - | - | 12.6 |
| bb | 124 | 0 | 83.22 | +0.30 (31 robots) | ±0.06 | +0.20 .. +0.40 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1092 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1079 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 8 min, 562 battles/h, about 0 min left (ends ~05:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.0 overall, first 72 15.0, last 72 15.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 60.84 | - | - | - | 14.6 |
| aa | 24 | 0 | 59.62 | -0.00 (1 robots) | - | - | 14.6 |
| vg | 24 | 0 | 62.50 | +0.00 (1 robots) | - | - | 15.8 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.
A/A: aa - c -1.22 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms vg` | halt | ok | 15.8 a battle over the last 24 (first 24: 15.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:16:26 start prep
05:16:29 progress pushed to origin claude/pc-visit-grande-progress (every 15 min)
05:18:26 prep exit=0 in 120 s
05:18:26 start livematch
05:18:26 watching livematch: 3 stop rule(s)
05:18:27 progress livematch: 0/248 (0%) battles, 0 failed
05:32:11 livematch exit=0 in 825 s
05:32:11 start scan
05:32:11 watching scan: 4 stop rule(s)
05:39:52 scan exit=0 in 460 s
05:39:52 start read
05:39:54 read exit=0 in 1 s
05:39:54 start pr
05:39:59 pr exit=0 in 5 s
05:40:00 ALLDONE
```
