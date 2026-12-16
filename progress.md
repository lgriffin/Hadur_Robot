# Queue pc-pairing: progress

Updated 2026-12-16 15:59:35 PC time (15:59 UTC), runner pid 190300.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `pilot` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**244 of 248 battles** (98%), 0 failed. Running 14 min, 1075 battles/h, about 0 min left (ends ~15:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 3.6, last 100 6.2; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 68.99 | - | - | - | 13.9 |
| bb | 122 | 0 | 83.66 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.47 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 244 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 742 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 729 h before this step started: check it is not stale

### Queue log (last lines)

```
15:44:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:44:26 start prep
15:44:29 progress pushed to origin claude/pc-pairing-progress (every 15 min)
15:45:57 prep exit=0 in 91 s
15:45:57 start livematch
15:45:57 watching livematch: 3 stop rule(s)
15:46:28 progress livematch: 12/248 (5%) battles, 1429/h, ETA 10 min, 0 failed, skips 1.9/battle (last 100), bb +0.20
```
