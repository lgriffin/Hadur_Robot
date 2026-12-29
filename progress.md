# Queue pc-nv23b: progress

Updated 2026-12-29 09:18:13 PC time (09:18 UTC), runner pid 46424.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 16 min
- `scan` done, exit 0 in 53 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 917 battles/h, about 0 min left (ends ~08:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.4, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.86 | - | - | - | 12.0 |
| bb | 124 | 0 | 84.04 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1046 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1033 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 53 min, 168 battles/h, about 0 min left (ends ~09:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.0 overall, first 100 23.1, last 100 22.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 59.22 | - | - | - | 23.1 |
| aa | 48 | 0 | 58.56 | -0.67 (1 robots) | - | - | 22.9 |
| am | 48 | 0 | 60.52 | +1.63 (1 robots) | - | - | 23.1 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.67 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 21.6 a battle over the last 24 (first 24: 23.3) |
| `stall 60m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:08:25 prep exit=0 in 166 s
08:08:25 start livematch
08:08:25 watching livematch: 3 stop rule(s)
08:08:39 progress livematch: 2/248 (1%) battles, 511/h, ETA 29 min, 0 failed, skips 8.0/battle (last 100), bb +0.15
08:24:39 livematch exit=0 in 973 s
08:24:39 start scan
08:24:39 watching scan: 4 stop rule(s)
08:38:53 progress scan: 36/144 (25%) battles, 152/h, ETA 43 min, 0 failed, skips 23.7/battle (last 100), aa +2.57, am +1.19
09:09:05 progress scan: 117/144 (81%) battles, 162/h, ETA 10 min, 0 failed, skips 23.4/battle (last 100), aa -0.47, am +2.28
09:18:04 scan exit=0 in 3204 s
09:18:04 start read
09:18:06 read exit=0 in 2 s
09:18:06 start pr
09:18:13 pr exit=0 in 6 s
09:18:13 ALLDONE
```
