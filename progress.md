# Queue pc-lines-i: progress

Updated 2026-12-21 09:32:43 PC time (09:32 UTC), runner pid 183804.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1127 battles/h, about 0 min left (ends ~09:32 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.2, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.10 | - | - | - | 12.1 |
| bb | 123 | 0 | 83.98 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.44 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 856 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 843 h before this step started: check it is not stale

### Queue log (last lines)

```
09:17:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
09:17:35 start prep
09:17:38 progress pushed to origin claude/pc-lines-i-progress (every 15 min)
09:19:40 prep exit=0 in 124 s
09:19:40 start livematch
09:19:40 watching livematch: 3 stop rule(s)
09:20:37 progress livematch: 34/248 (14%) battles, 2171/h, ETA 6 min, 0 failed, skips 7.9/battle (last 100), bb +0.31
```
