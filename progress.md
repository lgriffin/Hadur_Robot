# Queue pc-lines-t: progress

Updated 2026-12-23 12:26:33 PC time (12:26 UTC), runner pid 183612.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 9 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1093 battles/h, about 0 min left (ends ~12:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.1, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.23 | - | - | - | 12.0 |
| bb | 124 | 0 | 84.27 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 906 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 893 h before this step started: check it is not stale

### scan

**432 of 432 battles** (100%), 0 failed. Running 9 min, 2938 battles/h, about 0 min left (ends ~12:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.1 overall, first 100 13.8, last 100 12.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 144 | 0 | 93.31 | - | - | - | 12.6 |
| aa | 144 | 0 | 93.39 | +0.08 (6 robots) | ±0.28 | -0.35 .. +0.50 | 12.6 |
| ln | 144 | 0 | 94.68 | +1.33 (6 robots) | ±0.72 | +0.23 .. +2.43 | 14.2 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c +0.08 pts over 6 robots; 1% band ±0.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 432 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 13.6 a battle over the last 24 (first 24: 15.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:02:01 start prep
12:02:05 progress pushed to origin claude/pc-lines-t-progress (every 15 min)
12:03:56 prep exit=0 in 114 s
12:03:56 start livematch
12:03:56 watching livematch: 3 stop rule(s)
12:04:02 progress livematch: 0/248 (0%) battles, 0 failed
12:17:33 livematch exit=0 in 816 s
12:17:33 start scan
12:17:33 watching scan: 4 stop rule(s)
12:26:22 scan exit=0 in 529 s
12:26:22 start read
12:26:24 read exit=0 in 1 s
12:26:24 start pr
12:26:33 pr exit=0 in 8 s
12:26:33 ALLDONE
```
