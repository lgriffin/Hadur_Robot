# Queue pc-nv18: progress

Updated 2026-12-26 23:31:55 PC time (23:31 UTC), runner pid 8008.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 16 min
- `scan` done, exit 0 in 32 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 930 battles/h, about 0 min left (ends ~22:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 5.9, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.84 | - | - | - | 11.4 |
| bb | 124 | 0 | 83.84 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 989 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 976 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 32 min, 244 battles/h, about 0 min left (ends ~23:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.0 overall, first 100 14.5, last 100 15.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 33.51 | - | - | - | 14.8 |
| aa | 48 | 0 | 33.83 | +0.32 (2 robots) | ±1.63 | -2.18 .. +2.82 | 15.0 |
| nt | 48 | 0 | 39.47 | +5.80 (2 robots) | ±42.20 | -58.80 .. +70.40 | 15.2 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.32 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.0 a battle over the last 24 (first 24: 12.2) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:42:00 progress pushed to origin claude/pc-nv18-progress (every 15 min)
22:43:44 prep exit=0 in 106 s
22:43:44 start livematch
22:43:44 watching livematch: 3 stop rule(s)
22:43:58 progress livematch: 2/248 (1%) battles, 511/h, ETA 29 min, 0 failed, skips 7.5/battle (last 100), bb +0.15
22:59:44 livematch exit=0 in 960 s
22:59:44 start scan
22:59:44 watching scan: 4 stop rule(s)
23:14:11 progress scan: 77/144 (53%) battles, 320/h, ETA 13 min, 0 failed, skips 14.8/battle (last 100), aa +0.78, nt +6.27
23:31:48 scan exit=0 in 1924 s
23:31:48 start read
23:31:49 read exit=0 in 0 s
23:31:49 start pr
23:31:55 pr exit=0 in 5 s
23:31:55 ALLDONE
```
