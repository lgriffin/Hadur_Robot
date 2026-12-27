# Queue pc-nv20: progress

Updated 2026-12-27 13:36:40 PC time (13:36 UTC), runner pid 24284.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 17 min
- `scan` done, exit 0 in 14 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 17 min, 895 battles/h, about 0 min left (ends ~13:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.3, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.23 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.25 | +0.31 (31 robots) | ±0.06 | +0.22 .. +0.39 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1003 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 990 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 14 min, 604 battles/h, about 0 min left (ends ~13:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.8 overall, first 100 16.8, last 100 16.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 39.24 | - | - | - | 16.2 |
| aa | 48 | 0 | 40.32 | +1.09 (2 robots) | ±1.33 | -0.95 .. +3.13 | 17.1 |
| nt | 48 | 0 | 34.85 | -4.93 (2 robots) | ±2.72 | -9.09 .. -0.78 | 17.0 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +1.09 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.4 a battle over the last 24 (first 24: 18.1) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:03:31 start prep
13:03:34 progress pushed to origin claude/pc-nv20-progress (every 15 min)
13:05:38 prep exit=0 in 127 s
13:05:38 start livematch
13:05:38 watching livematch: 3 stop rule(s)
13:06:32 progress livematch: 25/248 (10%) battles, 1656/h, ETA 8 min, 0 failed, skips 7.0/battle (last 100), bb +0.36
13:22:16 livematch exit=0 in 997 s
13:22:16 start scan
13:22:16 watching scan: 4 stop rule(s)
13:36:33 scan exit=0 in 857 s
13:36:33 start read
13:36:34 read exit=0 in 0 s
13:36:34 start pr
13:36:40 pr exit=0 in 6 s
13:36:40 ALLDONE
```
