# Queue pc-lines-o: progress

Updated 2026-12-22 18:35:33 PC time (18:35 UTC), runner pid 174884.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**243 of 248 battles** (98%), 0 failed. Running 13 min, 1101 battles/h, about 0 min left (ends ~18:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.1 overall, first 100 8.6, last 100 11.5; engine disables 10.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.39 | - | - | - | 16.9 |
| bb | 121 | 0 | 84.12 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 3.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 243 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 889 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 876 h before this step started: check it is not stale

### Queue log (last lines)

```
18:20:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:20:24 start prep
18:20:26 progress pushed to origin claude/pc-lines-o-progress (every 15 min)
18:22:18 prep exit=0 in 114 s
18:22:18 start livematch
18:22:18 watching livematch: 3 stop rule(s)
18:22:24 progress livematch: 0/248 (0%) battles, 0 failed
```
