# Queue pc-transplant: progress

Updated 2026-12-06 23:34:14 PC time (23:34 UTC), runner pid 110688.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `pilot` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 940 battles/h, about 0 min left (ends ~23:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.2 overall, first 100 4.9, last 100 5.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.09 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.58 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 509 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 496 h before this step started: check it is not stale

### pilot

**405 of 480 battles** (84%), 0 failed. Running 21 min, 1141 battles/h, about 4 min left (ends ~23:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.3 overall, first 100 12.7, last 100 14.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 68 | 0 | 72.20 | - | - | - | 12.7 |
| aa | 68 | 0 | 72.52 | +0.18 (39 robots) | ±1.96 | -2.81 .. +3.17 | 13.2 |
| hp | 70 | 0 | 71.87 | -0.55 (39 robots) | ±1.24 | -2.45 .. +1.34 | 15.9 |
| bm | 65 | 0 | 49.23 | -22.97 (37 robots) | ±4.56 | -29.95 .. -16.00 | 22.4 |
| mb | 70 | 0 | 62.67 | -9.57 (38 robots) | ±2.77 | -13.81 .. -5.33 | 13.7 |
| bb | 64 | 0 | 79.76 | +7.43 (38 robots) | ±2.67 | +3.35 .. +11.51 | 1.5 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +0.18 pts over 39 robots; 1% band ±1.42 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 405 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 75 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 497 h before this step started: check it is not stale

### Queue log (last lines)

```
19:48:13 skip pilot (after livematch, which has not finished exit=0)
19:48:13 skip scan (after pilot, which has not finished exit=0)
19:48:13 skip read (after scan, which has not finished exit=0)
19:48:13 skip pr (after read, which has not finished exit=0)
19:48:13 ALLDONE
23:03:58 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:03:58 start prep
23:04:01 progress pushed to origin claude/pc-transplant-progress (every 15 min)
23:05:01 prep exit=0 in 62 s
23:05:01 start livematch
23:05:01 watching livematch: 3 stop rule(s)
23:05:59 progress livematch: 31/124 (25%) battles, 1911/h, ETA 3 min, 0 failed, skips 5.3/battle (last 100), bb +0.16
23:12:55 livematch exit=0 in 474 s
23:12:55 start pilot
23:12:55 watching pilot: 3 stop rule(s)
```
