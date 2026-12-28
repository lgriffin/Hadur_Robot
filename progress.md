# Queue pc-lines-zs: progress

Updated 2026-12-28 20:59:56 PC time (20:59 UTC), runner pid 17700.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` running
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1099 battles/h, about 0 min left (ends ~20:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 6.6, last 100 9.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.26 | - | - | - | 12.5 |
| bb | 124 | 0 | 83.85 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1035 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1022 h before this step started: check it is not stale

### screen

**1167 of 1808 battles** (65%), 0 failed. Running 15 min, 4712 battles/h, about 8 min left (ends ~21:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 100 16.4, last 100 17.7; engine disables 25.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 582 | 0 | 95.23 | - | - | - | 17.2 |
| ln | 585 | 0 | 94.33 | -0.90 (221 robots) | ±0.42 | -1.54 .. -0.25 | 16.7 |

APS = mean difference over the robots read x 226 panel robots / 226 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1167 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.1 a battle over the last 24 (first 24: 16.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 641 battles unrun (about 8 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:29:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:29:36 start prep
20:29:38 progress pushed to origin claude/pc-lines-zs-progress (every 15 min)
20:31:32 prep exit=0 in 116 s
20:31:32 start livematch
20:31:32 watching livematch: 3 stop rule(s)
20:31:37 progress livematch: 0/248 (0%) battles, 0 failed
20:45:04 livematch exit=0 in 812 s
20:45:04 start screen
20:45:04 watching screen: 4 stop rule(s)
```
