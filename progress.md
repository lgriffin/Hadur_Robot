# Queue pc-crossv: progress

Updated 2026-12-08 13:57:50 PC time (13:57 UTC), runner pid 112432.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 10 min
- `pilot` running
- `screen` pending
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

**49 of 64 battles** (77%), 0 failed. Running 2 min, 1285 battles/h, about 1 min left (ends ~13:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 49 7.6, last 49 7.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 13 | 0 | 79.43 | - | - | - | 7.9 |
| aa | 13 | 0 | 76.83 | -4.27 (6 robots) | ±4.04 | -10.45 .. +1.91 | 4.3 |
| cx | 11 | 0 | 86.47 | +4.21 (5 robots) | ±9.50 | -10.34 .. +18.76 | 7.4 |
| cv | 12 | 0 | 79.56 | -3.32 (6 robots) | ±11.09 | -20.30 .. +13.66 | 11.0 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -4.27 pts over 6 robots; 1% band ±3.45 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 49 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 15 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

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
```
