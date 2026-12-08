# Queue pc-crossv: progress

Updated 2026-12-08 14:58:41 PC time (14:58 UTC), runner pid 112432.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 10 min
- `pilot` done, exit 0 in 4 min
- `screen` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 10 min, 746 battles/h, about 0 min left (ends ~13:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.0 overall, first 100 1.9, last 100 2.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.38 | - | - | - | 4.0 |
| bb | 62 | 0 | 84.65 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.46 | 0.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 548 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 535 h before this step started: check it is not stale

### pilot

**64 of 64 battles** (100%), 0 failed. Running 4 min, 974 battles/h, about 0 min left (ends ~13:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 64 6.5, last 64 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 78.52 | - | - | - | 7.2 |
| aa | 16 | 0 | 75.61 | -2.91 (8 robots) | ±3.72 | -8.61 .. +2.79 | 3.8 |
| cx | 16 | 0 | 83.03 | +5.97 (8 robots) | ±13.10 | -14.08 .. +26.01 | 6.2 |
| cv | 16 | 0 | 80.95 | +3.89 (8 robots) | ±13.44 | -16.69 .. +24.46 | 8.9 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -2.91 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### screen

**2742 of 3180 battles** (86%), 0 failed. Running 59 min, 2634 battles/h, about 10 min left (ends ~15:08 PC time). Last battle -0 min ago.
Skipped turns a battle: 8.8 overall, first 100 3.8, last 100 9.0; engine disables 7.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 546 | 0 | 84.58 | - | - | - | 11.0 |
| aa | 548 | 0 | 84.70 | +0.11 (53 robots) | ±0.35 | -0.42 .. +0.65 | 10.7 |
| cx | 548 | 0 | 78.33 | -6.31 (53 robots) | ±3.66 | -11.91 .. -0.72 | 11.3 |
| cv | 549 | 0 | 77.61 | -7.03 (53 robots) | ±3.86 | -12.94 .. -1.13 | 11.1 |
| ru | 551 | 0 | 89.72 | +5.08 (53 robots) | ±1.80 | +2.32 .. +7.83 | 0.0 |

APS = mean difference over the robots read x 53 panel robots / 53 pairings.
A/A: aa - c +0.11 pts over 53 robots; 1% band ±0.50 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2742 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 11.2 a battle over the last 100 (first 100: 6.2) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 438 battles unrun (about 10 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm ru's jar opponents/rival.jar was built 72 h before this step started: check it is not stale

### Queue log (last lines)

```
13:42:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:42:42 start prep
13:42:45 progress pushed to origin claude/pc-crossv-progress (every 15 min)
13:45:34 prep exit=0 in 172 s
13:45:34 start livematch
13:45:34 watching livematch: 3 stop rule(s)
13:45:43 progress livematch: 0/124 (0%) battles, 0 failed
13:55:32 livematch exit=0 in 598 s
13:55:32 start pilot
13:55:32 watching pilot: 3 stop rule(s)
13:59:29 pilot exit=0 in 236 s
13:59:29 start screen
13:59:29 watching screen: 4 stop rule(s)
14:16:05 progress screen: 865/3180 (27%) battles, 3129/h, ETA 44 min, 0 failed, skips 9.5/battle (last 100), aa -0.12, cx -5.50, cv -7.01, ru +5.39
14:46:30 progress screen: 2201/3180 (69%) battles, 2636/h, ETA 22 min, 0 failed, skips 9.5/battle (last 100), aa +0.11, cx -6.31, cv -7.09, ru +5.11
```
