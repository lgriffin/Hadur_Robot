# Queue pc-removal-lines: progress

Updated 2026-12-30 10:41:39 PC time (10:41 UTC), runner pid 23536.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1145 battles/h, about 0 min left (ends ~10:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.4 overall, first 100 7.4, last 100 8.9; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.21 | - | - | - | 14.3 |
| bb | 121 | 0 | 83.11 | +0.30 (31 robots) | ±0.07 | +0.20 .. +0.40 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1073 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1060 h before this step started: check it is not stale

### Queue log (last lines)

```
10:26:32 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
10:26:32 start prep
10:26:35 progress pushed to origin claude/pc-removal-lines-progress (every 15 min)
10:28:49 prep exit=0 in 136 s
10:28:49 start livematch
10:28:49 watching livematch: 3 stop rule(s)
10:29:33 progress livematch: 16/248 (6%) battles, 1301/h, ETA 11 min, 0 failed, skips 8.0/battle (last 100), bb +0.37
```
