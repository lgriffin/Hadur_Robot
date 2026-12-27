# Queue pc-nv21: progress

Updated 2026-12-27 20:05:40 PC time (20:05 UTC), runner pid 29360.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**231 of 248 battles** (93%), 0 failed. Running 12 min, 1192 battles/h, about 1 min left (ends ~20:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.2, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 114 | 0 | 71.02 | - | - | - | 11.8 |
| bb | 117 | 0 | 83.44 | +0.32 (31 robots) | ±0.06 | +0.22 .. +0.41 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 231 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 17 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1010 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 997 h before this step started: check it is not stale

### Queue log (last lines)

```
19:50:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:50:33 start prep
19:50:36 progress pushed to origin claude/pc-nv21-progress (every 15 min)
19:54:02 prep exit=0 in 209 s
19:54:02 start livematch
19:54:02 watching livematch: 3 stop rule(s)
19:54:35 progress livematch: 11/248 (4%) battles, 1231/h, ETA 12 min, 0 failed, skips 6.4/battle (last 100), bb +0.29
```
