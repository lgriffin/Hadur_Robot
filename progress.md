# Queue pc-lines-zt: progress

Updated 2026-12-28 16:07:01 PC time (16:07 UTC), runner pid 10940.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `scan` done, exit 0 in 10 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 994 battles/h, about 0 min left (ends ~15:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.5 overall, first 100 7.5, last 100 9.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.99 | - | - | - | 13.4 |
| bb | 124 | 0 | 84.19 | +0.36 (31 robots) | ±0.05 | +0.29 .. +0.44 | 3.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1030 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1017 h before this step started: check it is not stale

### scan

**576 of 576 battles** (100%), 0 failed. Running 10 min, 3566 battles/h, about 0 min left (ends ~16:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 25.0 overall, first 100 29.3, last 100 16.2; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 90.39 | - | - | - | 25.3 |
| aa | 192 | 0 | 90.92 | +0.53 (4 robots) | ±0.61 | -0.40 .. +1.47 | 25.2 |
| ln | 192 | 0 | 94.81 | +4.16 (4 robots) | ±4.42 | -2.61 .. +10.93 | 24.6 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c +0.53 pts over 4 robots; 1% band ±0.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.2 a battle over the last 24 (first 24: 28.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:40:19 start prep
15:40:22 progress pushed to origin claude/pc-lines-zt-progress (every 15 min)
15:42:14 prep exit=0 in 114 s
15:42:14 start livematch
15:42:14 watching livematch: 3 stop rule(s)
15:42:21 progress livematch: 0/248 (0%) battles, 0 failed
15:57:12 livematch exit=0 in 898 s
15:57:12 start scan
15:57:12 watching scan: 4 stop rule(s)
16:06:53 scan exit=0 in 581 s
16:06:53 start read
16:06:54 read exit=0 in 0 s
16:06:54 start pr
16:07:01 pr exit=0 in 6 s
16:07:01 ALLDONE
```
