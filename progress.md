# Queue pc-lines-q: progress

Updated 2026-12-22 20:38:19 PC time (20:38 UTC), runner pid 89328.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1116 battles/h, about 0 min left (ends ~20:38 PC time). Last battle 1 min ago.
Skipped turns a battle: 8.0 overall, first 100 7.1, last 100 8.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 71.03 | - | - | - | 13.2 |
| bb | 123 | 0 | 84.19 | +0.34 (31 robots) | ±0.05 | +0.25 .. +0.42 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 891 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 878 h before this step started: check it is not stale

### Queue log (last lines)

```
20:23:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:23:11 start prep
20:23:14 progress pushed to origin claude/pc-lines-q-progress (every 15 min)
20:25:09 prep exit=0 in 117 s
20:25:09 start livematch
20:25:09 watching livematch: 3 stop rule(s)
20:25:12 progress livematch: 0/248 (0%) battles, 0 failed
```
