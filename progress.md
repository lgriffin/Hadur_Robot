# Queue pc-keepout: progress

Updated 2026-12-10 15:19:50 PC time (15:19 UTC), runner pid 155224.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 9 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 833 battles/h, about 0 min left (ends ~15:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.6 overall, first 100 1.6, last 100 1.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.08 | - | - | - | 3.2 |
| bb | 62 | 0 | 84.76 | +0.35 (31 robots) | ±0.06 | +0.25 .. +0.45 | 0.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 597 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 584 h before this step started: check it is not stale

### scan

**1089 of 2520 battles** (43%), 0 failed. Running 14 min, 4835 battles/h, about 18 min left (ends ~15:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.2 overall, first 100 3.8, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 82.85 | - | - | - | 6.3 |
| aa | 121 | 0 | 83.29 | +0.45 (35 robots) | ±0.99 | -1.07 .. +1.97 | 6.1 |
| rf | 120 | 0 | 83.32 | +0.15 (35 robots) | ±0.49 | -0.60 .. +0.91 | 6.6 |
| k1 | 120 | 0 | 83.48 | +0.32 (35 robots) | ±0.61 | -0.61 .. +1.25 | 6.2 |
| k2 | 122 | 0 | 83.25 | +0.09 (35 robots) | ±0.45 | -0.61 .. +0.78 | 6.1 |
| k3 | 121 | 0 | 82.78 | -0.38 (35 robots) | ±0.91 | -1.77 .. +1.02 | 6.2 |
| k4 | 119 | 0 | 82.26 | -0.90 (35 robots) | ±1.05 | -2.51 .. +0.72 | 6.4 |
| k5 | 123 | 0 | 80.89 | -2.27 (35 robots) | ±2.25 | -5.71 .. +1.18 | 5.8 |
| k6 | 121 | 0 | 83.41 | +0.25 (35 robots) | ±0.33 | -0.26 .. +0.77 | 6.0 |

APS = mean difference over the robots read x 35 panel robots / 35 pairings.
A/A: aa - c +0.45 pts over 35 robots; 1% band ±1.06 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1089 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 122 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1431 battles unrun (about 18 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:49:32 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:49:32 start prep
14:49:34 progress pushed to origin claude/pc-keepout-progress (every 15 min)
14:57:23 prep exit=0 in 471 s
14:57:23 start livematch
14:57:23 watching livematch: 3 stop rule(s)
14:57:36 progress livematch: 0/124 (0%) battles, 0 failed
15:06:19 livematch exit=0 in 535 s
15:06:19 start scan
15:06:19 watching scan: 4 stop rule(s)
```
