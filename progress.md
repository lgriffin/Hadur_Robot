# Queue pc-transplant: progress

Updated 2026-12-07 08:10:01 PC time (08:10 UTC), runner pid 47456.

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

**360 of 480 battles** (75%), 0 failed. Running 21 min, 1015 battles/h, about 7 min left (ends ~08:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.2 overall, first 100 13.9, last 100 15.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 61 | 0 | 72.96 | - | - | - | 13.7 |
| aa | 62 | 0 | 73.04 | +0.08 (39 robots) | ±1.35 | -1.98 .. +2.14 | 14.1 |
| hp | 61 | 0 | 71.41 | -1.60 (38 robots) | ±1.85 | -4.44 .. +1.24 | 15.6 |
| bm | 60 | 0 | 66.24 | -7.15 (37 robots) | ±4.54 | -14.10 .. -0.20 | 24.4 |
| mb | 59 | 0 | 62.69 | -11.20 (37 robots) | ±2.75 | -15.41 .. -7.00 | 13.2 |
| bb | 57 | 0 | 80.01 | +6.34 (38 robots) | ±2.48 | +2.54 .. +10.14 | 3.4 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +0.08 pts over 39 robots; 1% band ±1.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 360 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 120 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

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
