# Queue pc-lines-zf: progress

Updated 2026-12-24 13:07:29 PC time (13:07 UTC), runner pid 203268.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 4 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1073 battles/h, about 0 min left (ends ~13:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.1, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.88 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.28 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 931 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 918 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 4 min, 2157 battles/h, about 0 min left (ends ~13:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.8 overall, first 100 15.6, last 100 13.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 84.89 | - | - | - | 13.9 |
| aa | 48 | 0 | 85.19 | +0.30 (2 robots) | ±1.83 | -2.50 .. +3.10 | 15.9 |
| ln | 48 | 0 | 85.57 | +0.53 (2 robots) | ±2.41 | -3.17 .. +4.22 | 14.8 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.30 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 13.7 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:47:33 start prep
12:47:35 progress pushed to origin claude/pc-lines-zf-progress (every 15 min)
12:49:26 prep exit=0 in 113 s
12:49:26 start livematch
12:49:26 watching livematch: 3 stop rule(s)
12:49:33 progress livematch: 0/248 (0%) battles, 0 failed
13:03:18 livematch exit=0 in 832 s
13:03:18 start scan
13:03:18 watching scan: 4 stop rule(s)
13:07:19 scan exit=0 in 240 s
13:07:19 start read
13:07:21 read exit=0 in 2 s
13:07:21 start pr
13:07:29 pr exit=0 in 7 s
13:07:29 ALLDONE
```
