# Queue pc-dd17-cap: progress

Updated 2026-12-25 21:52:37 PC time (21:52 UTC), runner pid 212448.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `c` running
- `aa` pending
- `pc` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 797 battles/h, about 0 min left (ends ~21:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.7, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.95 | - | - | - | 12.1 |
| bb | 62 | 0 | 83.93 | +0.36 (31 robots) | ±0.07 | +0.24 .. +0.47 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 964 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 951 h before this step started: check it is not stale

### c

**32 battles**, 0 failed. Running 4 min, 494 battles/h. Last battle 0 min ago.
Skipped turns a battle: 11.0 overall, first 32 11.0, last 32 11.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 32 |
| `skips 60 over 24` | halt | ok | 10.3 a battle over the last 24 (first 24: 11.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
21:37:28 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:37:28 start prep
21:37:32 progress pushed to origin claude/pc-dd17-cap-progress (every 15 min)
21:39:23 prep exit=0 in 115 s
21:39:23 start livematch
21:39:23 watching livematch: 3 stop rule(s)
21:39:30 progress livematch: 0/124 (0%) battles, 0 failed
21:48:44 livematch exit=0 in 560 s
21:48:44 start c
21:48:44 watching c: 3 stop rule(s)
```
