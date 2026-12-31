# Queue pc-dodge-wide: progress

Updated 2026-12-31 12:02:01 PC time (12:02 UTC), runner pid 31796.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `panel` pending
- `read` pending
- `results` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1139 battles/h, about 0 min left (ends ~12:02 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.7, last 100 8.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.40 | - | - | - | 13.2 |
| bb | 123 | 0 | 83.54 | +0.33 (31 robots) | ±0.05 | +0.26 .. +0.41 | 2.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1098 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1085 h before this step started: check it is not stale

### Queue log (last lines)

```
11:46:54 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
11:46:54 start prep
11:46:57 progress pushed to origin claude/pc-dodge-wide-progress (every 15 min)
11:49:04 prep exit=0 in 130 s
11:49:04 start livematch
11:49:04 watching livematch: 3 stop rule(s)
11:49:55 progress livematch: 24/248 (10%) battles, 1684/h, ETA 8 min, 0 failed, skips 6.9/battle (last 100), bb +0.27
```
