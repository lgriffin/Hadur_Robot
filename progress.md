# Queue pc-lines-i: progress

Updated 2026-12-21 09:38:21 PC time (09:38 UTC), runner pid 183804.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 5 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1067 battles/h, about 0 min left (ends ~09:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.2, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.15 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.98 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 856 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 843 h before this step started: check it is not stale

### scan

**288 of 288 battles** (100%), 0 failed. Running 5 min, 3781 battles/h, about 0 min left (ends ~09:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.6 overall, first 100 24.7, last 100 23.9; engine disables 6.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 94.27 | - | - | - | 22.7 |
| aa | 96 | 0 | 93.90 | -0.37 (4 robots) | ±0.44 | -1.04 .. +0.31 | 24.8 |
| ln | 96 | 0 | 95.62 | +1.53 (4 robots) | ±0.85 | +0.23 .. +2.83 | 23.3 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c -0.37 pts over 4 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 288 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 22.8 a battle over the last 24 (first 24: 23.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:17:35 start prep
09:17:38 progress pushed to origin claude/pc-lines-i-progress (every 15 min)
09:19:40 prep exit=0 in 124 s
09:19:40 start livematch
09:19:40 watching livematch: 3 stop rule(s)
09:20:37 progress livematch: 34/248 (14%) battles, 2171/h, ETA 6 min, 0 failed, skips 7.9/battle (last 100), bb +0.31
09:33:37 livematch exit=0 in 836 s
09:33:37 start scan
09:33:37 watching scan: 4 stop rule(s)
09:38:11 scan exit=0 in 274 s
09:38:11 start read
09:38:13 read exit=0 in 2 s
09:38:13 start pr
09:38:21 pr exit=0 in 7 s
09:38:21 ALLDONE
```
