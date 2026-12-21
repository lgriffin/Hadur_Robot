# Queue pc-squirrel-idle: progress

Updated 2026-12-21 14:14:02 PC time (14:14 UTC), runner pid 165732.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1065 battles/h, about 0 min left (ends ~14:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.3, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.31 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.70 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.47 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 860 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 847 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 2 min, 2681 battles/h, about 0 min left (ends ~14:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.3 overall, first 72 16.3, last 72 16.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 95.08 | - | - | - | 16.5 |
| aa | 24 | 0 | 95.14 | +0.07 (1 robots) | - | - | 15.8 |
| si | 24 | 0 | 98.30 | +3.19 (1 robots) | - | - | 16.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.07 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.2 a battle over the last 24 (first 24: 21.1) |
| `skips 60 over 24 arms si` | halt | ok | 16.6 a battle over the last 24 (first 24: 16.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:56:31 start prep
13:56:34 progress pushed to origin claude/pc-squirrel-idle-progress (every 15 min)
13:58:17 prep exit=0 in 105 s
13:58:17 start livematch
13:58:17 watching livematch: 3 stop rule(s)
13:58:32 progress livematch: 3/248 (1%) battles, 716/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
14:12:15 livematch exit=0 in 838 s
14:12:15 start scan
14:12:15 watching scan: 5 stop rule(s)
14:13:52 scan exit=0 in 96 s
14:13:52 start read
14:13:54 read exit=0 in 2 s
14:13:54 start pr
14:14:02 pr exit=0 in 7 s
14:14:02 ALLDONE
```
