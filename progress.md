# Queue pc-nv23b: progress

Updated 2026-12-29 08:20:45 PC time (08:20 UTC), runner pid 46424.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**237 of 248 battles** (96%), 0 failed. Running 12 min, 1153 battles/h, about 1 min left (ends ~08:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.4, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 118 | 0 | 70.82 | - | - | - | 12.1 |
| bb | 119 | 0 | 84.03 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 237 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 11 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1046 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1033 h before this step started: check it is not stale

### Queue log (last lines)

```
08:05:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
08:05:38 start prep
08:05:41 progress pushed to origin claude/pc-nv23b-progress (every 15 min)
08:08:25 prep exit=0 in 166 s
08:08:25 start livematch
08:08:25 watching livematch: 3 stop rule(s)
08:08:39 progress livematch: 2/248 (1%) battles, 511/h, ETA 29 min, 0 failed, skips 8.0/battle (last 100), bb +0.15
```
