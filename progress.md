# Queue pc-pair3: progress

Updated 2026-12-19 08:30:01 PC time (08:30 UTC), runner pid 176580.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1109 battles/h, about 0 min left (ends ~08:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.9, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.36 | - | - | - | 11.8 |
| bb | 123 | 0 | 84.19 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 807 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 794 h before this step started: check it is not stale

### Queue log (last lines)

```
08:14:53 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:14:53 start prep
08:14:56 progress pushed to origin claude/pc-pair3-progress (every 15 min)
08:16:42 prep exit=0 in 109 s
08:16:42 start livematch
08:16:42 watching livematch: 3 stop rule(s)
08:16:54 progress livematch: 0/248 (0%) battles, 0 failed
```
