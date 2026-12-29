# Queue pc-leads48: progress

Updated 2026-12-29 10:28:21 PC time (10:28 UTC), runner pid 45168.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 20 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1083 battles/h, about 0 min left (ends ~10:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 7.1, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.05 | - | - | - | 12.9 |
| bb | 124 | 0 | 84.21 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1048 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1035 h before this step started: check it is not stale

### scan

**1296 of 1296 battles** (100%), 0 failed. Running 20 min, 3809 battles/h, about 0 min left (ends ~10:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.2 overall, first 100 15.3, last 100 13.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 432 | 0 | 95.45 | - | - | - | 13.9 |
| aa | 432 | 0 | 95.81 | +0.36 (9 robots) | ±0.55 | -0.48 .. +1.20 | 14.2 |
| ln | 432 | 0 | 96.01 | +0.38 (9 robots) | ±0.60 | -0.53 .. +1.29 | 14.4 |

APS = mean difference over the robots read x 9 panel robots / 9 pairings.
A/A: aa - c +0.36 pts over 9 robots; 1% band ±0.56 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1296 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 13.8 a battle over the last 24 (first 24: 17.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:52:16 progress pushed to origin claude/pc-leads48-progress (every 15 min)
09:54:04 prep exit=0 in 110 s
09:54:04 start livematch
09:54:04 watching livematch: 3 stop rule(s)
09:54:15 progress livematch: 0/248 (0%) battles, 0 failed
10:07:48 livematch exit=0 in 824 s
10:07:48 start scan
10:07:48 watching scan: 4 stop rule(s)
10:24:34 progress scan: 1102/1296 (85%) battles, 3946/h, ETA 3 min, 0 failed, skips 13.7/battle (last 100), aa +0.39, ln +0.43
10:28:13 scan exit=0 in 1225 s
10:28:13 start read
10:28:14 read exit=0 in 0 s
10:28:14 start pr
10:28:21 pr exit=0 in 7 s
10:28:21 ALLDONE
```
