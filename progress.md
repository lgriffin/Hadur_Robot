# Queue pc-transplant-2: progress

Updated 2026-12-17 12:39:06 PC time (12:39 UTC), runner pid 189084.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `pilot` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 14 min, 1095 battles/h, about 0 min left (ends ~12:39 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.48 | - | - | - | 11.6 |
| bb | 124 | 0 | 83.97 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 763 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 750 h before this step started: check it is not stale

### Queue log (last lines)

```
04:15:19 watching pilot: 3 stop rule(s)
04:15:53 progress pilot: 519/400 (130%) battles, 1995/h, ETA -4 min, 0 failed, skips 19.5/battle (last 100), aa +0.03, hp +0.16, bm -6.31, bb +6.69
04:26:20 pilot exit=1 in 660 s
04:26:22 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1971
04:26:22 skip scan (after pilot, which has not finished exit=0)
04:26:22 skip read (after scan, which has not finished exit=0)
04:26:22 skip pr (after read, which has not finished exit=0)
04:26:22 ALLDONE
12:23:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:23:57 start prep
12:24:00 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
12:25:34 prep exit=0 in 96 s
12:25:34 start livematch
12:25:34 watching livematch: 3 stop rule(s)
12:25:58 progress livematch: 9/248 (4%) battles, 1337/h, ETA 11 min, 0 failed, skips 8.3/battle (last 100)
```
