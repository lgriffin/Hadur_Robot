# Queue pc-lines-f: progress

Updated 2026-12-21 00:28:40 PC time (00:28 UTC), runner pid 170036.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 7 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1082 battles/h, about 0 min left (ends ~00:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.0, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.84 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.05 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.43 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 846 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 833 h before this step started: check it is not stale

### scan

**576 of 576 battles** (100%), 0 failed. Running 7 min, 4893 battles/h, about 0 min left (ends ~00:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.7 overall, first 100 18.4, last 100 16.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 97.42 | - | - | - | 14.2 |
| aa | 192 | 0 | 97.39 | -0.03 (8 robots) | ±0.19 | -0.32 .. +0.27 | 14.2 |
| ln | 192 | 0 | 98.28 | +0.88 (8 robots) | ±0.48 | +0.15 .. +1.61 | 24.7 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -0.03 pts over 8 robots; 1% band ±0.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.4 a battle over the last 24 (first 24: 19.9) |
| `skips 60 over 24 arms ln` | halt | ok | 21.8 a battle over the last 24 (first 24: 25.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:05:29 start prep
00:05:32 progress pushed to origin claude/pc-lines-f-progress (every 15 min)
00:07:27 prep exit=0 in 118 s
00:07:27 start livematch
00:07:27 watching livematch: 3 stop rule(s)
00:07:30 progress livematch: 0/248 (0%) battles, 0 failed
00:21:12 livematch exit=0 in 825 s
00:21:12 start scan
00:21:12 watching scan: 5 stop rule(s)
00:28:16 scan exit=0 in 423 s
00:28:16 start read
00:28:18 read exit=0 in 2 s
00:28:18 start pr
00:28:40 pr exit=0 in 21 s
00:28:40 ALLDONE
```
