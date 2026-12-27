# Queue pc-matrix: progress

Updated 2026-12-27 15:32:16 PC time (15:32 UTC), runner pid 48388.

- `prep` done, exit 0 in 7 min
- `livematch` running
- `pool` pending
- `leaders` pending
- `read` pending
- `pr` pending

### livematch

**154 of 248 battles** (62%), 0 failed. Running 8 min, 1188 battles/h, about 5 min left (ends ~15:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.1 overall, first 100 6.4, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 76 | 0 | 69.99 | - | - | - | 11.8 |
| bb | 78 | 0 | 83.53 | +0.35 (30 robots) | ±0.07 | +0.25 .. +0.46 | 0.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 154 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 94 battles unrun (about 5 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1006 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 993 h before this step started: check it is not stale

### Queue log (last lines)

```
15:17:09 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
15:17:09 start prep
15:17:12 progress pushed to origin claude/pc-matrix-progress (every 15 min)
15:24:29 prep exit=0 in 440 s
15:24:29 start livematch
15:24:29 watching livematch: 3 stop rule(s)
15:25:13 progress livematch: 19/248 (8%) battles, 1581/h, ETA 9 min, 0 failed, skips 6.3/battle (last 100), bb +0.41
```
