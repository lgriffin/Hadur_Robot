# Queue pc-aps-check9: progress

Updated 2026-12-31 18:33:51 PC time (18:33 UTC), runner pid 22296.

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

**965 of 7314 battles** (13%), 0 failed. Running 50 min, 1112 battles/h, about 5.7 h left (ends ~00:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 43.9 overall, first 100 37.3, last 100 41.7; engine disables 456.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 324 | 0 | 95.63 | - | - | - | 47.2 |
| aa | 321 | 0 | 95.83 | +0.18 (294 robots) | ±0.25 | -0.20 .. +0.56 | 41.5 |
| m | 320 | 0 | 95.35 | -0.34 (291 robots) | ±0.28 | -0.76 .. +0.09 | 43.0 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.18 pts over 294 robots; 1% band ±0.65 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 965 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 45.7 a battle over the last 400 (first 400: 41.0) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 45.7 a battle over the last 400 (first 400: 41.0), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 13%) |

Stopping now would leave 6349 battles unrun (about 5.7 h); every battle already fought is kept and a rerun resumes from it.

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
```
