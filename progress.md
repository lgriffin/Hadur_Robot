# Queue pc-lines-d: progress

Updated 2026-12-20 16:24:36 PC time (16:24 UTC), runner pid 196884.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 5 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1070 battles/h, about 0 min left (ends ~16:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 6.7, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.24 | - | - | - | 11.2 |
| bb | 124 | 0 | 83.64 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 838 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 825 h before this step started: check it is not stale

### scan

**288 of 288 battles** (100%), 0 failed. Running 5 min, 3665 battles/h, about 0 min left (ends ~16:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.0 overall, first 100 18.9, last 100 17.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 93.50 | - | - | - | 14.0 |
| aa | 96 | 0 | 93.44 | -0.05 (4 robots) | ±0.14 | -0.27 .. +0.16 | 13.4 |
| ln | 96 | 0 | 94.68 | +1.21 (4 robots) | ±1.08 | -0.45 .. +2.87 | 26.5 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c -0.05 pts over 4 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 288 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.5 a battle over the last 24 (first 24: 18.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:03:54 start prep
16:03:56 progress pushed to origin claude/pc-lines-d-progress (every 15 min)
16:05:50 prep exit=0 in 116 s
16:05:50 start livematch
16:05:50 watching livematch: 3 stop rule(s)
16:05:54 progress livematch: 0/248 (0%) battles, 0 failed
16:19:45 livematch exit=0 in 834 s
16:19:45 start scan
16:19:45 watching scan: 4 stop rule(s)
16:24:27 scan exit=0 in 282 s
16:24:27 start read
16:24:29 read exit=0 in 1 s
16:24:29 start pr
16:24:36 pr exit=0 in 7 s
16:24:36 ALLDONE
```
