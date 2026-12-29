# Queue pc-leads48: progress

Updated 2026-12-29 10:07:21 PC time (10:07 UTC), runner pid 45168.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1111 battles/h, about 0 min left (ends ~10:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 7.1, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 69.99 | - | - | - | 12.9 |
| bb | 123 | 0 | 84.20 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1048 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1035 h before this step started: check it is not stale

### Queue log (last lines)

```
09:52:14 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
09:52:14 start prep
09:52:16 progress pushed to origin claude/pc-leads48-progress (every 15 min)
09:54:04 prep exit=0 in 110 s
09:54:04 start livematch
09:54:04 watching livematch: 3 stop rule(s)
09:54:15 progress livematch: 0/248 (0%) battles, 0 failed
```
