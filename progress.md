# Queue pc-sweep46: progress

Updated 2026-12-01 02:04:37 PC time (02:04 UTC), runner pid 70612.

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

**7007 of 9504 battles** (74%), 0 failed. Running 3.0 h, 2148 battles/h, about 1.2 h left (ends ~03:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.5 overall, first 100 19.9, last 100 17.7; engine disables 135.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 583 | 0 | 85.30 | - | - | - | 16.0 |
| aa | 586 | 0 | 85.07 | -0.02 (99 robots) | ±0.03 | -0.07 .. +0.03 | 16.4 |
| sp2 | 587 | 0 | 84.01 | -0.10 (99 robots) | ±0.08 | -0.21 .. +0.02 | 16.3 |
| rp | 583 | 0 | 85.57 | +0.03 (99 robots) | ±0.04 | -0.02 .. +0.09 | 16.5 |
| pm | 586 | 0 | 85.46 | +0.02 (99 robots) | ±0.03 | -0.03 .. +0.07 | 17.4 |
| pmx | 581 | 0 | 85.08 | -0.01 (99 robots) | ±0.03 | -0.06 .. +0.04 | 16.2 |
| qw | 583 | 0 | 84.60 | -0.05 (99 robots) | ±0.04 | -0.10 .. +0.01 | 16.8 |
| hof | 582 | 0 | 83.46 | -0.14 (99 robots) | ±0.05 | -0.21 .. -0.07 | 16.2 |
| zl | 585 | 0 | 85.33 | +0.01 (99 robots) | ±0.03 | -0.04 .. +0.06 | 16.7 |
| fq | 583 | 0 | 85.18 | -0.00 (99 robots) | ±0.03 | -0.04 .. +0.04 | 16.3 |
| vj | 584 | 0 | 84.16 | -0.08 (99 robots) | ±0.07 | -0.20 .. +0.03 | 16.7 |
| gl | 584 | 0 | 85.17 | -0.00 (99 robots) | ±0.03 | -0.05 .. +0.05 | 16.4 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.23 pts over 99 robots; 1% band ±0.48 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7007 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.2 a battle over the last 24 (first 24: 22.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2497 battles unrun (about 1.2 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
00:57:21 progress screen: 4495/9504 (47%) battles, 2280/h, ETA 2.2 h, 0 failed, skips 14.4/battle (last 100), aa -0.01, sp2 -0.08, rp +0.06, pm +0.03, pmx -0.00, qw -0.05, hof -0.14, zl +0.02, fq +0.00, vj -0.09, gl +0.02
01:27:28 progress screen: 5661/9504 (60%) battles, 2322/h, ETA 1.7 h, 0 failed, skips 18.9/battle (last 100), aa -0.01, sp2 -0.09, rp +0.03, pm +0.03, pmx -0.01, qw -0.05, hof -0.15, zl +0.01, fq -0.00, vj -0.09, gl +0.01
01:57:35 progress screen: 6772/9504 (71%) battles, 2208/h, ETA 1.2 h, 0 failed, skips 15.9/battle (last 100), aa -0.01, sp2 -0.10, rp +0.03, pm +0.02, pmx -0.01, qw -0.05, hof -0.15, zl +0.01, fq -0.00, vj -0.08, gl -0.00
```
