# Queue pc-leader-trace: progress

Updated 2026-12-08 09:42:11 PC time (09:42 UTC), runner pid 47716.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 927 battles/h, about 0 min left (ends ~09:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.0, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.69 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.21 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 543 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 530 h before this step started: check it is not stale

### scan

**1302 of 6468 battles** (20%), 0 failed. Running 37 min, 2032 battles/h, about 2.5 h left (ends ~12:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.1 overall, first 100 7.9, last 100 13.1; engine disables 88.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 435 | 0 | 93.52 | - | - | - | 28.7 |
| bb | 433 | 0 | 93.68 | +0.07 (324 robots) | ±0.55 | -0.78 .. +0.92 | 1.4 |
| dg | 434 | 0 | 91.93 | -1.65 (324 robots) | ±0.60 | -2.57 .. -0.73 | 0.1 |

APS = mean difference over the robots read x 539 panel robots / 539 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1302 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 32.4 a battle over the last 200 (first 200: 25.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5166 battles unrun (about 2.5 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 530 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 350 h before this step started: check it is not stale

### Queue log (last lines)

```
08:56:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:56:42 start prep
08:56:44 progress pushed to origin claude/pc-leader-trace-progress (every 15 min)
08:57:04 prep exit=0 in 22 s
08:57:04 start livematch
08:57:04 watching livematch: 3 stop rule(s)
08:57:43 progress livematch: 16/124 (13%) battles, 1505/h, ETA 4 min, 0 failed, skips 5.6/battle (last 100), bb +0.23
09:05:06 livematch exit=0 in 481 s
09:05:06 start scan
09:05:06 watching scan: 4 stop rule(s)
09:28:03 progress scan: 864/6468 (13%) battles, 2261/h, ETA 2.5 h, 0 failed, skips 11.4/battle (last 100), bb +0.02, dg -1.36
```
