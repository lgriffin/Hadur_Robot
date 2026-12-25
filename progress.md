# Queue pc-lines-zg: progress

Updated 2026-12-25 19:02:13 PC time (19:02 UTC), runner pid 209924.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1116 battles/h, about 0 min left (ends ~19:02 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.5 overall, first 100 6.8, last 100 7.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.98 | - | - | - | 12.4 |
| bb | 123 | 0 | 84.37 | +0.37 (31 robots) | ±0.05 | +0.28 .. +0.45 | 2.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 961 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 948 h before this step started: check it is not stale

### Queue log (last lines)

```
18:47:03 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:47:03 start prep
18:47:06 progress pushed to origin claude/pc-lines-zg-progress (every 15 min)
18:49:03 prep exit=0 in 119 s
18:49:03 start livematch
18:49:03 watching livematch: 3 stop rule(s)
18:49:04 progress livematch: 0/248 (0%) battles, 0 failed
```
