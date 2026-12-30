# Queue pc-removal-lines: progress

Updated 2026-12-30 10:44:50 PC time (10:44 UTC), runner pid 23536.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1056 battles/h, about 0 min left (ends ~10:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.3 overall, first 100 7.4, last 100 8.8; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.21 | - | - | - | 14.3 |
| bb | 124 | 0 | 83.18 | +0.31 (31 robots) | ±0.07 | +0.20 .. +0.41 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1073 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1060 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 2 min, 4831 battles/h, about 0 min left (ends ~10:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.2 overall, first 100 16.6, last 100 15.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 84.65 | - | - | - | 16.0 |
| aa | 48 | 0 | 85.21 | +0.04 (2 robots) | ±0.15 | -0.19 .. +0.26 | 16.3 |
| ln | 48 | 0 | 91.41 | +0.42 (2 robots) | ±0.48 | -0.31 .. +1.15 | 16.2 |

APS = mean difference over the robots read x 2 panel robots / 31 pairings.
A/A: aa - c +0.56 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.5 a battle over the last 24 (first 24: 16.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:26:32 start prep
10:26:35 progress pushed to origin claude/pc-removal-lines-progress (every 15 min)
10:28:49 prep exit=0 in 136 s
10:28:49 start livematch
10:28:49 watching livematch: 3 stop rule(s)
10:29:33 progress livematch: 16/248 (6%) battles, 1301/h, ETA 11 min, 0 failed, skips 8.0/battle (last 100), bb +0.37
10:42:54 livematch exit=0 in 845 s
10:42:54 start scan
10:42:54 watching scan: 4 stop rule(s)
10:44:42 scan exit=0 in 107 s
10:44:42 start read
10:44:43 read exit=0 in 1 s
10:44:43 start pr
10:44:50 pr exit=0 in 7 s
10:44:50 ALLDONE
```
