# Queue pc-squirrel-idle: progress

Updated 2026-12-21 14:11:39 PC time (14:11 UTC), runner pid 165732.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1099 battles/h, about 0 min left (ends ~14:11 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.3, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.19 | - | - | - | 12.1 |
| bb | 123 | 0 | 83.70 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.47 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 860 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 847 h before this step started: check it is not stale

### Queue log (last lines)

```
13:56:31 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:56:31 start prep
13:56:34 progress pushed to origin claude/pc-squirrel-idle-progress (every 15 min)
13:58:17 prep exit=0 in 105 s
13:58:17 start livematch
13:58:17 watching livematch: 3 stop rule(s)
13:58:32 progress livematch: 3/248 (1%) battles, 716/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
```
