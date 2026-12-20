# Queue pc-lines98: progress

Updated 2026-12-20 10:55:35 PC time (10:55 UTC), runner pid 177160.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 7 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1085 battles/h, about 0 min left (ends ~10:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.02 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.00 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 833 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 820 h before this step started: check it is not stale

### scan

**576 of 576 battles** (100%), 0 failed. Running 7 min, 4718 battles/h, about 0 min left (ends ~10:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.4 overall, first 100 17.7, last 100 21.3; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 97.84 | - | - | - | 14.8 |
| aa | 192 | 0 | 97.67 | -0.17 (8 robots) | ±0.18 | -0.44 .. +0.11 | 14.7 |
| ln | 192 | 0 | 99.35 | +1.60 (8 robots) | ±0.52 | +0.81 .. +2.39 | 25.6 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -0.17 pts over 8 robots; 1% band ±0.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 20.5 a battle over the last 24 (first 24: 21.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:32:39 start prep
10:32:42 progress pushed to origin claude/pc-lines98-progress (every 15 min)
10:34:23 prep exit=0 in 103 s
10:34:23 start livematch
10:34:23 watching livematch: 3 stop rule(s)
10:34:40 progress livematch: 4/248 (2%) battles, 839/h, ETA 17 min, 0 failed, skips 0.2/battle (last 100)
10:48:06 livematch exit=0 in 822 s
10:48:06 start scan
10:48:06 watching scan: 4 stop rule(s)
10:55:25 scan exit=0 in 439 s
10:55:25 start read
10:55:27 read exit=0 in 1 s
10:55:27 start pr
10:55:35 pr exit=0 in 7 s
10:55:35 ALLDONE
```
