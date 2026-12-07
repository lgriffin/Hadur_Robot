# Queue pc-plan-screen: progress

Updated 2026-12-07 19:10:39 PC time (19:10 UTC), runner pid 131864.

- `prep` done, exit 0 in 3 min
- `livematch` interrupted, exit 130 in 6 min
- `pilot` pending
- `learner` pending
- `field` pending
- `read` pending
- `pr` pending

### livematch

**117 of 124 battles** (94%), 0 failed. Running 6 min, 1203 battles/h, about 0 min left (ends ~19:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 5.5, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 58 | 0 | 70.38 | - | - | - | 10.9 |
| bb | 59 | 0 | 84.68 | +0.37 (30 robots) | ±0.06 | +0.27 .. +0.46 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 117 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 529 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 516 h before this step started: check it is not stale

### Queue log (last lines)

```
00:59:46 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1255
00:59:46 skip learner (after pilot, which has not finished exit=0)
00:59:46 skip field (after learner, which has not finished exit=0)
00:59:46 skip read (after field, which has not finished exit=0)
00:59:46 skip pr (after read, which has not finished exit=0)
00:59:46 ALLDONE
19:01:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:01:45 start prep
19:01:47 progress pushed to origin claude/pc-plan-screen-progress (every 15 min)
19:04:49 prep exit=0 in 183 s
19:04:49 start livematch
19:04:49 watching livematch: 3 stop rule(s)
19:05:46 progress livematch: 29/124 (23%) battles, 1819/h, ETA 3 min, 0 failed, skips 6.2/battle (last 100), bb +0.25
19:10:39 livematch exit=130 in 350 s (stopped)
19:10:39 stopped; rerun to resume from the interrupted steps
```
