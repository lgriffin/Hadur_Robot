# Queue pc-cover-pk: progress

Updated 2026-12-15 10:26:58 PC time (10:26 UTC), runner pid 160084.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1148 battles/h, about 0 min left (ends ~10:27 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.0, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.77 | - | - | - | 12.1 |
| bb | 123 | 0 | 83.97 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.42 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 713 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 700 h before this step started: check it is not stale

### Queue log (last lines)

```
10:11:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:11:51 start prep
10:11:53 progress pushed to origin claude/pc-cover-pk-progress (every 15 min)
10:14:09 prep exit=0 in 138 s
10:14:09 start livematch
10:14:09 watching livematch: 3 stop rule(s)
10:14:52 progress livematch: 27/248 (11%) battles, 2298/h, ETA 6 min, 0 failed, skips 7.8/battle (last 100), bb +0.26
```
