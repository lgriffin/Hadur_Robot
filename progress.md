# Queue pc-lines-v: progress

Updated 2026-12-23 14:56:44 PC time (14:56 UTC), runner pid 161608.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 3 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1107 battles/h, about 0 min left (ends ~14:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.8, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.33 | - | - | - | 11.5 |
| bb | 124 | 0 | 84.03 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.7 |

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

**288 of 288 battles** (100%), 0 failed. Running 3 min, 5840 battles/h, about 0 min left (ends ~14:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.1 overall, first 100 16.9, last 100 15.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 95.11 | - | - | - | 15.4 |
| aa | 96 | 0 | 95.32 | +0.21 (4 robots) | ±0.60 | -0.70 .. +1.13 | 15.2 |
| ln | 96 | 0 | 96.07 | +0.86 (4 robots) | ±0.31 | +0.39 .. +1.33 | 17.7 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c +0.21 pts over 4 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 288 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.6 a battle over the last 24 (first 24: 19.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:38:20 start prep
14:38:22 progress pushed to origin claude/pc-lines-v-progress (every 15 min)
14:40:08 prep exit=0 in 108 s
14:40:08 start livematch
14:40:08 watching livematch: 3 stop rule(s)
14:40:21 progress livematch: 3/248 (1%) battles, 824/h, ETA 18 min, 0 failed, skips 0.0/battle (last 100)
14:53:34 livematch exit=0 in 806 s
14:53:34 start scan
14:53:34 watching scan: 4 stop rule(s)
14:56:32 scan exit=0 in 177 s
14:56:32 start read
14:56:34 read exit=0 in 1 s
14:56:34 start pr
14:56:44 pr exit=0 in 10 s
14:56:44 ALLDONE
```
