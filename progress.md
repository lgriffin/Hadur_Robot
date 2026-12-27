# Queue pc-matrix-lock: progress

Updated 2026-12-27 21:46:28 PC time (21:46 UTC), runner pid 3916.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**232 of 248 battles** (94%), 0 failed. Running 12 min, 1192 battles/h, about 1 min left (ends ~21:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.4, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 114 | 0 | 70.49 | - | - | - | 12.0 |
| bb | 118 | 0 | 83.87 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 232 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 16 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1012 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 999 h before this step started: check it is not stale

### Queue log (last lines)

```
21:31:21 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:31:21 start prep
21:31:23 progress pushed to origin claude/pc-matrix-lock-progress (every 15 min)
21:34:47 prep exit=0 in 206 s
21:34:47 start livematch
21:34:47 watching livematch: 3 stop rule(s)
21:35:22 progress livematch: 13/248 (5%) battles, 1329/h, ETA 11 min, 0 failed, skips 6.8/battle (last 100), bb +0.28
```
