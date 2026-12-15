# Queue pc-aps-recheck: progress

Updated 2026-12-15 10:11:47 PC time (10:11 UTC), runner pid 159752.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 35 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1106 battles/h, about 0 min left (ends ~09:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.2, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.65 | - | - | - | 11.3 |
| bb | 124 | 0 | 83.60 | +0.33 (31 robots) | ±0.06 | +0.25 .. +0.41 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 712 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 699 h before this step started: check it is not stale

### scan

**216 of 216 battles** (100%), 0 failed. Running 35 min, 376 battles/h, about 0 min left (ends ~10:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.9 overall, first 100 9.0, last 100 8.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 42.33 | - | - | - | 8.7 |
| aa | 72 | 0 | 42.49 | +0.15 (3 robots) | ±4.33 | -6.48 .. +6.78 | 8.6 |
| m | 72 | 0 | 59.70 | +17.29 (3 robots) | ±12.57 | -1.95 .. +36.54 | 9.3 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c +0.15 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:21:55 progress pushed to origin claude/pc-aps-recheck-progress (every 15 min)
09:23:38 prep exit=0 in 106 s
09:23:38 start livematch
09:23:38 watching livematch: 3 stop rule(s)
09:23:53 progress livematch: 2/248 (1%) battles, 478/h, ETA 31 min, 0 failed, skips 7.5/battle (last 100)
09:37:06 livematch exit=0 in 807 s
09:37:06 start scan
09:37:06 watching scan: 3 stop rule(s)
09:54:08 progress scan: 111/216 (51%) battles, 391/h, ETA 16 min, 0 failed, skips 8.8/battle (last 100), aa -0.26, m +18.66
10:11:38 scan exit=0 in 2071 s
10:11:38 start read
10:11:39 read exit=0 in 1 s
10:11:39 start pr
10:11:47 pr exit=0 in 7 s
10:11:47 ALLDONE
```
