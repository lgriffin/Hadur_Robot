# Queue pc-lines97b: progress

Updated 2026-12-20 10:08:19 PC time (10:08 UTC), runner pid 177008.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 8 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1081 battles/h, about 0 min left (ends ~10:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 7.1, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.13 | - | - | - | 12.0 |
| bb | 124 | 0 | 84.21 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.3 |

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

**648 of 648 battles** (100%), 0 failed. Running 8 min, 4848 battles/h, about 0 min left (ends ~10:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.4 overall, first 100 19.3, last 100 17.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 216 | 0 | 96.19 | - | - | - | 14.6 |
| aa | 216 | 0 | 95.96 | -0.22 (9 robots) | ±0.28 | -0.65 .. +0.20 | 14.8 |
| ln | 216 | 0 | 98.42 | +2.34 (9 robots) | ±0.48 | +1.60 .. +3.08 | 25.8 |

APS = mean difference over the robots read x 9 panel robots / 9 pairings.
A/A: aa - c -0.22 pts over 9 robots; 1% band ±0.79 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 648 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.7 a battle over the last 24 (first 24: 22.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:44:38 start prep
09:44:40 progress pushed to origin claude/pc-lines97b-progress (every 15 min)
09:46:23 prep exit=0 in 104 s
09:46:23 start livematch
09:46:23 watching livematch: 3 stop rule(s)
09:46:39 progress livematch: 4/248 (2%) battles, 894/h, ETA 16 min, 0 failed, skips 0.0/battle (last 100)
10:00:09 livematch exit=0 in 825 s
10:00:09 start scan
10:00:09 watching scan: 4 stop rule(s)
10:08:10 scan exit=0 in 481 s
10:08:10 start read
10:08:12 read exit=0 in 1 s
10:08:12 start pr
10:08:19 pr exit=0 in 7 s
10:08:19 ALLDONE
```
