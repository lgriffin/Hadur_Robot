# Queue pc-fire-idle2: progress

Updated 2026-12-21 18:10:12 PC time (18:10 UTC), runner pid 171420.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1117 battles/h, about 0 min left (ends ~18:10 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.3, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.85 | - | - | - | 11.9 |
| bb | 123 | 0 | 84.31 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.43 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 864 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 851 h before this step started: check it is not stale

### Queue log (last lines)

```
17:55:03 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
17:55:03 start prep
17:55:06 progress pushed to origin claude/pc-fire-idle2-progress (every 15 min)
17:57:03 prep exit=0 in 119 s
17:57:03 start livematch
17:57:03 watching livematch: 3 stop rule(s)
17:57:05 progress livematch: 0/248 (0%) battles, 0 failed
```
