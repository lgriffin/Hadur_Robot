# Queue pc-peak-k-inc: progress

Updated 2026-12-13 00:27:21 PC time (00:27 UTC), runner pid 96180.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 15 min
- `scan` done, exit 0 in 6 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1003 battles/h, about 0 min left (ends ~00:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.1 overall, first 100 8.4, last 100 9.5; engine disables 15.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.22 | - | - | - | 19.2 |
| bb | 124 | 0 | 83.75 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 654 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 641 h before this step started: check it is not stale

### scan

**96 of 96 battles** (100%), 0 failed. Running 6 min, 974 battles/h, about 0 min left (ends ~00:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 96 7.9, last 96 7.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 31.82 | - | - | - | 8.3 |
| aa | 24 | 0 | 30.09 | -1.72 (1 robots) | - | - | 7.7 |
| k3 | 24 | 0 | 31.91 | +0.95 (1 robots) | - | - | 6.7 |
| k5 | 24 | 0 | 34.58 | +3.62 (1 robots) | - | - | 9.1 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -1.72 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 6.4 a battle over the last 24 (first 24: 9.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:01:24 start prep
00:01:29 progress pushed to origin claude/pc-peak-k-inc-progress (every 15 min)
00:06:24 prep exit=0 in 299 s
00:06:24 start livematch
00:06:24 watching livematch: 3 stop rule(s)
00:06:26 progress livematch: 0/248 (0%) battles, 0 failed
00:21:14 livematch exit=0 in 890 s
00:21:14 start scan
00:21:15 watching scan: 4 stop rule(s)
00:27:09 scan exit=0 in 354 s
00:27:09 start read
00:27:12 read exit=0 in 2 s
00:27:12 start pr
00:27:21 pr exit=0 in 8 s
00:27:21 ALLDONE
```
