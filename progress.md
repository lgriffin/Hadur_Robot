# Queue pc-aps-check10: progress

Updated 2027-01-01 11:16:04 PC time (11:16 UTC), runner pid 32164.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 7 min
- `census` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 7 min, 1041 battles/h, about 0 min left (ends ~08:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.7, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.59 | - | - | - | 12.3 |
| bb | 62 | 0 | 84.21 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1119 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1106 h before this step started: check it is not stale

### census

**2167 of 7314 battles** (30%), 0 failed. Running 2.9 h, 688 battles/h, about 7.5 h left (ends ~18:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 40.3 overall, first 100 42.2, last 100 29.2; engine disables 926.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 724 | 0 | 95.71 | - | - | - | 42.5 |
| aa | 724 | 0 | 95.71 | -0.01 (610 robots) | ±0.19 | -0.31 .. +0.29 | 38.9 |
| m | 719 | 0 | 95.93 | +0.22 (606 robots) | ±0.25 | -0.17 .. +0.60 | 39.4 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c -0.01 pts over 610 robots; 1% band ±0.43 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2167 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 36.8 a battle over the last 400 (first 400: 46.1) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 36.8 a battle over the last 400 (first 400: 46.1), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.01 pts over 610 robots, stop band ±0.50 |

Stopping now would leave 5147 battles unrun (about 7.5 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:14:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
08:14:24 start prep
08:14:27 progress pushed to origin claude/pc-aps-check10-progress (every 15 min)
08:15:18 prep exit=0 in 54 s
08:15:18 start livematch
08:15:18 watching livematch: 3 stop rule(s)
08:15:24 progress livematch: 0/124 (0%) battles, 0 failed
08:22:27 livematch exit=0 in 428 s
08:22:27 start census
08:22:27 watching census: 6 stop rule(s)
08:45:40 progress census: 291/7314 (4%) battles, 752/h, ETA 9.3 h, 0 failed, skips 51.5/battle (last 100), aa +0.49, m +0.65
09:15:57 progress census: 668/7314 (9%) battles, 754/h, ETA 8.8 h, 0 failed, skips 35.4/battle (last 100), aa +0.26, m +0.29
09:46:10 progress census: 1054/7314 (14%) battles, 768/h, ETA 8.2 h, 0 failed, skips 50.2/battle (last 100), aa +0.02, m +0.25
10:16:25 progress census: 1453/7314 (20%) battles, 782/h, ETA 7.5 h, 0 failed, skips 37.7/battle (last 100), aa -0.02, m +0.10
10:46:42 progress census: 1832/7314 (25%) battles, 752/h, ETA 7.3 h, 0 failed, skips 37.9/battle (last 100), aa -0.01, m +0.10
```
