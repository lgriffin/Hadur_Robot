# Queue pc-cover-inc: progress

Updated 2026-12-14 13:06:28 PC time (13:06 UTC), runner pid 124764.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 7 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1081 battles/h, about 0 min left (ends ~12:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.8, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.63 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.86 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.46 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 691 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 678 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 7 min, 1239 battles/h, about 0 min left (ends ~13:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.4 overall, first 100 8.8, last 100 8.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 35.29 | - | - | - | 8.7 |
| aa | 48 | 0 | 33.61 | -0.56 (1 robots) | - | - | 8.3 |
| cp | 48 | 0 | 36.79 | +0.78 (1 robots) | - | - | 8.3 |

APS = mean difference over the robots read x 1 panel robots / 3 pairings.
A/A: aa - c -1.68 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 7.9 a battle over the last 24 (first 24: 10.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:43:57 start prep
12:44:00 progress pushed to origin claude/pc-cover-inc-progress (every 15 min)
12:45:35 prep exit=0 in 98 s
12:45:35 start livematch
12:45:35 watching livematch: 3 stop rule(s)
12:45:58 progress livematch: 8/248 (3%) battles, 1301/h, ETA 11 min, 0 failed, skips 4.1/battle (last 100), bb +0.62
12:59:21 livematch exit=0 in 825 s
12:59:21 start scan
12:59:21 watching scan: 4 stop rule(s)
13:06:19 scan exit=0 in 418 s
13:06:19 start read
13:06:21 read exit=0 in 1 s
13:06:21 start pr
13:06:28 pr exit=0 in 6 s
13:06:28 ALLDONE
```
