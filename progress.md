# Queue pc-lines-w: progress

Updated 2026-12-23 15:22:54 PC time (15:22 UTC), runner pid 193504.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 10 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1065 battles/h, about 0 min left (ends ~15:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.0, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.83 | - | - | - | 11.9 |
| bb | 124 | 0 | 84.19 | +0.37 (31 robots) | ±0.05 | +0.28 .. +0.45 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 909 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 896 h before this step started: check it is not stale

### scan

**864 of 864 battles** (100%), 0 failed. Running 10 min, 5097 battles/h, about 0 min left (ends ~15:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.3 overall, first 100 15.5, last 100 15.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 288 | 0 | 98.49 | - | - | - | 14.8 |
| aa | 288 | 0 | 98.52 | +0.03 (12 robots) | ±0.14 | -0.18 .. +0.24 | 14.6 |
| ln | 288 | 0 | 99.66 | +1.16 (12 robots) | ±0.29 | +0.71 .. +1.60 | 16.6 |

APS = mean difference over the robots read x 12 panel robots / 12 pairings.
A/A: aa - c +0.03 pts over 12 robots; 1% band ±0.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 864 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 17.2 a battle over the last 24 (first 24: 16.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:56:50 start prep
14:56:53 progress pushed to origin claude/pc-lines-w-progress (every 15 min)
14:58:35 prep exit=0 in 105 s
14:58:35 start livematch
14:58:35 watching livematch: 3 stop rule(s)
14:58:52 progress livematch: 4/248 (2%) battles, 892/h, ETA 16 min, 0 failed, skips 0.2/battle (last 100)
15:12:33 livematch exit=0 in 838 s
15:12:33 start scan
15:12:33 watching scan: 4 stop rule(s)
15:22:44 scan exit=0 in 610 s
15:22:44 start read
15:22:46 read exit=0 in 1 s
15:22:46 start pr
15:22:54 pr exit=0 in 7 s
15:22:54 ALLDONE
```
