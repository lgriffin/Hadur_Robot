# Queue pc-lines-ze: progress

Updated 2026-12-24 12:42:25 PC time (12:42 UTC), runner pid 206868.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1120 battles/h, about 0 min left (ends ~12:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.7 overall, first 100 8.6, last 100 9.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.67 | - | - | - | 14.7 |
| bb | 123 | 0 | 83.81 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 4.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 931 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 918 h before this step started: check it is not stale

### Queue log (last lines)

```
12:27:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
12:27:15 start prep
12:27:17 progress pushed to origin claude/pc-lines-ze-progress (every 15 min)
12:29:17 prep exit=0 in 122 s
12:29:17 start livematch
12:29:17 watching livematch: 3 stop rule(s)
12:30:18 progress livematch: 34/248 (14%) battles, 2023/h, ETA 6 min, 0 failed, skips 8.4/battle (last 100), bb +0.32
```
