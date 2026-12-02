# Queue pc-simplelock: progress

Updated 2026-12-02 23:08:05 PC time (23:08 UTC), runner pid 56952.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 896 battles/h, about 0 min left (ends ~22:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.2, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.65 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.06 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 413 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 400 h before this step started: check it is not stale

### census

**419 of 7272 battles** (6%), 0 failed. Running 20 min, 1265 battles/h, about 5.4 h left (ends ~04:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 35.8 overall, first 100 36.1, last 100 35.4; engine disables 142.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 139 | 0 | 93.30 | - | - | - | 35.5 |
| aa | 139 | 0 | 93.65 | +0.25 (134 robots) | ±0.44 | -0.42 .. +0.92 | 36.7 |
| sk | 141 | 0 | 93.32 | -0.35 (132 robots) | ±0.53 | -1.15 .. +0.46 | 35.3 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.25 pts over 134 robots; 1% band ±1.00 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 419 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 36.0 a battle over the last 200 (first 200: 35.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 6%) |
| `futility sk below 0.02 after 30%` | finish | waiting | checks from 30% of the battles (now 6%) |

Stopping now would leave 6853 battles unrun (about 5.4 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:37:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:37:48 start prep
22:37:50 progress pushed to origin claude/pc-simplelock-progress (every 15 min)
22:39:54 prep exit=0 in 126 s
22:39:54 start livematch
22:39:54 watching livematch: 3 stop rule(s)
22:40:49 progress livematch: 27/124 (22%) battles, 1789/h, ETA 3 min, 0 failed, skips 5.0/battle (last 100), bb +0.17
22:48:12 livematch exit=0 in 498 s
22:48:12 start census
22:48:12 watching census: 6 stop rule(s)
```
