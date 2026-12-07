# Queue pc-transplant: progress

Updated 2026-12-07 08:55:19 PC time (08:55 UTC), runner pid 47456.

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

**478 of 480 battles** (100%), 1 failed. Running 1.1 h, 4 battles/h, about 30 min left (ends ~09:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 100 13.9, last 100 13.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 80 | 0 | 71.98 | - | - | - | 13.4 |
| aa | 80 | 0 | 72.45 | +0.47 (40 robots) | ±1.11 | -1.23 .. +2.18 | 13.7 |
| hp | 80 | 0 | 71.75 | -0.47 (40 robots) | ±1.31 | -2.47 .. +1.54 | 15.1 |
| bm | 80 | 1 | 66.31 | -5.91 (40 robots) | ±3.94 | -11.94 .. +0.13 | 23.7 |
| mb | 79 | 0 | 62.35 | -9.87 (40 robots) | ±2.30 | -13.38 .. -6.35 | 12.8 |
| bb | 79 | 0 | 79.66 | +7.44 (40 robots) | ±2.43 | +3.73 .. +11.16 | 4.8 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +0.47 pts over 40 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 1 failed of 478 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 30 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 505 h before this step started: check it is not stale

### Queue log (last lines)

```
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
08:12:02 progress pilot: 394/480 (82%) battles, 1015/h, ETA 5 min, 0 failed, skips 14.5/battle (last 100), aa +0.29, hp -0.75, bm -6.51, mb -10.54, bb +7.21
08:42:14 progress pilot: 477/480 (99%) battles, 166/h, ETA 1 min, 0 failed, skips 13.4/battle (last 100), aa +0.47, hp -0.47, bm -5.91, mb -9.87, bb +7.44
```
