# Queue pc-lines-zw: progress

Updated 2026-12-29 11:35:31 PC time (11:35 UTC), runner pid 12944.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1175 battles/h, about 0 min left (ends ~11:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 6.9, last 100 7.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.24 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.04 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1050 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1037 h before this step started: check it is not stale

### scan

**38 of 2664 battles** (1%), 0 failed. Running 1 min, 3669 battles/h, about 43 min left (ends ~12:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.4 overall, first 38 17.4, last 38 17.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 13 | 0 | 91.41 | - | - | - | 17.2 |
| aa | 12 | 0 | 92.01 | +0.54 (10 robots) | ±1.04 | -1.05 .. +2.13 | 16.2 |
| ln | 13 | 0 | 92.37 | +0.54 (9 robots) | ±1.13 | -1.20 .. +2.27 | 18.7 |

APS = mean difference over the robots read x 37 panel robots / 37 pairings.
A/A: aa - c +0.54 pts over 10 robots; 1% band ±3.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 38 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | waiting | 13 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2626 battles unrun (about 43 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:20:23 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
11:20:23 start prep
11:20:26 progress pushed to origin claude/pc-lines-zw-progress (every 15 min)
11:22:13 prep exit=0 in 109 s
11:22:13 start livematch
11:22:13 watching livematch: 3 stop rule(s)
11:22:24 progress livematch: 0/248 (0%) battles, 0 failed
11:34:53 livematch exit=0 in 759 s
11:34:53 start scan
11:34:53 watching scan: 4 stop rule(s)
```
