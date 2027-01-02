# Queue pc-aps-check11: progress

Updated 2027-01-02 09:04:46 PC time (09:04 UTC), runner pid 32032.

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

**299 of 7314 battles** (4%), 0 failed. Running 21 min, 837 battles/h, about 8.4 h left (ends ~17:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 38.9 overall, first 100 37.8, last 100 35.3; engine disables 112.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 99 | 0 | 95.92 | - | - | - | 36.1 |
| aa | 98 | 0 | 96.02 | +0.07 (94 robots) | ±0.50 | -0.69 .. +0.83 | 40.7 |
| m | 102 | 0 | 96.11 | +0.45 (93 robots) | ±0.43 | -0.21 .. +1.12 | 39.9 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.07 pts over 94 robots; 1% band ±1.20 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 299 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | waiting | 299 of 400 battles to read |
| `skips 80 over 400 rise 2 arms c aa m` | halt | waiting | 299 of 400 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 4%) |

Stopping now would leave 7015 battles unrun (about 8.4 h); every battle already fought is kept and a rerun resumes from it.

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
```
