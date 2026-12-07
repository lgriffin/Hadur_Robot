# Queue pc-transplant: progress

Updated 2026-12-07 00:23:34 PC time (00:23 UTC), runner pid 110688.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `pilot` halted, exit 75 in 1.2 h, HALTED by stall 30m: last battle 30 min ago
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

**474 of 480 battles** (99%), 0 failed. Running 1.2 h, 403 battles/h, about 1 min left (ends ~00:24 PC time). Last battle 30 min ago.
Skipped turns a battle: 13.1 overall, first 100 12.7, last 100 13.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 79 | 0 | 72.06 | - | - | - | 12.6 |
| aa | 80 | 0 | 72.35 | +0.29 (40 robots) | ±1.89 | -2.61 .. +3.18 | 13.0 |
| hp | 79 | 0 | 71.65 | -0.56 (40 robots) | ±1.18 | -2.36 .. +1.25 | 15.7 |
| bm | 78 | 0 | 48.66 | -23.55 (39 robots) | ±4.36 | -30.23 .. -16.87 | 22.5 |
| mb | 79 | 0 | 62.46 | -9.75 (40 robots) | ±2.30 | -13.27 .. -6.23 | 13.5 |
| bb | 79 | 0 | 79.79 | +7.59 (40 robots) | ±2.57 | +3.65 .. +11.52 | 1.7 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +0.29 pts over 40 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 474 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | TRIPPED | last battle 30 min ago |

Stopping now would leave 6 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 497 h before this step started: check it is not stale

### Queue log (last lines)

```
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
23:36:15 progress pilot: 433/480 (90%) battles, 1114/h, ETA 3 min, 0 failed, skips 15.0/battle (last 100), aa +0.25, hp -0.50, bm -22.74, mb -9.06, bb +7.45
00:06:27 progress pilot: 474/480 (99%) battles, 76/h, ETA 5 min, 0 failed, skips 13.1/battle (last 100), aa +0.29, hp -0.56, bm -23.55, mb -9.75, bb +7.59
00:23:33 STOP pilot by rule stall 30m: last battle 30 min ago; 474 battles fought and kept, 6 battles left unrun (about 1 min)
00:23:34 pilot exit=75 in 4238 s (halted, stall 30m)
```
