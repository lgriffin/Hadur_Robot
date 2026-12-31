# Queue pc-charge: progress

Updated 2026-12-31 14:46:41 PC time (14:46 UTC), runner pid 47128.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1134 battles/h, about 0 min left (ends ~14:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.6, last 100 8.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.12 | - | - | - | 13.4 |
| bb | 123 | 0 | 84.32 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.43 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1101 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1088 h before this step started: check it is not stale

### Queue log (last lines)

```
14:31:34 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:31:34 start prep
14:31:37 progress pushed to origin claude/pc-charge-progress (every 15 min)
14:33:37 prep exit=0 in 123 s
14:33:37 start livematch
14:33:37 watching livematch: 3 stop rule(s)
14:34:35 progress livematch: 30/248 (12%) battles, 1850/h, ETA 7 min, 0 failed, skips 7.2/battle (last 100), bb +0.33
```
