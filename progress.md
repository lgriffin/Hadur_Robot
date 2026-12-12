# Queue pc-peak-k: progress

Updated 2026-12-12 22:22:11 PC time (22:22 UTC), runner pid 142140.

- `prep` done, exit 0 in 4 min
- `livematch` failed, exit 3 in 8 min
- `scan` skipped
- `read` skipped
- `pr` skipped

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 919 battles/h, about 0 min left (ends ~22:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.3, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 72.35 | - | - | - | 11.4 |
| bb | 62 | 0 | 82.76 | +0.27 (31 robots) | ±0.07 | +0.16 .. +0.37 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 653 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 640 h before this step started: check it is not stale

### Queue log (last lines)

```
22:10:23 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:10:23 start prep
22:10:25 progress pushed to origin claude/pc-peak-k-progress (every 15 min)
22:14:03 prep exit=0 in 220 s
22:14:03 start livematch
22:14:03 watching livematch: 3 stop rule(s)
22:14:25 progress livematch: 11/124 (9%) battles, 1869/h, ETA 4 min, 0 failed, skips 10.5/battle (last 100), bb +0.21
22:22:10 livematch exit=3 in 486 s
22:22:11 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1540
22:22:11 skip scan (after livematch, which has not finished exit=0)
22:22:11 skip read (after scan, which has not finished exit=0)
22:22:11 skip pr (after read, which has not finished exit=0)
22:22:11 ALLDONE
```
