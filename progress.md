# Queue pc-lines-zc: progress

Updated 2026-12-24 12:07:39 PC time (12:07 UTC), runner pid 191636.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 1 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1040 battles/h, about 0 min left (ends ~12:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 7.0, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.81 | - | - | - | 12.3 |
| bb | 124 | 0 | 83.82 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 930 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 917 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 1 min, 3747 battles/h, about 0 min left (ends ~12:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.5 overall, first 72 15.5, last 72 15.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 95.37 | - | - | - | 14.7 |
| aa | 24 | 0 | 95.66 | +0.29 (1 robots) | - | - | 15.9 |
| ln | 24 | 0 | 96.55 | +1.03 (1 robots) | - | - | 15.8 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.29 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.8 a battle over the last 24 (first 24: 15.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:50:03 start prep
11:50:06 progress pushed to origin claude/pc-lines-zc-progress (every 15 min)
11:52:01 prep exit=0 in 118 s
11:52:01 start livematch
11:52:01 watching livematch: 3 stop rule(s)
11:52:04 progress livematch: 0/248 (0%) battles, 0 failed
12:06:19 livematch exit=0 in 858 s
12:06:19 start scan
12:06:19 watching scan: 4 stop rule(s)
12:07:29 scan exit=0 in 69 s
12:07:29 start read
12:07:31 read exit=0 in 2 s
12:07:31 start pr
12:07:39 pr exit=0 in 7 s
12:07:39 ALLDONE
```
