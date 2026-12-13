# Queue pc-peak-k-learners: progress

Updated 2026-12-13 07:55:34 PC time (07:55 UTC), runner pid 36096.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1098 battles/h, about 0 min left (ends ~07:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.3, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.17 | - | - | - | 11.4 |
| bb | 123 | 0 | 83.85 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.42 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 662 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 649 h before this step started: check it is not stale

### Queue log (last lines)

```
07:40:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:40:26 start prep
07:40:28 progress pushed to origin claude/pc-peak-k-learners-progress (every 15 min)
07:42:07 prep exit=0 in 101 s
07:42:07 start livematch
07:42:07 watching livematch: 3 stop rule(s)
07:42:27 progress livematch: 5/248 (2%) battles, 940/h, ETA 16 min, 0 failed, skips 3.0/battle (last 100)
```
