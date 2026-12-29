# Queue pc-inc-lift: progress

Updated 2026-12-29 10:43:33 PC time (10:43 UTC), runner pid 9180.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `scang` pending
- `read` pending
- `readg` pending
- `pr` pending

### livematch

**232 of 248 battles** (94%), 0 failed. Running 12 min, 1198 battles/h, about 1 min left (ends ~10:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.4, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 114 | 0 | 70.15 | - | - | - | 12.3 |
| bb | 118 | 0 | 83.72 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 232 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 16 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1049 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1036 h before this step started: check it is not stale

### Queue log (last lines)

```
10:28:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
10:28:26 start prep
10:28:29 progress pushed to origin claude/pc-inc-lift-progress (every 15 min)
10:31:55 prep exit=0 in 209 s
10:31:55 start livematch
10:31:55 watching livematch: 3 stop rule(s)
10:32:28 progress livematch: 11/248 (4%) battles, 1231/h, ETA 12 min, 0 failed, skips 6.8/battle (last 100), bb +0.31
```
