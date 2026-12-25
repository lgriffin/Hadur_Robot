# Queue pc-lines-zh: progress

Updated 2026-12-25 18:02:14 PC time (18:02 UTC), runner pid 195688.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1036 battles/h, about 0 min left (ends ~18:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.8, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.96 | - | - | - | 13.0 |
| bb | 124 | 0 | 84.11 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 960 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 947 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 2 min, 2368 battles/h, about 0 min left (ends ~18:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.0 overall, first 72 16.0, last 72 16.0; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 79.92 | - | - | - | 13.8 |
| aa | 24 | 0 | 79.12 | -0.80 (1 robots) | - | - | 14.0 |
| ln | 24 | 0 | 86.11 | +6.60 (1 robots) | - | - | 20.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.80 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 20.2 a battle over the last 24 (first 24: 20.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:43:51 start prep
17:43:54 progress pushed to origin claude/pc-lines-zh-progress (every 15 min)
17:45:53 prep exit=0 in 121 s
17:45:53 start livematch
17:45:53 watching livematch: 3 stop rule(s)
17:46:53 progress livematch: 34/248 (14%) battles, 2022/h, ETA 6 min, 0 failed, skips 8.8/battle (last 100), bb +0.32
18:00:14 livematch exit=0 in 861 s
18:00:14 start scan
18:00:14 watching scan: 4 stop rule(s)
18:02:04 scan exit=0 in 109 s
18:02:04 start read
18:02:06 read exit=0 in 2 s
18:02:06 start pr
18:02:14 pr exit=0 in 7 s
18:02:14 ALLDONE
```
