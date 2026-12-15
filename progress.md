# Queue pc-skipfire: progress

Updated 2026-12-15 02:10:33 PC time (02:10 UTC), runner pid 155852.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1095 battles/h, about 0 min left (ends ~02:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.8, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.85 | - | - | - | 11.9 |
| bb | 123 | 0 | 84.49 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 704 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 691 h before this step started: check it is not stale

### Queue log (last lines)

```
01:55:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
01:55:26 start prep
01:55:29 progress pushed to origin claude/pc-skipfire-progress (every 15 min)
01:57:05 prep exit=0 in 98 s
01:57:05 start livematch
01:57:05 watching livematch: 3 stop rule(s)
01:57:27 progress livematch: 6/248 (2%) battles, 975/h, ETA 15 min, 0 failed, skips 2.8/battle (last 100)
```
