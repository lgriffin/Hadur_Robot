# Queue pc-yield-stelo: progress

Updated 2026-12-21 21:22:44 PC time (21:22 UTC), runner pid 178300.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 1 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1072 battles/h, about 0 min left (ends ~21:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 6.9, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.06 | - | - | - | 11.9 |
| bb | 124 | 0 | 84.41 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 867 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 854 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 1 min, 4102 battles/h, about 0 min left (ends ~21:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 72 17.3, last 72 17.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 94.47 | - | - | - | 17.4 |
| aa | 24 | 0 | 95.08 | +0.62 (1 robots) | - | - | 16.7 |
| yr | 24 | 0 | 97.11 | +2.34 (1 robots) | - | - | 17.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.62 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.4 a battle over the last 24 (first 24: 20.8) |
| `skips 60 over 24 arms yr` | halt | ok | 17.9 a battle over the last 24 (first 24: 17.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:05:47 start prep
21:05:50 progress pushed to origin claude/pc-yield-stelo-progress (every 15 min)
21:07:38 prep exit=0 in 110 s
21:07:38 start livematch
21:07:38 watching livematch: 3 stop rule(s)
21:07:48 progress livematch: 0/248 (0%) battles, 0 failed
21:21:31 livematch exit=0 in 832 s
21:21:31 start scan
21:21:31 watching scan: 5 stop rule(s)
21:22:34 scan exit=0 in 63 s
21:22:34 start read
21:22:36 read exit=0 in 1 s
21:22:36 start pr
21:22:44 pr exit=0 in 7 s
21:22:44 ALLDONE
```
