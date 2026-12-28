# Queue pc-nv23: progress

Updated 2026-12-28 18:14:36 PC time (18:14 UTC), runner pid 56516.

- `prep` done, exit 0 in 4 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**231 of 248 battles** (93%), 0 failed. Running 12 min, 1204 battles/h, about 1 min left (ends ~18:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.4, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 113 | 0 | 70.78 | - | - | - | 12.2 |
| bb | 118 | 0 | 83.72 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.42 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 231 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 17 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1032 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1019 h before this step started: check it is not stale

### Queue log (last lines)

```
17:59:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
17:59:29 start prep
17:59:32 progress pushed to origin claude/pc-nv23-progress (every 15 min)
18:03:05 prep exit=0 in 216 s
18:03:05 start livematch
18:03:05 watching livematch: 3 stop rule(s)
18:03:31 progress livematch: 8/248 (3%) battles, 1145/h, ETA 13 min, 0 failed, skips 7.6/battle (last 100), bb +0.15
```
