# Queue pc-x2-yield: progress

Updated 2026-12-21 00:46:29 PC time (00:46 UTC), runner pid 135872.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1061 battles/h, about 0 min left (ends ~00:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.5, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.80 | - | - | - | 11.5 |
| bb | 124 | 0 | 84.13 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 847 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 834 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 2 min, 2441 battles/h, about 0 min left (ends ~00:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.3 overall, first 72 20.3, last 72 20.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 81.79 | - | - | - | 14.5 |
| aa | 24 | 0 | 81.28 | -0.51 (1 robots) | - | - | 14.7 |
| py | 24 | 0 | 83.35 | +1.81 (1 robots) | - | - | 31.8 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.51 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.2 a battle over the last 24 (first 24: 22.7) |
| `skips 60 over 24 arms py` | halt | ok | 31.8 a battle over the last 24 (first 24: 31.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:28:45 start prep
00:28:48 progress pushed to origin claude/pc-x2-yield-progress (every 15 min)
00:30:31 prep exit=0 in 105 s
00:30:31 start livematch
00:30:31 watching livematch: 3 stop rule(s)
00:30:46 progress livematch: 3/248 (1%) battles, 715/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
00:44:33 livematch exit=0 in 841 s
00:44:33 start scan
00:44:33 watching scan: 5 stop rule(s)
00:46:19 scan exit=0 in 106 s
00:46:19 start read
00:46:21 read exit=0 in 2 s
00:46:21 start pr
00:46:29 pr exit=0 in 7 s
00:46:29 ALLDONE
```
