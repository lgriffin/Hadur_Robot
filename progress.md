# Queue pc-nv-ghost: progress

Updated 2026-12-19 20:37:12 PC time (20:37 UTC), runner pid 151020.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 4 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1061 battles/h, about 0 min left (ends ~20:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.1, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.72 | - | - | - | 11.1 |
| bb | 124 | 0 | 83.33 | +0.32 (31 robots) | ±0.06 | +0.23 .. +0.41 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 819 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 806 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 4 min, 975 battles/h, about 0 min left (ends ~20:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.9 overall, first 72 8.9, last 72 8.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 27.05 | - | - | - | 7.3 |
| aa | 24 | 0 | 25.86 | -1.19 (1 robots) | - | - | 7.3 |
| gh | 24 | 0 | 71.44 | +44.98 (1 robots) | - | - | 11.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -1.19 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 8.0 a battle over the last 24 (first 24: 10.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:16:46 start prep
20:16:48 progress pushed to origin claude/pc-nv-ghost-progress (every 15 min)
20:18:36 prep exit=0 in 110 s
20:18:36 start livematch
20:18:36 watching livematch: 3 stop rule(s)
20:18:46 progress livematch: 0/248 (0%) battles, 0 failed
20:32:38 livematch exit=0 in 841 s
20:32:38 start scan
20:32:38 watching scan: 4 stop rule(s)
20:37:04 scan exit=0 in 265 s
20:37:04 start read
20:37:05 read exit=0 in 1 s
20:37:05 start pr
20:37:12 pr exit=0 in 6 s
20:37:12 ALLDONE
```
