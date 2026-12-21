# Queue pc-lines-k: progress

Updated 2026-12-21 13:36:15 PC time (13:36 UTC), runner pid 138648.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 3 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1065 battles/h, about 0 min left (ends ~13:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.1, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.33 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.05 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 2.0 |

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

**72 of 72 battles** (100%), 0 failed. Running 3 min, 1601 battles/h, about 0 min left (ends ~13:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.0 overall, first 72 18.0, last 72 18.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 74.52 | - | - | - | 14.0 |
| aa | 24 | 0 | 72.71 | -1.81 (1 robots) | - | - | 14.5 |
| ln | 24 | 0 | 79.40 | +5.79 (1 robots) | - | - | 25.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -1.81 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 25.6 a battle over the last 24 (first 24: 25.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:17:38 start prep
13:17:40 progress pushed to origin claude/pc-lines-k-progress (every 15 min)
13:19:24 prep exit=0 in 106 s
13:19:24 start livematch
13:19:24 watching livematch: 3 stop rule(s)
13:19:39 progress livematch: 3/248 (1%) battles, 766/h, ETA 19 min, 0 failed, skips 0.3/battle (last 100)
13:33:22 livematch exit=0 in 837 s
13:33:22 start scan
13:33:22 watching scan: 4 stop rule(s)
13:36:04 scan exit=0 in 161 s
13:36:04 start read
13:36:07 read exit=0 in 2 s
13:36:07 start pr
13:36:15 pr exit=0 in 7 s
13:36:15 ALLDONE
```
