# Queue pc-heavy1: progress

Updated 2026-12-19 21:28:40 PC time (21:28 UTC), runner pid 180732.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1104 battles/h, about 0 min left (ends ~21:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.4, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.68 | - | - | - | 11.5 |
| bb | 123 | 0 | 83.84 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.43 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 820 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 807 h before this step started: check it is not stale

### Queue log (last lines)

```
21:13:32 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:13:32 start prep
21:13:34 progress pushed to origin claude/pc-heavy1-progress (every 15 min)
21:15:15 prep exit=0 in 103 s
21:15:15 start livematch
21:15:15 watching livematch: 3 stop rule(s)
21:15:33 progress livematch: 4/248 (2%) battles, 794/h, ETA 18 min, 0 failed, skips 0.2/battle (last 100)
```
