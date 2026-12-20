# Queue pc-lines85b: progress

Updated 2026-12-20 09:44:32 PC time (09:44 UTC), runner pid 190576.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 7 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1085 battles/h, about 0 min left (ends ~09:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.7, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.70 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.07 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 832 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 819 h before this step started: check it is not stale

### scan

**504 of 504 battles** (100%), 0 failed. Running 7 min, 4384 battles/h, about 0 min left (ends ~09:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.2 overall, first 100 20.3, last 100 17.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 168 | 0 | 90.96 | - | - | - | 14.5 |
| aa | 168 | 0 | 91.03 | +0.07 (7 robots) | ±0.35 | -0.47 .. +0.60 | 14.2 |
| ln | 168 | 0 | 93.73 | +2.74 (7 robots) | ±0.62 | +1.79 .. +3.69 | 25.8 |

APS = mean difference over the robots read x 7 panel robots / 7 pairings.
A/A: aa - c +0.07 pts over 7 robots; 1% band ±0.90 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 504 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.8 a battle over the last 24 (first 24: 22.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:22:03 start prep
09:22:05 progress pushed to origin claude/pc-lines85b-progress (every 15 min)
09:23:47 prep exit=0 in 103 s
09:23:47 start livematch
09:23:47 watching livematch: 3 stop rule(s)
09:24:04 progress livematch: 4/248 (2%) battles, 840/h, ETA 17 min, 0 failed, skips 0.2/battle (last 100)
09:37:30 livematch exit=0 in 823 s
09:37:30 start scan
09:37:30 watching scan: 4 stop rule(s)
09:44:24 scan exit=0 in 413 s
09:44:24 start read
09:44:25 read exit=0 in 1 s
09:44:25 start pr
09:44:32 pr exit=0 in 6 s
09:44:32 ALLDONE
```
