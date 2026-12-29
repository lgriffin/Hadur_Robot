# Queue pc-ref-mem: progress

Updated 2026-12-29 13:47:49 PC time (13:47 UTC), runner pid 10168.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**237 of 248 battles** (96%), 0 failed. Running 12 min, 1152 battles/h, about 1 min left (ends ~13:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.5, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 118 | 0 | 70.81 | - | - | - | 12.0 |
| bb | 119 | 0 | 83.72 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.41 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 237 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 11 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1052 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1039 h before this step started: check it is not stale

### Queue log (last lines)

```
13:32:41 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
13:32:41 start prep
13:32:44 progress pushed to origin claude/pc-ref-mem-progress (every 15 min)
13:35:28 prep exit=0 in 166 s
13:35:28 start livematch
13:35:28 watching livematch: 3 stop rule(s)
13:35:43 progress livematch: 2/248 (1%) battles, 477/h, ETA 31 min, 0 failed, skips 6.5/battle (last 100), bb +0.14
```
