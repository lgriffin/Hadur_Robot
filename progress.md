# Queue pc-lines-jan1: progress

Updated 2027-01-01 21:00:35 PC time (21:00 UTC), runner pid 61280.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 4 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1066 battles/h, about 0 min left (ends ~20:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 7.1, last 100 7.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.46 | - | - | - | 12.8 |
| bb | 124 | 0 | 83.74 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.44 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1131 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1118 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 4 min, 2036 battles/h, about 0 min left (ends ~21:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 100 14.6, last 100 13.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 84.88 | - | - | - | 13.9 |
| aa | 48 | 0 | 85.28 | +0.39 (2 robots) | ±0.84 | -0.88 .. +1.67 | 14.1 |
| ln | 48 | 0 | 93.76 | +8.68 (2 robots) | ±13.26 | -11.61 .. +28.97 | 13.8 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.39 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 12.6 a battle over the last 24 (first 24: 14.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:40:15 start prep
20:40:18 progress pushed to origin claude/pc-lines-jan1-progress (every 15 min)
20:42:14 prep exit=0 in 118 s
20:42:14 start livematch
20:42:14 watching livematch: 3 stop rule(s)
20:42:16 progress livematch: 0/248 (0%) battles, 0 failed
20:56:11 livematch exit=0 in 837 s
20:56:11 start scan
20:56:11 watching scan: 4 stop rule(s)
21:00:26 scan exit=0 in 254 s
21:00:26 start read
21:00:28 read exit=0 in 1 s
21:00:28 start pr
21:00:35 pr exit=0 in 7 s
21:00:35 ALLDONE
```
