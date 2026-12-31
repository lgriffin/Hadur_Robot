# Queue pc-aps-check9: progress

Updated 2026-12-31 21:05:20 PC time (21:05 UTC), runner pid 22296.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `read` pending
- `pr` pending
- `own` pending
- `ownread` pending
- `prown` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~17:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.9, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.44 | - | - | - | 12.9 |
| bb | 62 | 0 | 82.97 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1104 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1091 h before this step started: check it is not stale

### census

**3356 of 7314 battles** (46%), 0 failed. Running 3.4 h, 834 battles/h, about 4.7 h left (ends ~01:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 45.1 overall, first 100 37.3, last 100 36.8; engine disables 1684.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1120 | 0 | 95.64 | - | - | - | 46.9 |
| aa | 1118 | 0 | 95.76 | +0.11 (846 robots) | ±0.16 | -0.14 .. +0.35 | 44.0 |
| m | 1118 | 0 | 95.35 | -0.36 (845 robots) | ±0.18 | -0.63 .. -0.09 | 44.5 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.11 pts over 846 robots; 1% band ±0.35 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3356 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 44.6 a battle over the last 400 (first 400: 41.0) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 44.6 a battle over the last 400 (first 400: 41.0), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.11 pts over 846 robots, stop band ±0.41 |

Stopping now would leave 3958 battles unrun (about 4.7 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:33:18 start prep
17:33:21 progress pushed to origin claude/pc-aps-check9-progress (every 15 min)
17:35:24 prep exit=0 in 125 s
17:35:24 start livematch
17:35:24 watching livematch: 3 stop rule(s)
17:36:19 progress livematch: 25/124 (20%) battles, 1625/h, ETA 4 min, 0 failed, skips 7.1/battle (last 100), bb +0.42
17:43:44 livematch exit=0 in 500 s
17:43:44 start census
17:43:44 watching census: 6 stop rule(s)
18:06:34 progress census: 463/7314 (6%) battles, 1217/h, ETA 5.6 h, 0 failed, skips 37.9/battle (last 100), aa +0.24, m -0.21
18:36:53 progress census: 1011/7314 (14%) battles, 1094/h, ETA 5.8 h, 0 failed, skips 46.3/battle (last 100), aa +0.17, m -0.35
19:07:11 progress census: 1506/7314 (21%) battles, 974/h, ETA 6.0 h, 0 failed, skips 48.9/battle (last 100), aa +0.19, m -0.44
19:37:29 progress census: 2017/7314 (28%) battles, 1014/h, ETA 5.2 h, 0 failed, skips 43.1/battle (last 100), aa +0.13, m -0.33
20:07:46 progress census: 2511/7314 (34%) battles, 974/h, ETA 4.9 h, 0 failed, skips 49.3/battle (last 100), aa +0.11, m -0.34
20:38:02 progress census: 2977/7314 (41%) battles, 928/h, ETA 4.7 h, 0 failed, skips 45.9/battle (last 100), aa +0.13, m -0.37
```
