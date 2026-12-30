# Queue pc-lines-zt: progress

Updated 2026-12-28 16:06:32 PC time (16:06 UTC), runner pid 10940.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 994 battles/h, about 0 min left (ends ~15:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.5 overall, first 100 7.5, last 100 9.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.99 | - | - | - | 13.4 |
| bb | 124 | 0 | 84.19 | +0.36 (31 robots) | ±0.05 | +0.29 .. +0.44 | 3.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1030 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1017 h before this step started: check it is not stale

### scan

**571 of 576 battles** (99%), 0 failed. Running 9 min, 3673 battles/h, about 0 min left (ends ~16:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 25.2 overall, first 100 29.3, last 100 16.6; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 191 | 0 | 90.38 | - | - | - | 25.4 |
| aa | 189 | 0 | 90.94 | +0.56 (4 robots) | ±0.59 | -0.35 .. +1.47 | 25.4 |
| ln | 191 | 0 | 94.82 | +4.16 (4 robots) | ±4.42 | -2.61 .. +10.93 | 24.7 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c +0.56 pts over 4 robots; 1% band ±0.85 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 571 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.7 a battle over the last 24 (first 24: 28.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:40:19 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
15:40:19 start prep
15:40:22 progress pushed to origin claude/pc-lines-zt-progress (every 15 min)
15:42:14 prep exit=0 in 114 s
15:42:14 start livematch
15:42:14 watching livematch: 3 stop rule(s)
15:42:21 progress livematch: 0/248 (0%) battles, 0 failed
15:57:12 livematch exit=0 in 898 s
15:57:12 start scan
15:57:12 watching scan: 4 stop rule(s)
```
