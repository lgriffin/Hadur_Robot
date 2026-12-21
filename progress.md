# Queue pc-lines-l: progress

Updated 2026-12-21 13:56:26 PC time (13:56 UTC), runner pid 164496.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 4 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1074 battles/h, about 0 min left (ends ~13:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.3, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.85 | - | - | - | 12.2 |
| bb | 124 | 0 | 84.09 | +0.19 (31 robots) | ±0.03 | +0.14 .. +0.23 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 2217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 860 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 847 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 4 min, 1995 battles/h, about 0 min left (ends ~13:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.9 overall, first 100 25.7, last 100 23.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 77.04 | - | - | - | 24.0 |
| aa | 48 | 0 | 77.36 | +0.32 (2 robots) | ±1.81 | -2.46 .. +3.09 | 24.6 |
| ln | 48 | 0 | 80.47 | +3.27 (2 robots) | ±0.72 | +2.16 .. +4.37 | 26.1 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.32 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 24.6 a battle over the last 24 (first 24: 27.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:36:20 start prep
13:36:22 progress pushed to origin claude/pc-lines-l-progress (every 15 min)
13:38:05 prep exit=0 in 105 s
13:38:05 start livematch
13:38:05 watching livematch: 3 stop rule(s)
13:38:21 progress livematch: 3/248 (1%) battles, 671/h, ETA 22 min, 0 failed, skips 0.0/battle (last 100)
13:51:56 livematch exit=0 in 831 s
13:51:56 start scan
13:51:56 watching scan: 4 stop rule(s)
13:56:16 scan exit=0 in 259 s
13:56:16 start read
13:56:18 read exit=0 in 2 s
13:56:18 start pr
13:56:26 pr exit=0 in 8 s
13:56:26 ALLDONE
```
