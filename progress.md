# Queue pc-inc-cap: progress

Updated 2026-12-18 21:12:43 PC time (21:12 UTC), runner pid 160684.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1165 battles/h, about 0 min left (ends ~21:12 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.1, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.13 | - | - | - | 12.2 |
| bb | 123 | 0 | 84.22 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 795 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 782 h before this step started: check it is not stale

### Queue log (last lines)

```
20:57:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:57:35 start prep
20:57:38 progress pushed to origin claude/pc-inc-cap-progress (every 15 min)
21:00:06 prep exit=0 in 151 s
21:00:06 start livematch
21:00:06 watching livematch: 3 stop rule(s)
21:00:37 progress livematch: 17/248 (7%) battles, 2023/h, ETA 7 min, 0 failed, skips 8.5/battle (last 100), bb +0.20
```
