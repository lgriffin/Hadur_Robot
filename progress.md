# Queue pc-lines-zn: progress

Updated 2026-12-26 19:20:03 PC time (19:20 UTC), runner pid 40508.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1102 battles/h, about 0 min left (ends ~19:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.8, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.66 | - | - | - | 12.2 |
| bb | 124 | 0 | 84.21 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 985 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 972 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 2 min, 4118 battles/h, about 0 min left (ends ~19:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.9 overall, first 100 16.3, last 100 15.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 91.72 | - | - | - | 15.3 |
| aa | 48 | 0 | 92.07 | +0.35 (2 robots) | ±0.90 | -1.02 .. +1.72 | 15.0 |
| ln | 48 | 0 | 92.67 | +0.77 (2 robots) | ±0.89 | -0.59 .. +2.14 | 17.3 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.35 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.6 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:02:44 start prep
19:02:47 progress pushed to origin claude/pc-lines-zn-progress (every 15 min)
19:04:20 prep exit=0 in 96 s
19:04:20 start livematch
19:04:20 watching livematch: 3 stop rule(s)
19:04:45 progress livematch: 8/248 (3%) battles, 1191/h, ETA 12 min, 0 failed, skips 3.1/battle (last 100), bb +0.75
19:17:50 livematch exit=0 in 810 s
19:17:50 start scan
19:17:51 watching scan: 4 stop rule(s)
19:19:56 scan exit=0 in 125 s
19:19:56 start read
19:19:57 read exit=0 in 0 s
19:19:57 start pr
19:20:03 pr exit=0 in 5 s
19:20:03 ALLDONE
```
