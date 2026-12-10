# Queue pc-beep-score: progress

Updated 2026-12-10 17:23:22 PC time (17:23 UTC), runner pid 110688.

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

**35 of 264 battles** (13%), 0 failed. Running 15 min, 143 battles/h, about 1.6 h left (ends ~18:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.4 overall, first 35 10.4, last 35 10.4; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2 | 0 | 41.48 | - | - | - | 9.5 |
| aa | 2 | 0 | 34.48 | -7.00 (1 robots) | - | - | 9.0 |
| ad | 0 | 0 | - | - | - | - | - |
| bd | 1 | 0 | 29.58 | -8.39 (1 robots) | - | - | 6.0 |
| cd | 5 | 0 | 40.78 | +2.81 (1 robots) | - | - | 11.2 |
| ab | 5 | 0 | 21.75 | -16.22 (1 robots) | - | - | 10.4 |
| ac | 4 | 0 | 20.68 | -17.30 (1 robots) | - | - | 7.2 |
| bc | 6 | 0 | 23.38 | -14.59 (1 robots) | - | - | 7.7 |
| abcd | 2 | 0 | 18.12 | -19.86 (1 robots) | - | - | 29.5 |
| g60 | 3 | 0 | 23.67 | -14.31 (1 robots) | - | - | 13.3 |
| g160 | 5 | 0 | 21.34 | -16.63 (1 robots) | - | - | 7.8 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -7.00 pts over 1 robots; 1% band ±8.26 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 35 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.9 a battle over the last 24 (first 24: 11.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 229 battles unrun (about 1.6 h); every battle already fought is kept and a rerun resumes from it.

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
```
