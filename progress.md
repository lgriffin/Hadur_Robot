# Queue pc-sweep45: progress

Updated 2026-11-30 16:29:31 PC time (16:29 UTC), runner pid 15620.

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

**803 of 3456 battles** (23%), 0 failed. Running 15 min, 3285 battles/h, about 48 min left (ends ~17:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.4 overall, first 100 14.1, last 100 13.8; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 65 | 0 | 96.46 | - | - | - | 12.9 |
| aa | 70 | 0 | 96.10 | -0.02 (36 robots) | ±0.03 | -0.07 .. +0.03 | 13.3 |
| sp2 | 67 | 0 | 97.04 | +0.03 (36 robots) | ±0.03 | -0.01 .. +0.07 | 13.3 |
| rp | 63 | 0 | 95.78 | -0.01 (36 robots) | ±0.10 | -0.17 .. +0.15 | 13.3 |
| pm | 68 | 0 | 97.02 | +0.03 (36 robots) | ±0.03 | -0.01 .. +0.08 | 14.0 |
| pmx | 70 | 0 | 96.73 | +0.01 (36 robots) | ±0.03 | -0.03 .. +0.05 | 13.6 |
| qw | 67 | 0 | 96.85 | +0.02 (36 robots) | ±0.03 | -0.03 .. +0.07 | 13.3 |
| hof | 66 | 0 | 96.64 | +0.01 (36 robots) | ±0.03 | -0.04 .. +0.06 | 13.0 |
| zl | 67 | 0 | 96.61 | +0.02 (36 robots) | ±0.04 | -0.04 .. +0.07 | 12.9 |
| fq | 71 | 0 | 97.09 | +0.03 (36 robots) | ±0.03 | -0.02 .. +0.08 | 13.8 |
| vj | 63 | 0 | 95.19 | -0.04 (36 robots) | ±0.09 | -0.18 .. +0.10 | 13.9 |
| gl | 66 | 0 | 96.92 | +0.03 (36 robots) | ±0.03 | -0.02 .. +0.08 | 13.3 |

APS = mean difference over the robots read x 48 panel robots / 1217 pairings.
A/A: aa - c -0.45 pts over 36 robots; 1% band ±1.44 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 803 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.1 a battle over the last 24 (first 24: 15.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2653 battles unrun (about 48 min); every battle already fought is kept and a rerun resumes from it.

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
```
