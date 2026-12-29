# Queue pc-dd19c: progress

Updated 2026-12-29 00:03:59 PC time (00:03 UTC), runner pid 3040.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**237 of 248 battles** (96%), 0 failed. Running 12 min, 1142 battles/h, about 1 min left (ends ~00:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.0, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 118 | 0 | 69.72 | - | - | - | 11.6 |
| bb | 119 | 0 | 83.66 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 237 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 11 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1038 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1025 h before this step started: check it is not stale

### Queue log (last lines)

```
23:48:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
23:48:52 start prep
23:48:55 progress pushed to origin claude/pc-dd19c-progress (every 15 min)
23:51:32 prep exit=0 in 159 s
23:51:32 start livematch
23:51:32 watching livematch: 3 stop rule(s)
23:51:53 progress livematch: 7/248 (3%) battles, 1193/h, ETA 12 min, 0 failed, skips 9.0/battle (last 100), bb +0.15
```
