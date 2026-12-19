# Queue pc-heavy1: progress

Updated 2026-12-19 21:43:26 PC time (21:43 UTC), runner pid 180732.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 14 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1088 battles/h, about 0 min left (ends ~21:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.4, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.68 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.84 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.43 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 820 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 807 h before this step started: check it is not stale

### scan

**720 of 720 battles** (100%), 0 failed. Running 14 min, 3007 battles/h, about 0 min left (ends ~21:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.3 overall, first 100 23.9, last 100 23.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 240 | 0 | 94.21 | - | - | - | 22.3 |
| aa | 240 | 0 | 94.23 | +0.03 (10 robots) | ±0.32 | -0.46 .. +0.51 | 22.4 |
| hf | 240 | 0 | 94.32 | +0.10 (10 robots) | ±0.62 | -0.86 .. +1.05 | 22.2 |

APS = mean difference over the robots read x 10 panel robots / 10 pairings.
A/A: aa - c +0.03 pts over 10 robots; 1% band ±0.75 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 720 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 21.7 a battle over the last 24 (first 24: 28.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:13:32 start prep
21:13:34 progress pushed to origin claude/pc-heavy1-progress (every 15 min)
21:15:15 prep exit=0 in 103 s
21:15:15 start livematch
21:15:15 watching livematch: 3 stop rule(s)
21:15:33 progress livematch: 4/248 (2%) battles, 794/h, ETA 18 min, 0 failed, skips 0.2/battle (last 100)
21:28:55 livematch exit=0 in 820 s
21:28:55 start scan
21:28:55 watching scan: 4 stop rule(s)
21:43:17 scan exit=0 in 861 s
21:43:17 start read
21:43:19 read exit=0 in 1 s
21:43:19 start pr
21:43:26 pr exit=0 in 6 s
21:43:26 ALLDONE
```
