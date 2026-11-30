# Queue pc-sweep46: progress

Updated 2026-11-30 23:18:11 PC time (23:18 UTC), runner pid 70612.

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

**645 of 9504 battles** (7%), 0 failed. Running 14 min, 2717 battles/h, about 3.3 h left (ends ~02:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.6 overall, first 100 19.9, last 100 16.1; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 51 | 0 | 86.73 | - | - | - | 15.3 |
| aa | 52 | 0 | 86.50 | -0.01 (37 robots) | ±0.13 | -0.21 .. +0.19 | 15.4 |
| sp2 | 53 | 0 | 85.81 | -0.09 (37 robots) | ±0.10 | -0.25 .. +0.07 | 16.1 |
| rp | 54 | 0 | 86.27 | +0.04 (36 robots) | ±0.09 | -0.11 .. +0.18 | 15.5 |
| pm | 54 | 0 | 86.48 | -0.05 (37 robots) | ±0.08 | -0.18 .. +0.07 | 19.5 |
| pmx | 56 | 0 | 86.75 | +0.02 (37 robots) | ±0.06 | -0.07 .. +0.12 | 15.6 |
| qw | 55 | 0 | 84.83 | -0.09 (37 robots) | ±0.09 | -0.23 .. +0.04 | 16.1 |
| hof | 51 | 0 | 84.66 | -0.18 (35 robots) | ±0.10 | -0.33 .. -0.02 | 16.9 |
| zl | 55 | 0 | 86.73 | +0.04 (37 robots) | ±0.08 | -0.08 .. +0.16 | 16.5 |
| fq | 56 | 0 | 85.45 | -0.03 (37 robots) | ±0.09 | -0.17 .. +0.11 | 18.8 |
| vj | 54 | 0 | 85.41 | -0.08 (37 robots) | ±0.13 | -0.28 .. +0.12 | 17.8 |
| gl | 54 | 0 | 86.46 | +0.01 (37 robots) | ±0.10 | -0.13 .. +0.16 | 15.4 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.15 pts over 37 robots; 1% band ±1.65 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 645 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.3 a battle over the last 24 (first 24: 22.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8859 battles unrun (about 3.3 h); every battle already fought is kept and a rerun resumes from it.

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
```
