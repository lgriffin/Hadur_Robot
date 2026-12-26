# Queue pc-late-exit-bh: progress

Updated 2026-12-26 15:08:56 PC time (15:08 UTC), runner pid 24792.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `half` running
- `quarter` pending
- `live` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1108 battles/h, about 0 min left (ends ~15:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.7, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.65 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.96 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 981 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 968 h before this step started: check it is not stale

### half

**0 of 144 battles** (0%), 0 failed. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 0 | 0 | - | - | - | - | - |
| aa | 0 | 0 | - | - | - | - | - |
| le | 0 | 0 | - | - | - | - | - |

APS = mean difference over the robots read x 2 panel robots / 1 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 144 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:01:40 skip quarter (after half, which has not finished exit=0)
11:01:40 skip live (after quarter, which has not finished exit=0)
11:01:40 skip read (after live, which has not finished exit=0)
11:01:40 skip pr (after read, which has not finished exit=0)
11:01:40 ALLDONE
14:53:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:53:48 start prep
14:53:51 progress pushed to origin claude/pc-late-exit-bh-progress (every 15 min)
14:55:23 prep exit=0 in 94 s
14:55:23 start livematch
14:55:23 watching livematch: 3 stop rule(s)
14:55:50 progress livematch: 17/248 (7%) battles, 2339/h, ETA 6 min, 0 failed, skips 7.2/battle (last 100), bb +0.16
15:08:49 livematch exit=0 in 805 s
15:08:49 start half
15:08:49 watching half: 3 stop rule(s)
```
