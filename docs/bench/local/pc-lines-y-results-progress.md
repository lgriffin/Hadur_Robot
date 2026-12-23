# Queue pc-lines-y: progress

Updated 2026-12-23 16:17:08 PC time (16:17 UTC), runner pid 185604.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 12 min
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1091 battles/h, about 0 min left (ends ~16:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 6.5, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.01 | - | - | - | 11.2 |
| bb | 124 | 0 | 83.81 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 910 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 897 h before this step started: check it is not stale

### scan

**1008 of 1008 battles** (100%), 0 failed. Running 12 min, 5210 battles/h, about 0 min left (ends ~16:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.3 overall, first 100 15.1, last 100 13.9; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 336 | 0 | 98.47 | - | - | - | 14.6 |
| aa | 336 | 0 | 98.50 | +0.03 (14 robots) | ±0.12 | -0.16 .. +0.22 | 14.7 |
| ln | 336 | 0 | 99.29 | +0.80 (14 robots) | ±0.17 | +0.55 .. +1.06 | 16.5 |

APS = mean difference over the robots read x 14 panel robots / 14 pairings.
A/A: aa - c +0.03 pts over 14 robots; 1% band ±0.64 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1008 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 14.9 a battle over the last 24 (first 24: 16.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:49:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
15:49:57 start prep
15:50:00 progress pushed to origin claude/pc-lines-y-progress (every 15 min)
15:51:53 prep exit=0 in 115 s
15:51:53 start livematch
15:51:53 watching livematch: 3 stop rule(s)
15:51:58 progress livematch: 0/248 (0%) battles, 0 failed
16:05:31 livematch exit=0 in 818 s
16:05:31 start scan
16:05:31 watching scan: 4 stop rule(s)
16:17:08 scan exit=0 in 696 s
```
