# Queue pc-lines-zi: progress

Updated 2026-12-25 20:03:49 PC time (20:03 UTC), runner pid 213064.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1118 battles/h, about 0 min left (ends ~20:03 PC time). Last battle 1 min ago.
Skipped turns a battle: 8.2 overall, first 100 8.3, last 100 8.0; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.22 | - | - | - | 13.8 |
| bb | 123 | 0 | 84.09 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.45 | 2.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 962 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 949 h before this step started: check it is not stale

### Queue log (last lines)

```
19:48:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:48:38 start prep
19:48:41 progress pushed to origin claude/pc-lines-zi-progress (every 15 min)
19:50:40 prep exit=0 in 121 s
19:50:40 start livematch
19:50:40 watching livematch: 3 stop rule(s)
19:51:41 progress livematch: 33/248 (13%) battles, 1958/h, ETA 7 min, 0 failed, skips 9.5/battle (last 100), bb +0.35
```
