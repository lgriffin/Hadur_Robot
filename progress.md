# Queue pc-cover-b: progress

Updated 2026-12-14 16:02:28 PC time (16:02 UTC), runner pid 81156.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 20 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1083 battles/h, about 0 min left (ends ~15:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.6, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.02 | - | - | - | 11.4 |
| bb | 124 | 0 | 83.98 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 694 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 681 h before this step started: check it is not stale

### scan

**216 of 216 battles** (100%), 0 failed. Running 20 min, 645 battles/h, about 0 min left (ends ~16:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.4, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 65.45 | - | - | - | 11.0 |
| aa | 72 | 0 | 65.47 | +0.02 (3 robots) | ±1.87 | -2.83 .. +2.88 | 11.1 |
| cv | 72 | 0 | 68.08 | +2.62 (3 robots) | ±1.60 | +0.17 .. +5.08 | 10.7 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c +0.02 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.2 a battle over the last 24 (first 24: 12.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:26:50 progress pushed to origin claude/pc-cover-b-progress (every 15 min)
15:28:29 prep exit=0 in 101 s
15:28:29 start livematch
15:28:29 watching livematch: 3 stop rule(s)
15:28:48 progress livematch: 5/248 (2%) battles, 942/h, ETA 15 min, 0 failed, skips 0.4/battle (last 100)
15:42:14 livematch exit=0 in 824 s
15:42:14 start scan
15:42:14 watching scan: 4 stop rule(s)
15:59:02 progress scan: 199/216 (92%) battles, 710/h, ETA 1 min, 0 failed, skips 10.6/battle (last 100), aa +0.17, cv +2.76
16:02:20 scan exit=0 in 1205 s
16:02:20 start read
16:02:21 read exit=0 in 1 s
16:02:21 start pr
16:02:28 pr exit=0 in 7 s
16:02:28 ALLDONE
```
