# Queue pc-lines-k: progress

Updated 2026-12-21 13:32:46 PC time (13:32 UTC), runner pid 138648.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1105 battles/h, about 0 min left (ends ~13:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.1, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.27 | - | - | - | 11.7 |
| bb | 123 | 0 | 84.05 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 860 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 847 h before this step started: check it is not stale

### Queue log (last lines)

```
13:17:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:17:38 start prep
13:17:40 progress pushed to origin claude/pc-lines-k-progress (every 15 min)
13:19:24 prep exit=0 in 106 s
13:19:24 start livematch
13:19:24 watching livematch: 3 stop rule(s)
13:19:39 progress livematch: 3/248 (1%) battles, 766/h, ETA 19 min, 0 failed, skips 0.3/battle (last 100)
```
