# Queue pc-touch: progress

Updated 2027-01-02 05:35:59 PC time (05:35 UTC), runner pid 44964.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1131 battles/h, about 0 min left (ends ~05:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 8.4, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 69.99 | - | - | - | 13.5 |
| bb | 123 | 0 | 83.88 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.45 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1140 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1127 h before this step started: check it is not stale

### Queue log (last lines)

```
05:20:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
05:20:52 start prep
05:20:55 progress pushed to origin claude/pc-touch-progress (every 15 min)
05:22:56 prep exit=0 in 123 s
05:22:56 start livematch
05:22:56 watching livematch: 3 stop rule(s)
05:23:54 progress livematch: 31/248 (12%) battles, 1945/h, ETA 7 min, 0 failed, skips 8.7/battle (last 100), bb +0.21
```
