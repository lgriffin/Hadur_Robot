# Queue pc-sweep46: progress

Updated 2026-11-30 23:33:22 PC time (23:33 UTC), runner pid 70612.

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

**1267 of 9504 battles** (13%), 0 failed. Running 29 min, 2583 battles/h, about 3.2 h left (ends ~02:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.4 overall, first 100 19.9, last 100 18.9; engine disables 31.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 103 | 0 | 85.45 | - | - | - | 16.4 |
| aa | 109 | 0 | 85.21 | -0.01 (66 robots) | ±0.08 | -0.13 .. +0.10 | 16.3 |
| sp2 | 106 | 0 | 83.52 | -0.13 (66 robots) | ±0.17 | -0.38 .. +0.13 | 16.5 |
| rp | 106 | 0 | 86.04 | +0.05 (65 robots) | ±0.08 | -0.07 .. +0.17 | 16.8 |
| pm | 105 | 0 | 85.74 | +0.01 (65 robots) | ±0.11 | -0.16 .. +0.18 | 20.4 |
| pmx | 105 | 0 | 85.01 | -0.03 (66 robots) | ±0.10 | -0.18 .. +0.12 | 16.3 |
| qw | 106 | 0 | 84.26 | -0.09 (66 robots) | ±0.07 | -0.19 .. +0.01 | 17.5 |
| hof | 105 | 0 | 83.04 | -0.17 (66 robots) | ±0.09 | -0.31 .. -0.03 | 17.0 |
| zl | 106 | 0 | 85.54 | +0.02 (66 robots) | ±0.06 | -0.08 .. +0.11 | 17.9 |
| fq | 106 | 0 | 85.20 | -0.01 (66 robots) | ±0.08 | -0.13 .. +0.11 | 18.7 |
| vj | 106 | 0 | 84.17 | -0.10 (66 robots) | ±0.11 | -0.26 .. +0.07 | 17.7 |
| gl | 104 | 0 | 86.13 | +0.05 (65 robots) | ±0.11 | -0.12 .. +0.21 | 17.0 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.18 pts over 66 robots; 1% band ±1.14 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1267 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.9 a battle over the last 24 (first 24: 22.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8237 battles unrun (about 3.2 h); every battle already fought is kept and a rerun resumes from it.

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
