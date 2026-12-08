# Queue pc-crossv: progress

Updated 2026-12-08 14:13:02 PC time (14:13 UTC), runner pid 112432.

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

**708 of 3180 battles** (22%), 0 failed. Running 14 min, 3137 battles/h, about 47 min left (ends ~15:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 3.8, last 100 10.2; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 142 | 0 | 84.85 | - | - | - | 7.9 |
| aa | 144 | 0 | 84.60 | -0.24 (51 robots) | ±0.92 | -1.66 .. +1.17 | 7.9 |
| cx | 141 | 0 | 79.32 | -5.42 (51 robots) | ±3.70 | -11.09 .. +0.25 | 8.3 |
| cv | 141 | 0 | 77.70 | -7.03 (51 robots) | ±3.93 | -13.05 .. -1.01 | 7.7 |
| ru | 140 | 0 | 90.17 | +5.43 (51 robots) | ±1.93 | +2.48 .. +8.38 | 0.0 |

APS = mean difference over the robots read x 53 panel robots / 53 pairings.
A/A: aa - c -0.24 pts over 51 robots; 1% band ±0.98 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 708 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 8.8 a battle over the last 100 (first 100: 6.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2472 battles unrun (about 47 min); every battle already fought is kept and a rerun resumes from it.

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
```
