# Queue pc-nv20: progress

Updated 2026-12-27 13:18:38 PC time (13:18 UTC), runner pid 24284.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**239 of 248 battles** (96%), 0 failed. Running 13 min, 1103 battles/h, about 0 min left (ends ~13:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.3, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 119 | 0 | 71.31 | - | - | - | 11.8 |
| bb | 120 | 0 | 83.20 | +0.30 (31 robots) | ±0.06 | +0.22 .. +0.39 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 239 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 9 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1003 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 990 h before this step started: check it is not stale

### Queue log (last lines)

```
13:03:31 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
13:03:31 start prep
13:03:34 progress pushed to origin claude/pc-nv20-progress (every 15 min)
13:05:38 prep exit=0 in 127 s
13:05:38 start livematch
13:05:38 watching livematch: 3 stop rule(s)
13:06:32 progress livematch: 25/248 (10%) battles, 1656/h, ETA 8 min, 0 failed, skips 7.0/battle (last 100), bb +0.36
```
