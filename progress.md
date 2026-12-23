# Queue pc-lines-w: progress

Updated 2026-12-23 15:11:58 PC time (15:11 UTC), runner pid 193504.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1103 battles/h, about 0 min left (ends ~15:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.0, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 69.79 | - | - | - | 11.9 |
| bb | 123 | 0 | 84.19 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.45 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 909 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 896 h before this step started: check it is not stale

### Queue log (last lines)

```
14:56:50 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:56:50 start prep
14:56:53 progress pushed to origin claude/pc-lines-w-progress (every 15 min)
14:58:35 prep exit=0 in 105 s
14:58:35 start livematch
14:58:35 watching livematch: 3 stop rule(s)
14:58:52 progress livematch: 4/248 (2%) battles, 892/h, ETA 16 min, 0 failed, skips 0.2/battle (last 100)
```
