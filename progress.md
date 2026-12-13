# Queue pc-peak-k7: progress

Updated 2026-12-13 09:38:28 PC time (09:38 UTC), runner pid 59172.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1161 battles/h, about 0 min left (ends ~09:38 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.06 | - | - | - | 11.4 |
| bb | 123 | 0 | 83.75 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 664 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 651 h before this step started: check it is not stale

### Queue log (last lines)

```
09:23:20 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
09:23:20 start prep
09:23:23 progress pushed to origin claude/pc-peak-k7-progress (every 15 min)
09:25:49 prep exit=0 in 148 s
09:25:49 start livematch
09:25:49 watching livematch: 3 stop rule(s)
09:26:22 progress livematch: 19/248 (8%) battles, 2058/h, ETA 7 min, 0 failed, skips 8.2/battle (last 100), bb +0.32
```
