# Queue pc-lines-zd: progress

Updated 2026-12-24 12:27:09 PC time (12:27 UTC), runner pid 134336.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 3 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1033 battles/h, about 0 min left (ends ~12:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.0, last 100 8.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.22 | - | - | - | 12.4 |
| bb | 124 | 0 | 84.04 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.45 | 3.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 930 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 917 h before this step started: check it is not stale

### scan

**216 of 216 battles** (100%), 0 failed. Running 3 min, 4395 battles/h, about 0 min left (ends ~12:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.7 overall, first 100 21.9, last 100 19.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 94.66 | - | - | - | 20.6 |
| aa | 72 | 0 | 94.30 | -0.36 (3 robots) | ±0.87 | -1.70 .. +0.97 | 21.1 |
| ln | 72 | 0 | 97.77 | +3.29 (3 robots) | ±2.46 | -0.47 .. +7.05 | 20.4 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c -0.36 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 17.7 a battle over the last 24 (first 24: 22.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:07:45 start prep
12:07:47 progress pushed to origin claude/pc-lines-zd-progress (every 15 min)
12:09:38 prep exit=0 in 113 s
12:09:38 start livematch
12:09:38 watching livematch: 3 stop rule(s)
12:09:46 progress livematch: 0/248 (0%) battles, 0 failed
12:24:02 livematch exit=0 in 864 s
12:24:02 start scan
12:24:02 watching scan: 4 stop rule(s)
12:26:59 scan exit=0 in 176 s
12:26:59 start read
12:27:01 read exit=0 in 2 s
12:27:01 start pr
12:27:09 pr exit=0 in 7 s
12:27:09 ALLDONE
```
