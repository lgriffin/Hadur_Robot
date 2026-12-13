# Queue pc-peak-k7: progress

Updated 2026-12-13 10:13:18 PC time (10:13 UTC), runner pid 59172.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 34 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1080 battles/h, about 0 min left (ends ~09:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.05 | - | - | - | 11.3 |
| bb | 124 | 0 | 83.75 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 664 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 651 h before this step started: check it is not stale

### scan

**384 of 384 battles** (100%), 0 failed. Running 34 min, 696 battles/h, about 0 min left (ends ~10:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.4 overall, first 100 7.8, last 100 8.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 47.51 | - | - | - | 8.1 |
| aa | 96 | 0 | 47.75 | +0.31 (4 robots) | ±1.57 | -2.09 .. +2.71 | 7.9 |
| pk5 | 96 | 0 | 50.18 | +3.40 (4 robots) | ±1.65 | +0.87 .. +5.92 | 8.3 |
| pk7 | 96 | 0 | 50.63 | +4.00 (4 robots) | ±1.86 | +1.16 .. +6.85 | 9.2 |

APS = mean difference over the robots read x 4 panel robots / 3 pairings.
A/A: aa - c +0.24 pts over 4 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 384 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 7.8 a battle over the last 24 (first 24: 8.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:23:23 progress pushed to origin claude/pc-peak-k7-progress (every 15 min)
09:25:49 prep exit=0 in 148 s
09:25:49 start livematch
09:25:49 watching livematch: 3 stop rule(s)
09:26:22 progress livematch: 19/248 (8%) battles, 2058/h, ETA 7 min, 0 failed, skips 8.2/battle (last 100), bb +0.32
09:39:35 livematch exit=0 in 826 s
09:39:35 start scan
09:39:35 watching scan: 4 stop rule(s)
09:56:36 progress scan: 194/384 (51%) battles, 684/h, ETA 17 min, 0 failed, skips 8.9/battle (last 100), aa +0.02, pk5 +3.93, pk7 +4.41
10:13:10 scan exit=0 in 2014 s
10:13:10 start read
10:13:12 read exit=0 in 1 s
10:13:12 start pr
10:13:18 pr exit=0 in 6 s
10:13:18 ALLDONE
```
