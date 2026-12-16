# Queue pc-cover-rob: progress

Updated 2026-12-16 07:08:48 PC time (07:08 UTC), runner pid 108584.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1137 battles/h, about 0 min left (ends ~07:08 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.0 overall, first 100 6.4, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.92 | - | - | - | 11.0 |
| bb | 123 | 0 | 84.02 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 733 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 720 h before this step started: check it is not stale

### Queue log (last lines)

```
06:53:40 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
06:53:40 start prep
06:53:42 progress pushed to origin claude/pc-cover-rob-progress (every 15 min)
06:55:52 prep exit=0 in 132 s
06:55:52 start livematch
06:55:52 watching livematch: 3 stop rule(s)
06:56:42 progress livematch: 31/248 (12%) battles, 2262/h, ETA 6 min, 0 failed, skips 5.8/battle (last 100), bb +0.32
```
