# Queue pc-lines-zq: progress

Updated 2026-12-27 21:31:16 PC time (21:31 UTC), runner pid 23776.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 1 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~21:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.7, last 100 7.2; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.22 | - | - | - | 12.9 |
| bb | 124 | 0 | 84.07 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1012 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 999 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 1 min, 3813 battles/h, about 0 min left (ends ~21:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.7 overall, first 72 14.7, last 72 14.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 94.90 | - | - | - | 14.1 |
| aa | 24 | 0 | 95.13 | +0.23 (1 robots) | - | - | 13.9 |
| ln | 24 | 0 | 95.85 | +0.84 (1 robots) | - | - | 16.0 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.23 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.0 a battle over the last 24 (first 24: 16.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:14:20 start prep
21:14:23 progress pushed to origin claude/pc-lines-zq-progress (every 15 min)
21:16:13 prep exit=0 in 112 s
21:16:13 start livematch
21:16:13 watching livematch: 3 stop rule(s)
21:16:22 progress livematch: 0/248 (0%) battles, 0 failed
21:30:01 livematch exit=0 in 828 s
21:30:01 start scan
21:30:01 watching scan: 4 stop rule(s)
21:31:09 scan exit=0 in 68 s
21:31:09 start read
21:31:10 read exit=0 in 0 s
21:31:10 start pr
21:31:16 pr exit=0 in 5 s
21:31:16 ALLDONE
```
