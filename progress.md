# Queue pc-keepout: progress

Updated 2026-12-10 15:34:59 PC time (15:34 UTC), runner pid 155224.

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

**2302 of 2520 battles** (91%), 0 failed. Running 29 min, 4820 battles/h, about 3 min left (ends ~15:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 3.8, last 100 7.0; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 254 | 0 | 83.36 | - | - | - | 6.5 |
| aa | 257 | 0 | 83.37 | +0.01 (35 robots) | ±0.35 | -0.52 .. +0.55 | 6.1 |
| rf | 258 | 0 | 83.42 | +0.06 (35 robots) | ±0.39 | -0.54 .. +0.67 | 6.6 |
| k1 | 257 | 0 | 83.48 | +0.12 (35 robots) | ±0.35 | -0.42 .. +0.66 | 6.3 |
| k2 | 257 | 0 | 83.32 | -0.04 (35 robots) | ±0.38 | -0.62 .. +0.54 | 6.2 |
| k3 | 255 | 0 | 82.96 | -0.40 (35 robots) | ±0.72 | -1.51 .. +0.71 | 6.2 |
| k4 | 252 | 0 | 82.34 | -1.02 (35 robots) | ±1.07 | -2.65 .. +0.62 | 6.3 |
| k5 | 257 | 0 | 80.83 | -2.53 (35 robots) | ±2.11 | -5.75 .. +0.69 | 6.0 |
| k6 | 255 | 0 | 83.55 | +0.19 (35 robots) | ±0.32 | -0.30 .. +0.69 | 6.2 |

APS = mean difference over the robots read x 35 panel robots / 35 pairings.
A/A: aa - c +0.01 pts over 35 robots; 1% band ±0.73 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2302 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 6.6 a battle over the last 200 (first 200: 6.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 218 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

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
15:27:57 progress scan: 1705/2520 (68%) battles, 4729/h, ETA 10 min, 0 failed, skips 6.2/battle (last 100), aa +0.15, rf -0.06, k1 -0.07, k2 +0.04, k3 -0.46, k4 -1.15, k5 -2.54, k6 +0.07
```
