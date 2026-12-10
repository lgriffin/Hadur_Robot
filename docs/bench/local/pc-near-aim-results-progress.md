# Queue pc-near-aim: progress

Updated 2026-12-09 16:08:18 PC time (16:08 UTC), runner pid 147272.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 875 battles/h, about 0 min left (ends ~15:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.8 overall, first 100 1.7, last 100 1.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.25 | - | - | - | 3.5 |
| bb | 62 | 0 | 84.55 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.46 | 0.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 574 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 561 h before this step started: check it is not stale

### scan

**287 of 288 battles** (100%), 0 failed. Running 22 min, 780 battles/h, about 0 min left (ends ~16:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 3.5 overall, first 100 3.8, last 100 3.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 66.19 | - | - | - | 3.4 |
| aa | 71 | 0 | 66.53 | +0.34 (6 robots) | ±1.20 | -1.50 .. +2.19 | 3.6 |
| kn | 72 | 0 | 65.74 | -0.62 (6 robots) | ±1.99 | -3.66 .. +2.43 | 3.6 |
| kw | 72 | 0 | 65.53 | -0.83 (6 robots) | ±1.78 | -3.55 .. +1.89 | 3.4 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c +0.34 pts over 6 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 287 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 40 arms c` | halt | ok | 3.4 a battle over the last 40 (first 40: 3.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:35:02 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:35:02 start prep
15:35:05 progress pushed to origin claude/pc-near-aim-progress (every 15 min)
15:37:43 prep exit=0 in 161 s
15:37:43 start livematch
15:37:43 watching livematch: 3 stop rule(s)
15:38:04 progress livematch: 4/124 (3%) battles, 714/h, ETA 10 min, 0 failed, skips 0.5/battle (last 100), bb +0.41
15:46:13 livematch exit=0 in 509 s
15:46:13 start scan
15:46:13 watching scan: 4 stop rule(s)
16:08:18 progress scan: 287/288 (100%) battles, 780/h, ETA 0 min, 0 failed, skips 3.5/battle (last 100), aa +0.34, kn -0.62, kw -0.83
```
