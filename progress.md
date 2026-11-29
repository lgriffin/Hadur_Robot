# Queue pc-aps-check: progress

Updated 2026-11-29 17:51:06 PC time (17:51 UTC), runner pid 45516.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 948 battles/h, about 0 min left (ends ~17:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.1, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.39 | - | - | - | 10.2 |
| bb | 62 | 0 | 83.98 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 336 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 323 h before this step started: check it is not stale

### census

**486 of 7272 battles** (7%), 0 failed. Running 21 min, 1406 battles/h, about 4.8 h left (ends ~22:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 36.6 overall, first 100 37.7, last 100 37.4; engine disables 169.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 160 | 0 | 93.73 | - | - | - | 38.8 |
| aa | 163 | 0 | 94.32 | +0.21 (152 robots) | ±0.38 | -0.37 .. +0.79 | 34.9 |
| m | 163 | 0 | 94.22 | +0.27 (150 robots) | ±0.40 | -0.35 .. +0.89 | 36.2 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.21 pts over 152 robots; 1% band ±0.93 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 486 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 38.8 a battle over the last 200 (first 200: 35.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 7%) |

Stopping now would leave 6786 battles unrun (about 4.8 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:20:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
17:20:48 start prep
17:20:51 progress pushed to origin claude/pc-aps-check-progress (every 15 min)
17:22:30 prep exit=0 in 102 s
17:22:30 start livematch
17:22:30 watching livematch: 3 stop rule(s)
17:22:49 progress livematch: 2/124 (2%) battles, 397/h, ETA 18 min, 0 failed, skips 1.0/battle (last 100)
17:30:21 livematch exit=0 in 470 s
17:30:21 start census
17:30:21 watching census: 5 stop rule(s)
```
