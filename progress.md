# Queue pc-lines-p: progress

Updated 2026-12-22 19:06:10 PC time (19:06 UTC), runner pid 154160.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 17 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 17 min, 875 battles/h, about 0 min left (ends ~19:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.6 overall, first 100 16.3, last 100 27.1; engine disables 15.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.95 | - | - | - | 32.8 |
| bb | 124 | 0 | 83.83 | +0.35 (31 robots) | ±0.06 | +0.27 .. +0.44 | 14.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 889 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 876 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 2 min, 1873 battles/h, about 0 min left (ends ~19:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.8 overall, first 72 17.8, last 72 17.8; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 93.43 | - | - | - | 18.3 |
| aa | 24 | 0 | 92.74 | -0.69 (1 robots) | - | - | 14.5 |
| ln | 24 | 0 | 95.41 | +2.32 (1 robots) | - | - | 20.5 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.69 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 20.5 a battle over the last 24 (first 24: 20.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:44:06 start prep
18:44:24 progress pushed to origin claude/pc-lines-p-progress (every 15 min)
18:46:29 prep exit=0 in 142 s
18:46:29 start livematch
18:46:29 watching livematch: 3 stop rule(s)
18:47:08 progress livematch: 8/248 (3%) battles, 749/h, ETA 19 min, 0 failed, skips 5.9/battle (last 100), bb +0.42
19:03:29 livematch exit=0 in 1019 s
19:03:29 start scan
19:03:29 watching scan: 4 stop rule(s)
19:05:48 scan exit=0 in 138 s
19:05:48 start read
19:06:00 read exit=0 in 12 s
19:06:00 start pr
19:06:10 pr exit=0 in 9 s
19:06:10 ALLDONE
```
