# Queue pc-sweep46: progress

Updated 2026-12-01 00:03:46 PC time (00:03 UTC), runner pid 70612.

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

**2465 of 9504 battles** (26%), 0 failed. Running 60 min, 2370 battles/h, about 3.0 h left (ends ~03:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.8 overall, first 100 19.9, last 100 15.2; engine disables 53.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 207 | 0 | 85.95 | - | - | - | 15.9 |
| aa | 207 | 0 | 85.20 | -0.06 (91 robots) | ±0.05 | -0.14 .. +0.02 | 16.4 |
| sp2 | 203 | 0 | 84.01 | -0.12 (90 robots) | ±0.10 | -0.27 .. +0.03 | 17.1 |
| rp | 204 | 0 | 86.18 | +0.06 (90 robots) | ±0.06 | -0.03 .. +0.14 | 16.5 |
| pm | 205 | 0 | 85.49 | -0.00 (90 robots) | ±0.06 | -0.10 .. +0.10 | 19.1 |
| pmx | 209 | 0 | 85.06 | -0.04 (91 robots) | ±0.07 | -0.15 .. +0.07 | 16.0 |
| qw | 204 | 0 | 84.81 | -0.06 (90 robots) | ±0.06 | -0.14 .. +0.03 | 16.9 |
| hof | 206 | 0 | 83.92 | -0.13 (90 robots) | ±0.07 | -0.24 .. -0.02 | 15.9 |
| zl | 204 | 0 | 85.94 | +0.03 (91 robots) | ±0.05 | -0.05 .. +0.11 | 16.8 |
| fq | 206 | 0 | 85.43 | -0.01 (91 robots) | ±0.05 | -0.08 .. +0.06 | 17.3 |
| vj | 205 | 0 | 84.54 | -0.08 (90 robots) | ±0.08 | -0.20 .. +0.05 | 17.0 |
| gl | 205 | 0 | 85.78 | +0.02 (91 robots) | ±0.07 | -0.09 .. +0.12 | 16.5 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.75 pts over 91 robots; 1% band ±0.81 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2465 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.3 a battle over the last 24 (first 24: 22.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7039 battles unrun (about 3.0 h); every battle already fought is kept and a rerun resumes from it.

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
23:56:40 progress screen: 2189/9504 (23%) battles, 2364/h, ETA 3.1 h, 0 failed, skips 16.8/battle (last 100), aa -0.06, sp2 -0.11, rp +0.07, pm -0.00, pmx -0.04, qw -0.06, hof -0.13, zl +0.05, fq +0.02, vj -0.06, gl +0.03
```
