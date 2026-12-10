# Queue pc-beep-score: progress

Updated 2026-12-10 18:38:59 PC time (18:38 UTC), runner pid 110688.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 929 battles/h, about 0 min left (ends ~17:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.9, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.78 | - | - | - | 12.8 |
| bb | 62 | 0 | 83.52 | +0.32 (31 robots) | ±0.08 | +0.21 .. +0.44 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 599 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 586 h before this step started: check it is not stale

### screen

**225 of 264 battles** (85%), 0 failed. Running 1.5 h, 114 battles/h, about 21 min left (ends ~18:59 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.9 overall, first 100 8.6, last 100 7.3; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 21 | 0 | 41.87 | - | - | - | 9.5 |
| aa | 22 | 0 | 43.32 | +1.45 (1 robots) | - | - | 11.5 |
| ad | 19 | 0 | 19.02 | -23.60 (1 robots) | - | - | 7.3 |
| bd | 19 | 0 | 21.32 | -21.29 (1 robots) | - | - | 7.7 |
| cd | 21 | 0 | 40.51 | -2.10 (1 robots) | - | - | 9.5 |
| ab | 21 | 0 | 21.48 | -21.13 (1 robots) | - | - | 7.0 |
| ac | 21 | 0 | 20.11 | -22.50 (1 robots) | - | - | 5.8 |
| bc | 21 | 0 | 21.78 | -20.83 (1 robots) | - | - | 6.9 |
| abcd | 20 | 0 | 21.70 | -20.92 (1 robots) | - | - | 8.6 |
| g60 | 19 | 0 | 22.79 | -19.82 (1 robots) | - | - | 6.7 |
| g160 | 21 | 0 | 21.04 | -21.57 (1 robots) | - | - | 6.5 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +1.45 pts over 1 robots; 1% band ±2.52 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 225 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 6.3 a battle over the last 24 (first 24: 11.7) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 39 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:53:08 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:53:08 start prep
16:53:11 progress pushed to origin claude/pc-beep-score-progress (every 15 min)
17:00:41 prep exit=0 in 453 s
17:00:41 start livematch
17:00:41 watching livematch: 3 stop rule(s)
17:01:11 progress livematch: 7/124 (6%) battles, 833/h, ETA 8 min, 0 failed, skips 14.3/battle (last 100)
17:08:41 livematch exit=0 in 480 s
17:08:41 start screen
17:08:41 watching screen: 4 stop rule(s)
17:31:26 progress screen: 61/264 (23%) battles, 161/h, ETA 1.3 h, 0 failed, skips 10.0/battle (last 100), aa -5.28, ad -20.14, bd -19.40, cd -0.01, ab -18.80, ac -20.03, bc -19.09, abcd -22.12, g60 -15.63, g160 -19.60
18:01:41 progress screen: 146/264 (55%) battles, 170/h, ETA 42 min, 0 failed, skips 7.5/battle (last 100), aa -0.48, ad -23.26, bd -20.52, cd -2.45, ab -20.51, ac -21.37, bc -19.29, abcd -21.46, g60 -20.06, g160 -20.65
18:31:55 progress screen: 214/264 (81%) battles, 136/h, ETA 22 min, 0 failed, skips 7.4/battle (last 100), aa +0.85, ad -23.42, bd -21.16, cd -2.20, ab -21.07, ac -22.13, bc -20.60, abcd -20.79, g60 -19.69, g160 -21.39
```
