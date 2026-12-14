# Queue pc-ramrod: progress

Updated 2026-12-14 08:25:45 PC time (08:25 UTC), runner pid 138604.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1095 battles/h, about 0 min left (ends ~08:25 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.7 overall, first 100 7.5, last 100 6.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.69 | - | - | - | 12.0 |
| bb | 123 | 0 | 83.88 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.43 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 686 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 674 h before this step started: check it is not stale

### Queue log (last lines)

```
08:10:37 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:10:37 start prep
08:10:40 progress pushed to origin claude/pc-ramrod-progress (every 15 min)
08:12:20 prep exit=0 in 102 s
08:12:20 start livematch
08:12:20 watching livematch: 3 stop rule(s)
08:12:38 progress livematch: 4/248 (2%) battles, 792/h, ETA 18 min, 0 failed, skips 0.2/battle (last 100)
```
