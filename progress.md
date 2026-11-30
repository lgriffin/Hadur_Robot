# Queue pc-sweep46: progress

Updated 2026-11-30 23:48:34 PC time (23:48 UTC), runner pid 70612.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 915 battles/h, about 0 min left (ends ~23:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.0, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 68.89 | - | - | - | 10.0 |
| bb | 62 | 0 | 84.35 | +0.39 (31 robots) | ±0.07 | +0.29 .. +0.50 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 365 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 352 h before this step started: check it is not stale

### screen

**1873 of 9504 battles** (20%), 0 failed. Running 45 min, 2420 battles/h, about 3.2 h left (ends ~02:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.0 overall, first 100 19.9, last 100 14.8; engine disables 38.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 156 | 0 | 85.90 | - | - | - | 16.1 |
| aa | 155 | 0 | 85.06 | -0.06 (79 robots) | ±0.06 | -0.16 .. +0.03 | 16.6 |
| sp2 | 160 | 0 | 83.87 | -0.12 (79 robots) | ±0.10 | -0.27 .. +0.04 | 16.9 |
| rp | 154 | 0 | 85.88 | +0.04 (79 robots) | ±0.08 | -0.09 .. +0.16 | 16.8 |
| pm | 158 | 0 | 85.40 | -0.00 (79 robots) | ±0.07 | -0.12 .. +0.11 | 19.2 |
| pmx | 158 | 0 | 84.89 | -0.04 (79 robots) | ±0.08 | -0.16 .. +0.09 | 16.3 |
| qw | 153 | 0 | 84.34 | -0.09 (79 robots) | ±0.07 | -0.20 .. +0.02 | 17.1 |
| hof | 155 | 0 | 83.80 | -0.13 (79 robots) | ±0.08 | -0.26 .. -0.00 | 16.5 |
| zl | 160 | 0 | 86.21 | +0.06 (79 robots) | ±0.06 | -0.03 .. +0.15 | 17.5 |
| fq | 153 | 0 | 85.36 | -0.01 (79 robots) | ±0.07 | -0.11 .. +0.10 | 17.8 |
| vj | 156 | 0 | 84.66 | -0.06 (79 robots) | ±0.10 | -0.22 .. +0.09 | 17.0 |
| gl | 155 | 0 | 85.79 | +0.03 (79 robots) | ±0.07 | -0.09 .. +0.14 | 16.7 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.77 pts over 79 robots; 1% band ±0.94 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1873 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.1 a battle over the last 24 (first 24: 22.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7631 battles unrun (about 3.2 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:47:53 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:47:53 start prep
22:47:55 progress pushed to origin claude/pc-sweep46-progress (every 15 min)
22:55:48 prep exit=0 in 475 s
22:55:48 start livematch
22:55:48 watching livematch: 3 stop rule(s)
22:55:57 progress livematch: 0/124 (0%) battles, 0 failed
23:03:56 livematch exit=0 in 487 s
23:03:56 start screen
23:03:56 watching screen: 4 stop rule(s)
23:26:17 progress screen: 991/9504 (10%) battles, 2662/h, ETA 3.2 h, 0 failed, skips 17.6/battle (last 100), aa +0.05, sp2 -0.01, rp +0.07, pm +0.05, pmx -0.03, qw -0.09, hof -0.17, zl +0.02, fq +0.02, vj -0.06, gl +0.05
```
