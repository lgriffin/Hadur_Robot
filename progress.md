# Queue pc-lines-zr: progress

Updated 2026-12-28 00:49:56 PC time (00:49 UTC), runner pid 53648.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1077 battles/h, about 0 min left (ends ~00:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 7.2, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.92 | - | - | - | 12.8 |
| bb | 124 | 0 | 83.87 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1015 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1002 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 2 min, 5722 battles/h, about 0 min left (ends ~00:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.1 overall, first 100 16.9, last 100 15.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 97.44 | - | - | - | 15.9 |
| aa | 48 | 0 | 97.56 | +0.12 (2 robots) | ±0.04 | +0.07 .. +0.17 | 16.2 |
| ln | 48 | 0 | 98.95 | +1.44 (2 robots) | ±1.11 | -0.26 .. +3.15 | 16.2 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.12 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 14.4 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:32:39 start prep
00:32:42 progress pushed to origin claude/pc-lines-zr-progress (every 15 min)
00:34:30 prep exit=0 in 110 s
00:34:30 start livematch
00:34:30 watching livematch: 3 stop rule(s)
00:34:40 progress livematch: 0/248 (0%) battles, 0 failed
00:48:19 livematch exit=0 in 829 s
00:48:19 start scan
00:48:19 watching scan: 4 stop rule(s)
00:49:50 scan exit=0 in 90 s
00:49:50 start read
00:49:50 read exit=0 in 0 s
00:49:50 start pr
00:49:56 pr exit=0 in 5 s
00:49:56 ALLDONE
```
