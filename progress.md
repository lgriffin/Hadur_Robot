# Queue pc-cover-rob: progress

Updated 2026-12-16 07:32:29 PC time (07:32 UTC), runner pid 108584.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 23 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1099 battles/h, about 0 min left (ends ~07:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 6.4, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.86 | - | - | - | 10.9 |
| bb | 124 | 0 | 84.00 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 733 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 720 h before this step started: check it is not stale

### scan

**96 of 96 battles** (100%), 0 failed. Running 23 min, 251 battles/h, about 0 min left (ends ~07:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 96 10.7, last 96 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 77.18 | - | - | - | 9.7 |
| aa | 24 | 0 | 77.83 | +0.64 (1 robots) | - | - | 11.8 |
| cp | 24 | 0 | 78.51 | +1.01 (1 robots) | - | - | 10.4 |
| pk | 24 | 0 | 79.22 | +1.71 (1 robots) | - | - | 11.0 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.64 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.0 a battle over the last 24 (first 24: 15.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:53:42 progress pushed to origin claude/pc-cover-rob-progress (every 15 min)
06:55:52 prep exit=0 in 132 s
06:55:52 start livematch
06:55:52 watching livematch: 3 stop rule(s)
06:56:42 progress livematch: 31/248 (12%) battles, 2262/h, ETA 6 min, 0 failed, skips 5.8/battle (last 100), bb +0.32
07:09:25 livematch exit=0 in 812 s
07:09:25 start scan
07:09:25 watching scan: 4 stop rule(s)
07:26:55 progress scan: 75/96 (78%) battles, 257/h, ETA 5 min, 0 failed, skips 11.3/battle (last 100), aa +0.56, cp +1.07, pk +1.50
07:32:20 scan exit=0 in 1375 s
07:32:20 start read
07:32:22 read exit=0 in 1 s
07:32:22 start pr
07:32:29 pr exit=0 in 7 s
07:32:29 ALLDONE
```
