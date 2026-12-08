# Queue pc-cross3: progress

Updated 2026-12-08 23:33:40 PC time (23:33 UTC), runner pid 146292.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `pilot` done, exit 0 in 2 min
- `screen` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 911 battles/h, about 0 min left (ends ~22:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.3, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.48 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.39 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 557 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 544 h before this step started: check it is not stale

### pilot

**48 of 48 battles** (100%), 0 failed. Running 2 min, 1881 battles/h, about 0 min left (ends ~22:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 48 13.6, last 48 13.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 96.23 | - | - | - | 13.8 |
| aa | 16 | 0 | 95.29 | -0.94 (8 robots) | ±2.54 | -4.83 .. +2.95 | 13.0 |
| cx | 16 | 0 | 95.34 | -0.42 (8 robots) | ±1.61 | -2.89 .. +2.05 | 14.0 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -0.94 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### screen

**3038 of 5238 battles** (58%), 0 failed. Running 1.1 h, 2738 battles/h, about 48 min left (ends ~00:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.9 overall, first 100 25.9, last 100 25.4; engine disables 468.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1012 | 0 | 97.33 | - | - | - | 27.2 |
| aa | 1012 | 0 | 97.20 | -0.13 (290 robots) | ±0.20 | -0.43 .. +0.17 | 26.4 |
| cx | 1014 | 0 | 95.87 | -1.40 (290 robots) | ±0.63 | -2.37 .. -0.43 | 27.1 |

APS = mean difference over the robots read x 291 panel robots / 291 pairings.
A/A: aa - c -0.13 pts over 290 robots; 1% band ±0.37 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3038 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 31.8 a battle over the last 100 (first 100: 28.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2200 battles unrun (about 48 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:17:53 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:17:53 start prep
22:17:55 progress pushed to origin claude/pc-cross3-progress (every 15 min)
22:19:45 prep exit=0 in 111 s
22:19:45 start livematch
22:19:45 watching livematch: 3 stop rule(s)
22:19:54 progress livematch: 0/124 (0%) battles, 0 failed
22:27:55 livematch exit=0 in 490 s
22:27:55 start pilot
22:27:55 watching pilot: 3 stop rule(s)
22:29:27 pilot exit=0 in 91 s
22:29:27 start screen
22:29:27 watching screen: 4 stop rule(s)
22:50:15 progress screen: 1013/5238 (19%) battles, 2924/h, ETA 1.4 h, 0 failed, skips 26.0/battle (last 100), aa -0.13, cx -1.37
23:20:37 progress screen: 2454/5238 (47%) battles, 2842/h, ETA 59 min, 0 failed, skips 23.7/battle (last 100), aa -0.15, cx -1.40
```
