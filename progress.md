# Queue pc-lines-zm: progress

Updated 2026-12-27 03:39:53 PC time (03:39 UTC), runner pid 20096.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 3 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1079 battles/h, about 0 min left (ends ~03:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.1, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.27 | - | - | - | 12.1 |
| bb | 124 | 0 | 84.11 | +0.35 (31 robots) | ±0.06 | +0.27 .. +0.44 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 994 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 981 h before this step started: check it is not stale

### scan

**216 of 216 battles** (100%), 0 failed. Running 3 min, 5043 battles/h, about 0 min left (ends ~03:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 15.9, last 100 15.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 95.95 | - | - | - | 15.0 |
| aa | 72 | 0 | 95.87 | -0.09 (3 robots) | ±0.21 | -0.40 .. +0.23 | 15.0 |
| ln | 72 | 0 | 97.15 | +1.24 (3 robots) | ±0.94 | -0.20 .. +2.67 | 16.8 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c -0.09 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.0 a battle over the last 24 (first 24: 17.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:21:42 start prep
03:21:45 progress pushed to origin claude/pc-lines-zm-progress (every 15 min)
03:23:24 prep exit=0 in 101 s
03:23:24 start livematch
03:23:24 watching livematch: 3 stop rule(s)
03:23:43 progress livematch: 4/248 (2%) battles, 754/h, ETA 19 min, 0 failed, skips 0.0/battle (last 100)
03:37:12 livematch exit=0 in 827 s
03:37:12 start scan
03:37:12 watching scan: 4 stop rule(s)
03:39:46 scan exit=0 in 154 s
03:39:46 start read
03:39:47 read exit=0 in 0 s
03:39:47 start pr
03:39:53 pr exit=0 in 6 s
03:39:53 ALLDONE
```
