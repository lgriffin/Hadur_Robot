# Queue pc-lines3-a: progress

Updated 2026-12-24 11:49:56 PC time (11:49 UTC), runner pid 206340.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 1 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1082 battles/h, about 0 min left (ends ~11:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.1, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.77 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.18 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 2.2 |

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

**72 of 72 battles** (100%), 0 failed. Running 1 min, 4970 battles/h, about 0 min left (ends ~11:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.8 overall, first 72 17.8, last 72 17.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 95.58 | - | - | - | 17.2 |
| aa | 24 | 0 | 95.49 | -0.08 (1 robots) | - | - | 17.0 |
| ln | 24 | 0 | 96.21 | +0.68 (1 robots) | - | - | 19.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.08 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 19.2 a battle over the last 24 (first 24: 19.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:33:11 start prep
11:33:13 progress pushed to origin claude/pc-lines3-a-progress (every 15 min)
11:35:08 prep exit=0 in 117 s
11:35:08 start livematch
11:35:08 watching livematch: 3 stop rule(s)
11:35:11 progress livematch: 0/248 (0%) battles, 0 failed
11:48:54 livematch exit=0 in 825 s
11:48:54 start scan
11:48:54 watching scan: 4 stop rule(s)
11:49:46 scan exit=0 in 52 s
11:49:46 start read
11:49:48 read exit=0 in 2 s
11:49:48 start pr
11:49:56 pr exit=0 in 8 s
11:49:56 ALLDONE
```
