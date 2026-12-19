# Queue pc-dg-pair: progress

Updated 2026-12-19 11:55:37 PC time (11:55 UTC), runner pid 179472.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1157 battles/h, about 0 min left (ends ~11:55 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.8, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.17 | - | - | - | 11.8 |
| bb | 123 | 0 | 83.60 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 810 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 797 h before this step started: check it is not stale

### Queue log (last lines)

```
11:40:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
11:40:29 start prep
11:40:32 progress pushed to origin claude/pc-dg-pair-progress (every 15 min)
11:42:55 prep exit=0 in 145 s
11:42:55 start livematch
11:42:55 watching livematch: 3 stop rule(s)
11:43:30 progress livematch: 20/248 (8%) battles, 2045/h, ETA 7 min, 0 failed, skips 8.7/battle (last 100), bb +0.34
```
