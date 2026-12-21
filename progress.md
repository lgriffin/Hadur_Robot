# Queue pc-lines-m: progress

Updated 2026-12-21 14:31:59 PC time (14:31 UTC), runner pid 177584.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1076 battles/h, about 0 min left (ends ~14:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.0, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.72 | - | - | - | 11.6 |
| bb | 124 | 0 | 84.06 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 861 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 848 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 2 min, 2148 battles/h, about 0 min left (ends ~14:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 30.0 overall, first 72 30.0, last 72 30.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 80.02 | - | - | - | 29.1 |
| aa | 24 | 0 | 79.16 | -0.86 (1 robots) | - | - | 29.7 |
| ln | 24 | 0 | 81.80 | +2.21 (1 robots) | - | - | 31.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.86 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 31.2 a battle over the last 24 (first 24: 31.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:14:08 start prep
14:14:11 progress pushed to origin claude/pc-lines-m-progress (every 15 min)
14:15:57 prep exit=0 in 109 s
14:15:57 start livematch
14:15:57 watching livematch: 3 stop rule(s)
14:16:09 progress livematch: 0/248 (0%) battles, 0 failed
14:29:47 livematch exit=0 in 829 s
14:29:47 start scan
14:29:47 watching scan: 4 stop rule(s)
14:31:48 scan exit=0 in 120 s
14:31:48 start read
14:31:50 read exit=0 in 2 s
14:31:50 start pr
14:31:59 pr exit=0 in 8 s
14:31:59 ALLDONE
```
