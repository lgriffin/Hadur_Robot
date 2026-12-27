# Queue pc-race-start: progress

Updated 2026-12-27 13:51:52 PC time (13:51 UTC), runner pid 35504.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1125 battles/h, about 0 min left (ends ~13:52 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.6 overall, first 100 7.7, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.98 | - | - | - | 13.4 |
| bb | 123 | 0 | 84.11 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1004 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 991 h before this step started: check it is not stale

### Queue log (last lines)

```
13:36:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
13:36:45 start prep
13:36:48 progress pushed to origin claude/pc-race-start-progress (every 15 min)
13:38:47 prep exit=0 in 122 s
13:38:47 start livematch
13:38:47 watching livematch: 3 stop rule(s)
13:39:46 progress livematch: 33/248 (13%) battles, 2036/h, ETA 6 min, 0 failed, skips 7.0/battle (last 100), bb +0.33
```
