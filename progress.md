# Queue pc-transplant: progress

Updated 2026-12-06 23:19:06 PC time (23:19 UTC), runner pid 110688.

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

**159 of 480 battles** (33%), 0 failed. Running 6 min, 1545 battles/h, about 12 min left (ends ~23:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 100 12.7, last 100 13.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 27 | 0 | 73.98 | - | - | - | 13.4 |
| aa | 26 | 0 | 74.93 | +0.62 (20 robots) | ±4.06 | -5.59 .. +6.83 | 13.2 |
| hp | 29 | 0 | 73.94 | +0.27 (20 robots) | ±1.93 | -2.68 .. +3.22 | 15.0 |
| bm | 24 | 0 | 53.02 | -21.00 (17 robots) | ±5.56 | -29.52 .. -12.49 | 21.5 |
| mb | 25 | 0 | 63.17 | -9.84 (18 robots) | ±3.93 | -15.86 .. -3.83 | 13.7 |
| bb | 28 | 0 | 78.77 | +4.18 (20 robots) | ±4.24 | -2.31 .. +10.67 | 0.6 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +0.62 pts over 20 robots; 1% band ±2.34 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 159 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 321 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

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
