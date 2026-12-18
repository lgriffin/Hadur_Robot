# Queue pc-inc-cap: progress

Updated 2026-12-18 21:25:27 PC time (21:25 UTC), runner pid 160684.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 11 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1076 battles/h, about 0 min left (ends ~21:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.1, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.06 | - | - | - | 12.2 |
| bb | 124 | 0 | 84.22 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 795 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 782 h before this step started: check it is not stale

### scan

**96 of 96 battles** (100%), 0 failed. Running 11 min, 507 battles/h, about 0 min left (ends ~21:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.1 overall, first 96 9.1, last 96 9.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 37.86 | - | - | - | 8.8 |
| aa | 24 | 0 | 37.82 | -0.04 (1 robots) | - | - | 7.8 |
| pc | 24 | 0 | 46.17 | +8.33 (1 robots) | - | - | 9.3 |
| pd | 24 | 0 | 49.63 | +11.78 (1 robots) | - | - | 10.4 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.04 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 8.4 a battle over the last 24 (first 24: 9.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:57:35 start prep
20:57:38 progress pushed to origin claude/pc-inc-cap-progress (every 15 min)
21:00:06 prep exit=0 in 151 s
21:00:06 start livematch
21:00:06 watching livematch: 3 stop rule(s)
21:00:37 progress livematch: 17/248 (7%) battles, 2023/h, ETA 7 min, 0 failed, skips 8.5/battle (last 100), bb +0.20
21:13:56 livematch exit=0 in 829 s
21:13:56 start scan
21:13:56 watching scan: 4 stop rule(s)
21:25:17 scan exit=0 in 681 s
21:25:17 start read
21:25:19 read exit=0 in 2 s
21:25:19 start pr
21:25:27 pr exit=0 in 7 s
21:25:27 ALLDONE
```
