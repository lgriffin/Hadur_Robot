# Queue pc-sweep46: progress

Updated 2026-12-01 00:34:11 PC time (00:34 UTC), runner pid 70612.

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

**3614 of 9504 battles** (38%), 0 failed. Running 1.5 h, 2264 battles/h, about 2.6 h left (ends ~03:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.4 overall, first 100 19.9, last 100 14.7; engine disables 78.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 304 | 0 | 85.20 | - | - | - | 15.5 |
| aa | 301 | 0 | 84.93 | -0.02 (96 robots) | ±0.06 | -0.11 .. +0.06 | 16.0 |
| sp2 | 303 | 0 | 83.81 | -0.10 (96 robots) | ±0.09 | -0.24 .. +0.03 | 16.8 |
| rp | 300 | 0 | 85.92 | +0.07 (96 robots) | ±0.05 | -0.01 .. +0.15 | 16.7 |
| pm | 303 | 0 | 85.24 | +0.01 (96 robots) | ±0.05 | -0.06 .. +0.09 | 17.9 |
| pmx | 300 | 0 | 85.04 | -0.00 (96 robots) | ±0.04 | -0.07 .. +0.06 | 15.9 |
| qw | 300 | 0 | 84.51 | -0.05 (96 robots) | ±0.05 | -0.12 .. +0.03 | 16.2 |
| hof | 299 | 0 | 83.32 | -0.14 (96 robots) | ±0.06 | -0.23 .. -0.05 | 16.0 |
| zl | 301 | 0 | 85.51 | +0.04 (96 robots) | ±0.04 | -0.03 .. +0.11 | 16.7 |
| fq | 302 | 0 | 85.18 | +0.01 (96 robots) | ±0.04 | -0.06 .. +0.08 | 16.7 |
| vj | 301 | 0 | 84.01 | -0.09 (96 robots) | ±0.07 | -0.20 .. +0.03 | 16.8 |
| gl | 300 | 0 | 85.47 | +0.03 (96 robots) | ±0.05 | -0.04 .. +0.10 | 16.2 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.26 pts over 96 robots; 1% band ±0.67 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3614 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.3 a battle over the last 24 (first 24: 22.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5890 battles unrun (about 2.6 h); every battle already fought is kept and a rerun resumes from it.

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
00:27:07 progress screen: 3346/9504 (35%) battles, 2280/h, ETA 2.7 h, 0 failed, skips 15.3/battle (last 100), aa -0.03, sp2 -0.08, rp +0.07, pm +0.02, pmx -0.01, qw -0.05, hof -0.14, zl +0.04, fq +0.02, vj -0.09, gl +0.04
```
