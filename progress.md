# Queue pc-orbitlead: progress

Updated 2026-12-04 06:15:55 PC time (06:15 UTC), runner pid 6812.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 924 battles/h, about 0 min left (ends ~05:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 5.6, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.97 | - | - | - | 11.0 |
| bb | 62 | 0 | 84.65 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.48 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 444 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 431 h before this step started: check it is not stale

### screen

**453 of 1536 battles** (29%), 0 failed. Running 50 min, 474 battles/h, about 2.3 h left (ends ~08:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.2 overall, first 100 11.1, last 100 9.7; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 112 | 0 | 60.72 | - | - | - | 10.2 |
| aa | 112 | 0 | 61.31 | +0.00 (8 robots) | ±0.01 | -0.01 .. +0.02 | 10.2 |
| kol8 | 114 | 0 | 61.32 | +0.00 (8 robots) | ±0.01 | -0.01 .. +0.02 | 9.9 |
| kol20 | 115 | 0 | 61.00 | -0.00 (8 robots) | ±0.01 | -0.02 .. +0.01 | 10.7 |

APS = mean difference over the robots read x 8 panel robots / 1217 pairings.
A/A: aa - c +0.59 pts over 8 robots; 1% band ±1.10 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 453 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.3 a battle over the last 24 (first 24: 15.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1083 battles unrun (about 2.3 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:15:27 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:15:27 start prep
05:15:30 progress pushed to origin claude/pc-orbitlead-progress (every 15 min)
05:17:51 prep exit=0 in 144 s
05:17:51 start livematch
05:17:51 watching livematch: 3 stop rule(s)
05:18:28 progress livematch: 15/124 (12%) battles, 1450/h, ETA 5 min, 0 failed, skips 7.2/battle (last 100), bb +0.20
05:25:54 livematch exit=0 in 483 s
05:25:54 start screen
05:25:54 watching screen: 4 stop rule(s)
05:48:43 progress screen: 237/1536 (15%) battles, 623/h, ETA 2.1 h, 0 failed, skips 10.2/battle (last 100), aa -0.00, kol8 +0.00, kol20 +0.01
```
