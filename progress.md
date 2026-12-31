# Queue pc-aps-check9: progress

Updated 2026-12-31 20:35:02 PC time (20:35 UTC), runner pid 22296.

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

**2937 of 7314 battles** (40%), 0 failed. Running 2.9 h, 938 battles/h, about 4.7 h left (ends ~01:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 45.2 overall, first 100 37.3, last 100 53.0; engine disables 1481.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 978 | 0 | 95.65 | - | - | - | 47.5 |
| aa | 979 | 0 | 95.78 | +0.13 (769 robots) | ±0.17 | -0.13 .. +0.39 | 43.5 |
| m | 980 | 0 | 95.39 | -0.37 (767 robots) | ±0.19 | -0.66 .. -0.08 | 44.7 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.13 pts over 769 robots; 1% band ±0.37 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2937 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 47.4 a battle over the last 400 (first 400: 41.0) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 47.4 a battle over the last 400 (first 400: 41.0), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.13 pts over 769 robots, stop band ±0.43 |

Stopping now would leave 4377 battles unrun (about 4.7 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:33:18 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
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
```
