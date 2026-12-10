# Queue pc-rail-b: progress

Updated 2026-12-10 23:43:40 PC time (23:43 UTC), runner pid 68212.

- `prep` done, exit 0 in 9 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 904 battles/h, about 0 min left (ends ~23:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.48 | - | - | - | 10.6 |
| bb | 62 | 0 | 83.80 | +0.31 (31 robots) | ±0.05 | +0.23 .. +0.39 | 0.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 606 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 593 h before this step started: check it is not stale

### screen

**586 of 2800 battles** (21%), 0 failed. Running 13 min, 2752 battles/h, about 48 min left (ends ~00:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 100 11.7, last 100 10.0; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 44 | 0 | 81.60 | - | - | - | 14.7 |
| aa | 42 | 0 | 81.57 | +0.00 (20 robots) | ±0.04 | -0.06 .. +0.07 | 14.1 |
| b01 | 42 | 0 | 60.89 | -0.42 (20 robots) | ±0.11 | -0.59 .. -0.24 | 11.9 |
| b02 | 40 | 0 | 42.73 | -0.77 (20 robots) | ±0.13 | -0.97 .. -0.56 | 9.4 |
| b03 | 40 | 0 | 53.70 | -0.57 (20 robots) | ±0.13 | -0.76 .. -0.37 | 11.6 |
| b04 | 42 | 0 | 61.54 | -0.40 (20 robots) | ±0.11 | -0.57 .. -0.23 | 12.0 |
| b05 | 44 | 0 | 41.20 | -0.77 (20 robots) | ±0.13 | -0.97 .. -0.56 | 9.0 |
| b06 | 41 | 0 | 41.56 | -0.81 (20 robots) | ±0.12 | -0.99 .. -0.63 | 10.2 |
| b07 | 41 | 0 | 52.62 | -0.57 (20 robots) | ±0.12 | -0.76 .. -0.39 | 10.4 |
| b08 | 37 | 0 | 43.54 | -0.77 (20 robots) | ±0.14 | -0.98 .. -0.56 | 9.8 |
| b09 | 42 | 0 | 42.02 | -0.78 (20 robots) | ±0.15 | -1.01 .. -0.56 | 9.2 |
| b10 | 43 | 0 | 41.85 | -0.76 (20 robots) | ±0.14 | -0.97 .. -0.55 | 9.5 |
| b11 | 44 | 0 | 42.35 | -0.75 (20 robots) | ±0.13 | -0.95 .. -0.55 | 8.8 |
| b12 | 44 | 0 | 41.55 | -0.77 (20 robots) | ±0.14 | -0.99 .. -0.55 | 9.5 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c +0.09 pts over 20 robots; 1% band ±1.82 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 586 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.2 a battle over the last 24 (first 24: 13.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2214 battles unrun (about 48 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:13:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:13:22 start prep
23:13:24 progress pushed to origin claude/pc-rail-b-progress (every 15 min)
23:22:39 prep exit=0 in 557 s
23:22:39 start livematch
23:22:39 watching livematch: 3 stop rule(s)
23:23:26 progress livematch: 23/124 (19%) battles, 1786/h, ETA 3 min, 0 failed, skips 5.0/battle (last 100), bb +0.27
23:30:53 livematch exit=0 in 493 s
23:30:53 start screen
23:30:53 watching screen: 4 stop rule(s)
```
