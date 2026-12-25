# Queue pc-lines-zb: progress

Updated 2026-12-25 18:45:55 PC time (18:45 UTC), runner pid 187056.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1057 battles/h, about 0 min left (ends ~18:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 8.0, last 100 7.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.23 | - | - | - | 12.8 |
| bb | 124 | 0 | 84.27 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.45 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 961 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 948 h before this step started: check it is not stale

### scan

**362 of 432 battles** (84%), 0 failed. Running 4 min, 5268 battles/h, about 1 min left (ends ~18:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.5 overall, first 100 17.2, last 100 16.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 120 | 0 | 96.43 | - | - | - | 15.9 |
| aa | 121 | 0 | 96.50 | +0.07 (6 robots) | ±0.28 | -0.37 .. +0.50 | 15.9 |
| ln | 121 | 0 | 97.32 | +0.85 (6 robots) | ±0.28 | +0.43 .. +1.28 | 17.8 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c +0.07 pts over 6 robots; 1% band ±1.06 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 362 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 17.8 a battle over the last 24 (first 24: 18.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 70 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:25:43 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:25:43 start prep
18:25:46 progress pushed to origin claude/pc-lines-zb-progress (every 15 min)
18:27:42 prep exit=0 in 118 s
18:27:42 start livematch
18:27:42 watching livematch: 3 stop rule(s)
18:27:44 progress livematch: 0/248 (0%) battles, 0 failed
18:41:47 livematch exit=0 in 844 s
18:41:47 start scan
18:41:47 watching scan: 4 stop rule(s)
```
