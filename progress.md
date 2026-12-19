# Queue pc-inc-ref: progress

Updated 2026-12-19 09:30:30 PC time (09:30 UTC), runner pid 188796.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1165 battles/h, about 0 min left (ends ~09:30 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.8, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.16 | - | - | - | 11.9 |
| bb | 123 | 0 | 83.94 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 808 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 795 h before this step started: check it is not stale

### Queue log (last lines)

```
09:15:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
09:15:22 start prep
09:15:25 progress pushed to origin claude/pc-inc-ref-progress (every 15 min)
09:17:54 prep exit=0 in 151 s
09:17:54 start livematch
09:17:54 watching livematch: 3 stop rule(s)
09:18:24 progress livematch: 18/248 (7%) battles, 2142/h, ETA 6 min, 0 failed, skips 8.1/battle (last 100), bb +0.31
```
