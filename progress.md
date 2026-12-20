# Queue pc-copy-own: progress

Updated 2026-12-20 07:31:43 PC time (07:31 UTC), runner pid 174896.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 12 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1077 battles/h, about 0 min left (ends ~07:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.5, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.03 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.73 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 829 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 816 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 12 min, 354 battles/h, about 0 min left (ends ~07:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.5 overall, first 72 12.5, last 72 12.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 76.32 | - | - | - | 13.0 |
| aa | 24 | 0 | 76.29 | -0.03 (1 robots) | - | - | 12.7 |
| ow | 24 | 0 | 78.88 | +2.58 (1 robots) | - | - | 11.8 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.03 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.4 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:03:50 start prep
07:03:53 progress pushed to origin claude/pc-copy-own-progress (every 15 min)
07:05:33 prep exit=0 in 102 s
07:05:33 start livematch
07:05:33 watching livematch: 3 stop rule(s)
07:05:51 progress livematch: 4/248 (2%) battles, 793/h, ETA 18 min, 0 failed, skips 0.5/battle (last 100)
07:19:22 livematch exit=0 in 829 s
07:19:22 start scan
07:19:22 watching scan: 4 stop rule(s)
07:31:34 scan exit=0 in 731 s
07:31:34 start read
07:31:36 read exit=0 in 1 s
07:31:36 start pr
07:31:43 pr exit=0 in 6 s
07:31:43 ALLDONE
```
