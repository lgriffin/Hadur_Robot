# Queue pc-idle-aim: progress

Updated 2026-12-28 09:45:03 PC time (09:45 UTC), runner pid 56980.

- `prep` done, exit 0 in 4 min
- `livematch` running
- `scan` pending
- `turnlog` pending
- `read` pending
- `pr` pending

### livematch

**242 of 248 battles** (98%), 0 failed. Running 11 min, 1275 battles/h, about 0 min left (ends ~09:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.3, last 100 8.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 120 | 0 | 69.96 | - | - | - | 12.2 |
| bb | 122 | 0 | 83.56 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 242 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1024 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1011 h before this step started: check it is not stale

### Queue log (last lines)

```
09:29:56 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
09:29:56 start prep
09:29:59 progress pushed to origin claude/pc-idle-aim-progress (every 15 min)
09:33:39 prep exit=0 in 223 s
09:33:39 start livematch
09:33:39 watching livematch: 3 stop rule(s)
09:33:57 progress livematch: 3/248 (1%) battles, 597/h, ETA 25 min, 0 failed, skips 0.7/battle (last 100)
```
