# Queue pc-aps-check: progress

Updated 2026-11-29 19:22:05 PC time (19:22 UTC), runner pid 45516.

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

**2242 of 7272 battles** (31%), 0 failed. Running 1.9 h, 1108 battles/h, about 4.5 h left (ends ~23:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.2 overall, first 100 37.7, last 100 43.9; engine disables 907.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 748 | 0 | 93.62 | - | - | - | 40.2 |
| aa | 747 | 0 | 93.92 | +0.26 (629 robots) | ±0.27 | -0.15 .. +0.67 | 38.7 |
| m | 747 | 0 | 94.05 | +0.27 (628 robots) | ±0.21 | -0.05 .. +0.60 | 38.6 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.26 pts over 629 robots; 1% band ±0.43 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2242 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 40.9 a battle over the last 200 (first 200: 35.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.26 pts over 629 robots, stop band ±0.50 |

Stopping now would leave 5030 battles unrun (about 4.5 h); every battle already fought is kept and a rerun resumes from it.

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
17:53:07 progress census: 522/7272 (7%) battles, 1376/h, ETA 4.9 h, 0 failed, skips 36.6/battle (last 100), aa +0.21, m +0.31
18:23:25 progress census: 1134/7272 (16%) battles, 1214/h, ETA 5.1 h, 0 failed, skips 41.0/battle (last 100), aa +0.37, m +0.47
18:53:53 progress census: 1719/7272 (24%) battles, 1154/h, ETA 4.8 h, 0 failed, skips 39.0/battle (last 100), aa +0.25, m +0.35
```
