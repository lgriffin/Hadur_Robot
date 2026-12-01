# Queue pc-sweep46: progress

Updated 2026-12-01 02:34:49 PC time (02:34 UTC), runner pid 70612.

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

**8208 of 9504 battles** (86%), 0 failed. Running 3.5 h, 2384 battles/h, about 33 min left (ends ~03:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.7 overall, first 100 19.9, last 100 14.7; engine disables 169.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 683 | 0 | 85.18 | - | - | - | 16.1 |
| aa | 684 | 0 | 85.07 | -0.01 (99 robots) | ±0.03 | -0.05 .. +0.03 | 16.6 |
| sp2 | 684 | 0 | 83.78 | -0.11 (99 robots) | ±0.08 | -0.23 .. +0.01 | 16.5 |
| rp | 683 | 0 | 85.44 | +0.03 (99 robots) | ±0.03 | -0.02 .. +0.08 | 16.7 |
| pm | 685 | 0 | 85.31 | +0.02 (99 robots) | ±0.03 | -0.03 .. +0.06 | 17.7 |
| pmx | 683 | 0 | 85.06 | -0.00 (99 robots) | ±0.04 | -0.06 .. +0.05 | 16.7 |
| qw | 685 | 0 | 84.62 | -0.04 (99 robots) | ±0.03 | -0.09 .. +0.01 | 17.1 |
| hof | 684 | 0 | 83.37 | -0.14 (99 robots) | ±0.05 | -0.22 .. -0.07 | 16.5 |
| zl | 685 | 0 | 85.26 | +0.01 (99 robots) | ±0.03 | -0.04 .. +0.06 | 17.2 |
| fq | 684 | 0 | 85.12 | +0.00 (99 robots) | ±0.02 | -0.04 .. +0.04 | 16.5 |
| vj | 683 | 0 | 84.16 | -0.08 (99 robots) | ±0.08 | -0.19 .. +0.04 | 16.9 |
| gl | 685 | 0 | 85.12 | +0.00 (99 robots) | ±0.03 | -0.05 .. +0.05 | 16.5 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.11 pts over 99 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 8208 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.7 a battle over the last 24 (first 24: 22.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1296 battles unrun (about 33 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
00:57:21 progress screen: 4495/9504 (47%) battles, 2280/h, ETA 2.2 h, 0 failed, skips 14.4/battle (last 100), aa -0.01, sp2 -0.08, rp +0.06, pm +0.03, pmx -0.00, qw -0.05, hof -0.14, zl +0.02, fq +0.00, vj -0.09, gl +0.02
01:27:28 progress screen: 5661/9504 (60%) battles, 2322/h, ETA 1.7 h, 0 failed, skips 18.9/battle (last 100), aa -0.01, sp2 -0.09, rp +0.03, pm +0.03, pmx -0.01, qw -0.05, hof -0.15, zl +0.01, fq -0.00, vj -0.09, gl +0.01
01:57:35 progress screen: 6772/9504 (71%) battles, 2208/h, ETA 1.2 h, 0 failed, skips 15.9/battle (last 100), aa -0.01, sp2 -0.10, rp +0.03, pm +0.02, pmx -0.01, qw -0.05, hof -0.15, zl +0.01, fq -0.00, vj -0.08, gl -0.00
02:27:46 progress screen: 7943/9504 (84%) battles, 2334/h, ETA 40 min, 0 failed, skips 19.2/battle (last 100), aa -0.01, sp2 -0.11, rp +0.02, pm +0.02, pmx -0.01, qw -0.04, hof -0.14, zl +0.01, fq +0.00, vj -0.09, gl -0.00
```
