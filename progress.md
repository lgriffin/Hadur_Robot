# Queue pc-lines-zk: progress

Updated 2026-12-27 02:36:39 PC time (02:36 UTC), runner pid 44908.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~02:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.3, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.96 | - | - | - | 12.7 |
| bb | 124 | 0 | 83.99 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 993 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 980 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 2 min, 2855 battles/h, about 0 min left (ends ~02:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.8 overall, first 72 14.8, last 72 14.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 83.64 | - | - | - | 14.6 |
| aa | 24 | 0 | 83.76 | +0.12 (1 robots) | - | - | 13.9 |
| ln | 24 | 0 | 87.02 | +3.32 (1 robots) | - | - | 15.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.12 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.9 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:19:27 start prep
02:19:30 progress pushed to origin claude/pc-lines-zk-progress (every 15 min)
02:21:14 prep exit=0 in 106 s
02:21:14 start livematch
02:21:14 watching livematch: 3 stop rule(s)
02:21:28 progress livematch: 3/248 (1%) battles, 767/h, ETA 19 min, 0 failed, skips 0.0/battle (last 100)
02:35:02 livematch exit=0 in 828 s
02:35:02 start scan
02:35:02 watching scan: 4 stop rule(s)
02:36:33 scan exit=0 in 90 s
02:36:33 start read
02:36:34 read exit=0 in 0 s
02:36:34 start pr
02:36:39 pr exit=0 in 5 s
02:36:39 ALLDONE
```
