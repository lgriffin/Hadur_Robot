# Queue pc-transplant: progress

Updated 2026-12-07 07:54:53 PC time (07:54 UTC), runner pid 47456.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `pilot` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 969 battles/h, about 0 min left (ends ~07:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 5.6, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.72 | - | - | - | 10.9 |
| bb | 62 | 0 | 84.02 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 518 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 505 h before this step started: check it is not stale

### pilot

**130 of 480 battles** (27%), 0 failed. Running 6 min, 1271 battles/h, about 17 min left (ends ~08:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.3 overall, first 100 13.9, last 100 12.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 22 | 0 | 75.46 | - | - | - | 13.5 |
| aa | 22 | 0 | 76.43 | +2.08 (17 robots) | ±2.30 | -1.45 .. +5.60 | 14.2 |
| hp | 20 | 0 | 73.77 | -3.70 (16 robots) | ±3.28 | -8.72 .. +1.32 | 15.8 |
| bm | 21 | 0 | 69.01 | -5.02 (15 robots) | ±4.78 | -12.34 .. +2.29 | 22.8 |
| mb | 23 | 0 | 65.57 | -7.88 (16 robots) | ±3.20 | -12.78 .. -2.97 | 13.2 |
| bb | 22 | 0 | 80.62 | +4.88 (17 robots) | ±3.38 | -0.29 .. +10.05 | 1.3 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +2.08 pts over 17 robots; 1% band ±2.64 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 130 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 350 battles unrun (about 17 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 505 h before this step started: check it is not stale

### Queue log (last lines)

```
00:06:27 progress pilot: 474/480 (99%) battles, 76/h, ETA 5 min, 0 failed, skips 13.1/battle (last 100), aa +0.29, hp -0.56, bm -23.55, mb -9.75, bb +7.59
00:23:33 STOP pilot by rule stall 30m: last battle 30 min ago; 474 battles fought and kept, 6 battles left unrun (about 1 min)
00:23:34 pilot exit=75 in 4238 s (halted, stall 30m)
00:23:36 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1254
00:23:36 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
07:39:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:39:45 start prep
07:39:47 progress pushed to origin claude/pc-transplant-progress (every 15 min)
07:41:04 prep exit=0 in 78 s
07:41:04 start livematch
07:41:04 watching livematch: 3 stop rule(s)
07:41:46 progress livematch: 19/124 (15%) battles, 1617/h, ETA 4 min, 0 failed, skips 5.9/battle (last 100), bb +0.11
07:48:44 livematch exit=0 in 460 s
07:48:44 start pilot
07:48:44 watching pilot: 3 stop rule(s)
```
