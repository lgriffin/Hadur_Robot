# Queue pc-aps-check9: progress

Updated 2026-12-31 18:03:32 PC time (18:03 UTC), runner pid 22296.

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

**398 of 7314 battles** (5%), 0 failed. Running 20 min, 1206 battles/h, about 5.7 h left (ends ~23:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 41.1 overall, first 100 37.3, last 100 40.7; engine disables 162.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 135 | 0 | 96.04 | - | - | - | 45.7 |
| aa | 129 | 0 | 96.05 | +0.25 (120 robots) | ±0.38 | -0.34 .. +0.83 | 35.1 |
| m | 134 | 0 | 95.79 | -0.11 (120 robots) | ±0.39 | -0.70 .. +0.48 | 42.3 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.25 pts over 120 robots; 1% band ±1.04 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 398 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | waiting | 398 of 400 battles to read |
| `skips 80 over 400 rise 2 arms c aa m` | halt | waiting | 398 of 400 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 5%) |

Stopping now would leave 6916 battles unrun (about 5.7 h); every battle already fought is kept and a rerun resumes from it.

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
```
