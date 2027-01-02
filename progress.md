# Queue pc-aps-check11: progress

Updated 2027-01-02 10:05:22 PC time (10:05 UTC), runner pid 32032.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 972 battles/h, about 0 min left (ends ~08:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 7.7, last 100 7.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.31 | - | - | - | 13.5 |
| bb | 62 | 0 | 84.06 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1143 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1130 h before this step started: check it is not stale

### census

**1080 of 7314 battles** (15%), 0 failed. Running 1.4 h, 724 battles/h, about 8.6 h left (ends ~18:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 40.1 overall, first 100 37.8, last 100 36.6; engine disables 438.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 362 | 0 | 96.01 | - | - | - | 40.5 |
| aa | 357 | 0 | 95.86 | -0.15 (331 robots) | ±0.25 | -0.53 .. +0.23 | 38.7 |
| m | 361 | 0 | 96.05 | +0.11 (330 robots) | ±0.27 | -0.31 .. +0.52 | 41.2 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c -0.15 pts over 331 robots; 1% band ±0.62 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1080 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 44.1 a battle over the last 400 (first 400: 36.0) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 44.1 a battle over the last 400 (first 400: 36.0), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 15%) |

Stopping now would leave 6234 battles unrun (about 8.6 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:34:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
08:34:29 start prep
08:34:32 progress pushed to origin claude/pc-aps-check11-progress (every 15 min)
08:35:41 prep exit=0 in 71 s
08:35:41 start livematch
08:35:41 watching livematch: 3 stop rule(s)
08:36:30 progress livematch: 26/124 (21%) battles, 1897/h, ETA 3 min, 0 failed, skips 9.8/battle (last 100), bb +0.28
08:43:20 livematch exit=0 in 459 s
08:43:20 start census
08:43:20 watching census: 6 stop rule(s)
09:06:51 progress census: 326/7314 (4%) battles, 834/h, ETA 8.4 h, 0 failed, skips 35.3/battle (last 100), aa -0.14, m +0.26
09:37:05 progress census: 738/7314 (10%) battles, 814/h, ETA 8.1 h, 0 failed, skips 50.4/battle (last 100), aa -0.16, m +0.21
```
