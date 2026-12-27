# Queue pc-lines-zl: progress

Updated 2026-12-27 02:51:51 PC time (02:51 UTC), runner pid 3988.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 14 min, 1093 battles/h, about 0 min left (ends ~02:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.2, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 69.85 | - | - | - | 12.5 |
| bb | 123 | 0 | 84.02 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.46 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 993 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 980 h before this step started: check it is not stale

### Queue log (last lines)

```
02:36:44 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
02:36:44 start prep
02:36:46 progress pushed to origin claude/pc-lines-zl-progress (every 15 min)
02:38:20 prep exit=0 in 96 s
02:38:20 start livematch
02:38:20 watching livematch: 3 stop rule(s)
02:38:44 progress livematch: 9/248 (4%) battles, 1341/h, ETA 11 min, 0 failed, skips 5.2/battle (last 100), bb +0.37
```
