# Queue pc-lines-s: progress

Updated 2026-12-22 22:39:29 PC time (22:39 UTC), runner pid 156744.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 16 min
- `scan` done, exit 0 in 6 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 927 battles/h, about 0 min left (ends ~22:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.4 overall, first 100 11.8, last 100 18.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.39 | - | - | - | 17.6 |
| bb | 124 | 0 | 84.30 | +0.38 (31 robots) | ±0.07 | +0.28 .. +0.48 | 11.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 893 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 880 h before this step started: check it is not stale

### scan

**432 of 432 battles** (100%), 0 failed. Running 6 min, 4664 battles/h, about 0 min left (ends ~22:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 27.7 overall, first 100 29.3, last 100 21.5; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 144 | 0 | 95.91 | - | - | - | 26.4 |
| aa | 144 | 0 | 95.77 | -0.14 (6 robots) | ±0.10 | -0.29 .. +0.01 | 26.3 |
| ln | 144 | 0 | 97.31 | +1.48 (6 robots) | ±1.10 | -0.21 .. +3.16 | 30.4 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c -0.14 pts over 6 robots; 1% band ±0.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 432 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 23.5 a battle over the last 24 (first 24: 31.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:15:01 start prep
22:15:04 progress pushed to origin claude/pc-lines-s-progress (every 15 min)
22:17:42 prep exit=0 in 160 s
22:17:42 start livematch
22:17:42 watching livematch: 3 stop rule(s)
22:18:03 progress livematch: 4/248 (2%) battles, 679/h, ETA 22 min, 0 failed, skips 0.2/battle (last 100)
22:33:45 livematch exit=0 in 962 s
22:33:45 start scan
22:33:45 watching scan: 4 stop rule(s)
22:39:18 scan exit=0 in 333 s
22:39:18 start read
22:39:21 read exit=0 in 2 s
22:39:21 start pr
22:39:29 pr exit=0 in 8 s
22:39:29 ALLDONE
```
