# Queue pc-lines-zq: progress

Updated 2026-12-27 21:29:28 PC time (21:29 UTC), runner pid 23776.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1109 battles/h, about 0 min left (ends ~21:29 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.7, last 100 7.2; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.25 | - | - | - | 13.0 |
| bb | 123 | 0 | 84.07 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1012 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 999 h before this step started: check it is not stale

### Queue log (last lines)

```
21:14:20 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:14:20 start prep
21:14:23 progress pushed to origin claude/pc-lines-zq-progress (every 15 min)
21:16:13 prep exit=0 in 112 s
21:16:13 start livematch
21:16:13 watching livematch: 3 stop rule(s)
21:16:22 progress livematch: 0/248 (0%) battles, 0 failed
```
