# Queue pc-sweep45: progress

Updated 2026-11-30 17:15:06 PC time (17:15 UTC), runner pid 15620.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 943 battles/h, about 0 min left (ends ~16:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.3 overall, first 100 5.0, last 100 5.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.75 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.31 | +0.37 (31 robots) | ±0.07 | +0.26 .. +0.48 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 358 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 345 h before this step started: check it is not stale

### screen

**3380 of 3456 battles** (98%), 0 failed. Running 1.0 h, 3514 battles/h, about 1 min left (ends ~17:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.0 overall, first 100 14.1, last 100 15.2; engine disables 15.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 282 | 0 | 96.90 | - | - | - | 13.9 |
| aa | 282 | 0 | 96.69 | -0.01 (48 robots) | ±0.02 | -0.03 .. +0.02 | 13.8 |
| sp2 | 281 | 0 | 96.47 | -0.01 (48 robots) | ±0.02 | -0.04 .. +0.01 | 13.8 |
| rp | 283 | 0 | 96.02 | -0.03 (48 robots) | ±0.07 | -0.14 .. +0.07 | 13.9 |
| pm | 282 | 0 | 96.83 | +0.00 (48 robots) | ±0.01 | -0.02 .. +0.02 | 14.7 |
| pmx | 282 | 0 | 97.00 | +0.01 (48 robots) | ±0.01 | -0.01 .. +0.02 | 14.3 |
| qw | 282 | 0 | 96.40 | -0.02 (48 robots) | ±0.01 | -0.04 .. +0.00 | 14.3 |
| hof | 280 | 0 | 96.53 | -0.01 (48 robots) | ±0.02 | -0.04 .. +0.02 | 13.5 |
| zl | 282 | 0 | 96.78 | -0.00 (48 robots) | ±0.01 | -0.02 .. +0.02 | 13.9 |
| fq | 281 | 0 | 97.01 | +0.01 (48 robots) | ±0.01 | -0.00 .. +0.02 | 13.9 |
| vj | 279 | 0 | 93.97 | -0.11 (48 robots) | ±0.10 | -0.26 .. +0.04 | 13.8 |
| gl | 284 | 0 | 96.78 | -0.00 (48 robots) | ±0.01 | -0.01 .. +0.01 | 13.9 |

APS = mean difference over the robots read x 48 panel robots / 1217 pairings.
A/A: aa - c -0.21 pts over 48 robots; 1% band ±0.70 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3380 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.9 a battle over the last 24 (first 24: 15.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 76 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:59:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:59:11 start prep
15:59:14 progress pushed to origin claude/pc-sweep45-progress (every 15 min)
16:06:57 prep exit=0 in 465 s
16:06:57 start livematch
16:06:57 watching livematch: 3 stop rule(s)
16:07:15 progress livematch: 3/124 (2%) battles, 595/h, ETA 12 min, 0 failed, skips 5.3/battle (last 100)
16:14:50 livematch exit=0 in 473 s
16:14:50 start screen
16:14:50 watching screen: 4 stop rule(s)
16:37:37 progress screen: 1212/3456 (35%) battles, 3193/h, ETA 42 min, 0 failed, skips 13.2/battle (last 100), aa -0.01, sp2 -0.01, rp -0.02, pm -0.01, pmx +0.01, qw +0.00, hof -0.03, zl +0.00, fq +0.01, vj -0.09, gl +0.01
17:08:05 progress screen: 2961/3456 (86%) battles, 3452/h, ETA 9 min, 0 failed, skips 14.4/battle (last 100), aa -0.00, sp2 -0.01, rp -0.03, pm +0.00, pmx +0.01, qw -0.01, hof -0.02, zl -0.00, fq +0.01, vj -0.11, gl -0.00
```
