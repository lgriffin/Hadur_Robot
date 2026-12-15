# Queue pc-cover-tiny: progress

Updated 2026-12-15 07:57:13 PC time (07:57 UTC), runner pid 157244.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1100 battles/h, about 0 min left (ends ~07:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.8, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.40 | - | - | - | 11.6 |
| bb | 123 | 0 | 84.09 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.43 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 710 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 697 h before this step started: check it is not stale

### Queue log (last lines)

```
07:42:06 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:42:06 start prep
07:42:08 progress pushed to origin claude/pc-cover-tiny-progress (every 15 min)
07:43:45 prep exit=0 in 99 s
07:43:45 start livematch
07:43:45 watching livematch: 3 stop rule(s)
07:44:06 progress livematch: 6/248 (2%) battles, 1021/h, ETA 14 min, 0 failed, skips 3.8/battle (last 100)
```
