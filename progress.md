# Queue pc-lines-ze: progress

Updated 2026-12-24 12:47:26 PC time (12:47 UTC), runner pid 206868.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `scan` done, exit 0 in 3 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1019 battles/h, about 0 min left (ends ~12:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.7 overall, first 100 8.6, last 100 9.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.68 | - | - | - | 14.6 |
| bb | 124 | 0 | 83.81 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 4.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 931 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 918 h before this step started: check it is not stale

### scan

**288 of 288 battles** (100%), 0 failed. Running 3 min, 5127 battles/h, about 0 min left (ends ~12:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.3 overall, first 100 16.8, last 100 16.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 96.20 | - | - | - | 15.8 |
| aa | 96 | 0 | 96.11 | -0.09 (4 robots) | ±0.21 | -0.41 .. +0.23 | 15.8 |
| ln | 96 | 0 | 97.50 | +1.34 (4 robots) | ±1.38 | -0.77 .. +3.45 | 17.3 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c -0.09 pts over 4 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 288 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 17.8 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:27:15 start prep
12:27:17 progress pushed to origin claude/pc-lines-ze-progress (every 15 min)
12:29:17 prep exit=0 in 122 s
12:29:17 start livematch
12:29:17 watching livematch: 3 stop rule(s)
12:30:18 progress livematch: 34/248 (14%) battles, 2023/h, ETA 6 min, 0 failed, skips 8.4/battle (last 100), bb +0.32
12:43:54 livematch exit=0 in 876 s
12:43:54 start scan
12:43:54 watching scan: 4 stop rule(s)
12:47:16 scan exit=0 in 202 s
12:47:16 start read
12:47:19 read exit=0 in 2 s
12:47:19 start pr
12:47:26 pr exit=0 in 7 s
12:47:26 ALLDONE
```
