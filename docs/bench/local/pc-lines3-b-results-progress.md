# Queue pc-lines3-b: progress

Updated 2026-12-24 13:24:43 PC time (13:24 UTC), runner pid 187436.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1079 battles/h, about 0 min left (ends ~13:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.0, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.65 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.13 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.42 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 931 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 918 h before this step started: check it is not stale

### scan

**104 of 144 battles** (72%), 0 failed. Running 2 min, 4070 battles/h, about 1 min left (ends ~13:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.5 overall, first 100 14.5, last 100 14.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 35 | 0 | 89.74 | - | - | - | 14.8 |
| aa | 35 | 0 | 89.44 | -0.59 (2 robots) | ±2.92 | -5.06 .. +3.89 | 13.3 |
| ln | 34 | 0 | 90.12 | +1.09 (2 robots) | ±2.81 | -3.21 .. +5.39 | 15.3 |

APS = mean difference over the robots read x 2 panel robots / 1 pairings.
A/A: aa - c -0.29 pts over 2 robots; 1% band ±1.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 104 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 14.8 a battle over the last 24 (first 24: 16.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 40 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:07:34 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
13:07:34 start prep
13:07:37 progress pushed to origin claude/pc-lines3-b-progress (every 15 min)
13:09:23 prep exit=0 in 109 s
13:09:23 start livematch
13:09:23 watching livematch: 3 stop rule(s)
13:09:34 progress livematch: 0/248 (0%) battles, 0 failed
13:23:11 livematch exit=0 in 827 s
13:23:11 start scan
13:23:11 watching scan: 4 stop rule(s)
```
