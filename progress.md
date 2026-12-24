# Queue pc-yield-dh: progress

Updated 2026-12-24 23:53:20 PC time (23:53 UTC), runner pid 201784.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1110 battles/h, about 0 min left (ends ~23:53 PC time). Last battle 1 min ago.
Skipped turns a battle: 8.0 overall, first 100 7.4, last 100 8.0; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.07 | - | - | - | 13.6 |
| bb | 123 | 0 | 83.69 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.43 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 942 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 929 h before this step started: check it is not stale

### Queue log (last lines)

```
23:38:12 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
23:38:12 start prep
23:38:15 progress pushed to origin claude/pc-yield-dh-progress (every 15 min)
23:40:05 prep exit=0 in 113 s
23:40:05 start livematch
23:40:05 watching livematch: 3 stop rule(s)
23:40:13 progress livematch: 0/248 (0%) battles, 0 failed
```
