# Queue pc-ram-pre: progress

Updated 2026-12-13 09:08:47 PC time (09:08 UTC), runner pid 117992.

- `prep` done, exit 0 in 4 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**237 of 248 battles** (96%), 0 failed. Running 11 min, 1291 battles/h, about 1 min left (ends ~09:09 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.5, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 119 | 0 | 70.14 | - | - | - | 11.3 |
| bb | 118 | 0 | 84.03 | +0.35 (31 robots) | ±0.06 | +0.27 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 237 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 11 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 663 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 650 h before this step started: check it is not stale

### Queue log (last lines)

```
08:53:40 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:53:40 start prep
08:53:42 progress pushed to origin claude/pc-ram-pre-progress (every 15 min)
08:57:46 prep exit=0 in 246 s
08:57:46 start livematch
08:57:46 watching livematch: 3 stop rule(s)
08:58:42 progress livematch: 33/248 (13%) battles, 2143/h, ETA 6 min, 0 failed, skips 6.5/battle (last 100), bb +0.31
```
