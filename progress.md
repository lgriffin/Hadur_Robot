# Queue pc-rail-b: progress

Updated 2026-12-10 23:28:29 PC time (23:28 UTC), runner pid 68212.

- `prep` done, exit 0 in 9 min
- `livematch` running
- `screen` pending
- `gate` pending
- `pr` pending

### livematch

**117 of 124 battles** (94%), 0 failed. Running 6 min, 1206 battles/h, about 0 min left (ends ~23:28 PC time). Last battle 1 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.5, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 59 | 0 | 72.07 | - | - | - | 10.7 |
| bb | 58 | 0 | 83.64 | +0.31 (29 robots) | ±0.05 | +0.23 .. +0.39 | 0.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 117 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 7 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 606 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 593 h before this step started: check it is not stale

### Queue log (last lines)

```
23:13:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:13:22 start prep
23:13:24 progress pushed to origin claude/pc-rail-b-progress (every 15 min)
23:22:39 prep exit=0 in 557 s
23:22:39 start livematch
23:22:39 watching livematch: 3 stop rule(s)
23:23:26 progress livematch: 23/124 (19%) battles, 1786/h, ETA 3 min, 0 failed, skips 5.0/battle (last 100), bb +0.27
```
