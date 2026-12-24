# Queue pc-lines-zc: progress

Updated 2026-12-24 12:05:12 PC time (12:05 UTC), runner pid 191636.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1115 battles/h, about 0 min left (ends ~12:05 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.6 overall, first 100 7.0, last 100 7.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.88 | - | - | - | 12.4 |
| bb | 123 | 0 | 83.82 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 930 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 917 h before this step started: check it is not stale

### Queue log (last lines)

```
11:50:03 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
11:50:03 start prep
11:50:06 progress pushed to origin claude/pc-lines-zc-progress (every 15 min)
11:52:01 prep exit=0 in 118 s
11:52:01 start livematch
11:52:01 watching livematch: 3 stop rule(s)
11:52:04 progress livematch: 0/248 (0%) battles, 0 failed
```
