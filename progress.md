# Queue pc-pair-bs: progress

Updated 2026-12-25 10:48:04 PC time (10:48 UTC), runner pid 172376.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `half` pending
- `quarter` pending
- `live` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1126 battles/h, about 0 min left (ends ~10:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.4 overall, first 100 8.2, last 100 8.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.05 | - | - | - | 13.5 |
| bb | 123 | 0 | 84.01 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 3.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 953 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 940 h before this step started: check it is not stale

### Queue log (last lines)

```
10:32:56 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
10:32:56 start prep
10:32:59 progress pushed to origin claude/pc-pair-bs-progress (every 15 min)
10:35:01 prep exit=0 in 124 s
10:35:01 start livematch
10:35:01 watching livematch: 3 stop rule(s)
10:35:57 progress livematch: 32/248 (13%) battles, 2041/h, ETA 6 min, 0 failed, skips 9.9/battle (last 100), bb +0.33
```
