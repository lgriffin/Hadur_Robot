# Queue pc-lines97b: progress

Updated 2026-12-20 09:59:46 PC time (09:59 UTC), runner pid 177008.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1103 battles/h, about 0 min left (ends ~09:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 7.1, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.11 | - | - | - | 12.1 |
| bb | 123 | 0 | 84.21 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 832 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 819 h before this step started: check it is not stale

### Queue log (last lines)

```
09:44:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
09:44:38 start prep
09:44:40 progress pushed to origin claude/pc-lines97b-progress (every 15 min)
09:46:23 prep exit=0 in 104 s
09:46:23 start livematch
09:46:23 watching livematch: 3 stop rule(s)
09:46:39 progress livematch: 4/248 (2%) battles, 894/h, ETA 16 min, 0 failed, skips 0.0/battle (last 100)
```
