# Queue pc-skipfire: progress

Updated 2026-12-15 02:30:48 PC time (02:30 UTC), runner pid 155852.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 20 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1061 battles/h, about 0 min left (ends ~02:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.8, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.84 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.50 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 704 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 691 h before this step started: check it is not stale

### scan

**1296 of 1296 battles** (100%), 0 failed. Running 20 min, 3977 battles/h, about 0 min left (ends ~02:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 28.2 overall, first 100 30.4, last 100 26.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 432 | 0 | 94.49 | - | - | - | 28.6 |
| aa | 432 | 0 | 94.80 | +2.80 (9 robots) | ±4.64 | -4.30 .. +9.89 | 28.2 |
| sf | 432 | 0 | 94.87 | +2.00 (9 robots) | ±2.00 | -1.06 .. +5.06 | 27.9 |

APS = mean difference over the robots read x 9 panel robots / 1 pairings.
A/A: aa - c +0.31 pts over 9 robots; 1% band ±0.56 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1296 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:55:29 progress pushed to origin claude/pc-skipfire-progress (every 15 min)
01:57:05 prep exit=0 in 98 s
01:57:05 start livematch
01:57:05 watching livematch: 3 stop rule(s)
01:57:27 progress livematch: 6/248 (2%) battles, 975/h, ETA 15 min, 0 failed, skips 2.8/battle (last 100)
02:11:06 livematch exit=0 in 841 s
02:11:06 start scan
02:11:06 watching scan: 3 stop rule(s)
02:27:48 progress scan: 1121/1296 (86%) battles, 4029/h, ETA 3 min, 0 failed, skips 29.3/battle (last 100), aa +4.54, sf +3.90
02:30:39 scan exit=0 in 1173 s
02:30:39 start read
02:30:41 read exit=0 in 1 s
02:30:41 start pr
02:30:48 pr exit=0 in 6 s
02:30:48 ALLDONE
```
