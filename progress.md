# Queue pc-lines-u: progress

Updated 2026-12-23 14:38:14 PC time (14:38 UTC), runner pid 49420.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 8 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1082 battles/h, about 0 min left (ends ~14:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 7.0, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.72 | - | - | - | 12.2 |
| bb | 124 | 0 | 83.87 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.43 | 2.4 |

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

**432 of 432 battles** (100%), 0 failed. Running 8 min, 3131 battles/h, about 0 min left (ends ~14:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.4 overall, first 100 14.5, last 100 13.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 144 | 0 | 92.20 | - | - | - | 12.9 |
| aa | 144 | 0 | 92.35 | +0.15 (6 robots) | ±0.54 | -0.67 .. +0.97 | 13.0 |
| ln | 144 | 0 | 93.97 | +1.70 (6 robots) | ±0.70 | +0.62 .. +2.77 | 14.2 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c +0.15 pts over 6 robots; 1% band ±0.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 432 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 13.6 a battle over the last 24 (first 24: 16.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:14:15 start prep
14:14:17 progress pushed to origin claude/pc-lines-u-progress (every 15 min)
14:16:02 prep exit=0 in 106 s
14:16:02 start livematch
14:16:02 watching livematch: 3 stop rule(s)
14:16:16 progress livematch: 3/248 (1%) battles, 766/h, ETA 19 min, 0 failed, skips 0.0/battle (last 100)
14:29:47 livematch exit=0 in 825 s
14:29:47 start scan
14:29:47 watching scan: 4 stop rule(s)
14:38:04 scan exit=0 in 496 s
14:38:04 start read
14:38:06 read exit=0 in 1 s
14:38:06 start pr
14:38:14 pr exit=0 in 8 s
14:38:14 ALLDONE
```
