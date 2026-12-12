# Queue pc-peak-k: progress

Updated 2026-12-12 23:22:21 PC time (23:22 UTC), runner pid 109208.

- `prep` done, exit 0 in 6 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**217 of 248 battles** (88%), 0 failed. Running 9 min, 1451 battles/h, about 1 min left (ends ~23:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.4 overall, first 100 12.5, last 100 13.4; engine disables 21.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 108 | 0 | 70.08 | - | - | - | 23.9 |
| bb | 109 | 0 | 83.80 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 217 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 31 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 654 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 641 h before this step started: check it is not stale

### Queue log (last lines)

```
22:14:03 watching livematch: 3 stop rule(s)
22:14:25 progress livematch: 11/124 (9%) battles, 1869/h, ETA 4 min, 0 failed, skips 10.5/battle (last 100), bb +0.21
22:22:10 livematch exit=3 in 486 s
22:22:11 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1540
22:22:11 skip scan (after livematch, which has not finished exit=0)
22:22:11 skip read (after scan, which has not finished exit=0)
22:22:11 skip pr (after read, which has not finished exit=0)
22:22:11 ALLDONE
23:07:13 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:07:13 start prep
23:07:18 progress pushed to origin claude/pc-peak-k-progress (every 15 min)
23:13:23 prep exit=0 in 370 s
23:13:23 start livematch
23:13:23 watching livematch: 3 stop rule(s)
23:14:16 progress livematch: 26/248 (10%) battles, 1752/h, ETA 8 min, 0 failed, skips 12.7/battle (last 100), bb +0.31
```
