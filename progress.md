# Queue pc-fire-late2: progress

Updated 2026-12-20 00:41:28 PC time (00:41 UTC), runner pid 143472.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 12 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1091 battles/h, about 0 min left (ends ~00:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.7, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.07 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.18 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 823 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 810 h before this step started: check it is not stale

### scan

**720 of 720 battles** (100%), 0 failed. Running 12 min, 3460 battles/h, about 0 min left (ends ~00:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.2 overall, first 100 20.9, last 100 21.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 240 | 0 | 94.17 | - | - | - | 20.1 |
| aa | 240 | 0 | 94.23 | +0.06 (10 robots) | ±0.38 | -0.53 .. +0.65 | 20.4 |
| fl | 240 | 0 | 95.27 | +1.07 (10 robots) | ±1.27 | -0.88 .. +3.02 | 20.2 |

APS = mean difference over the robots read x 10 panel robots / 10 pairings.
A/A: aa - c +0.06 pts over 10 robots; 1% band ±0.75 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 720 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.6 a battle over the last 24 (first 24: 26.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:13:22 start prep
00:13:24 progress pushed to origin claude/pc-fire-late2-progress (every 15 min)
00:15:12 prep exit=0 in 110 s
00:15:12 start livematch
00:15:12 watching livematch: 3 stop rule(s)
00:15:22 progress livematch: 0/248 (0%) battles, 0 failed
00:28:50 livematch exit=0 in 818 s
00:28:50 start scan
00:28:50 watching scan: 4 stop rule(s)
00:41:19 scan exit=0 in 749 s
00:41:19 start read
00:41:21 read exit=0 in 1 s
00:41:21 start pr
00:41:28 pr exit=0 in 7 s
00:41:28 ALLDONE
```
