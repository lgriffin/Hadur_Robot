# Queue pc-lines-zk: progress

Updated 2026-12-27 02:34:34 PC time (02:34 UTC), runner pid 44908.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1106 battles/h, about 0 min left (ends ~02:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.3, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.01 | - | - | - | 12.7 |
| bb | 123 | 0 | 83.98 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 993 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 980 h before this step started: check it is not stale

### Queue log (last lines)

```
02:19:27 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
02:19:27 start prep
02:19:30 progress pushed to origin claude/pc-lines-zk-progress (every 15 min)
02:21:14 prep exit=0 in 106 s
02:21:14 start livematch
02:21:14 watching livematch: 3 stop rule(s)
02:21:28 progress livematch: 3/248 (1%) battles, 767/h, ETA 19 min, 0 failed, skips 0.0/battle (last 100)
```
