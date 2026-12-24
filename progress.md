# Queue pc-yield-dh: progress

Updated 2026-12-24 23:55:59 PC time (23:55 UTC), runner pid 201784.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1058 battles/h, about 0 min left (ends ~23:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.0 overall, first 100 7.4, last 100 7.9; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.01 | - | - | - | 13.5 |
| bb | 124 | 0 | 83.68 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 942 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 929 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 2 min, 2608 battles/h, about 0 min left (ends ~23:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.4 overall, first 72 16.4, last 72 16.4; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 98.03 | - | - | - | 17.7 |
| aa | 24 | 0 | 97.80 | -0.23 (1 robots) | - | - | 15.3 |
| yr | 24 | 0 | 99.22 | +1.30 (1 robots) | - | - | 16.3 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.23 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.9 a battle over the last 24 (first 24: 17.8) |
| `skips 60 over 24 arms yr` | halt | ok | 16.3 a battle over the last 24 (first 24: 16.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:38:12 start prep
23:38:15 progress pushed to origin claude/pc-yield-dh-progress (every 15 min)
23:40:05 prep exit=0 in 113 s
23:40:05 start livematch
23:40:05 watching livematch: 3 stop rule(s)
23:40:13 progress livematch: 0/248 (0%) battles, 0 failed
23:54:09 livematch exit=0 in 844 s
23:54:09 start scan
23:54:09 watching scan: 5 stop rule(s)
23:55:49 scan exit=0 in 99 s
23:55:49 start read
23:55:51 read exit=0 in 2 s
23:55:51 start pr
23:55:59 pr exit=0 in 7 s
23:55:59 ALLDONE
```
