# Queue pc-lines-q: progress

Updated 2026-12-22 20:46:22 PC time (20:46 UTC), runner pid 89328.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1056 battles/h, about 0 min left (ends ~20:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.0 overall, first 100 7.1, last 100 8.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.84 | - | - | - | 13.2 |
| bb | 124 | 0 | 84.18 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 891 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 878 h before this step started: check it is not stale

### scan

**529 of 576 battles** (92%), 0 failed. Running 7 min, 4458 battles/h, about 1 min left (ends ~20:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.4 overall, first 100 19.0, last 100 27.4; engine disables 29.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 179 | 0 | 93.45 | - | - | - | 23.6 |
| aa | 176 | 0 | 93.04 | -0.41 (8 robots) | ±0.45 | -1.10 .. +0.28 | 23.1 |
| ln | 174 | 0 | 94.92 | +1.67 (8 robots) | ±0.68 | +0.64 .. +2.71 | 26.6 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -0.41 pts over 8 robots; 1% band ±0.88 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 529 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 34.0 a battle over the last 24 (first 24: 19.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 47 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:23:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:23:11 start prep
20:23:14 progress pushed to origin claude/pc-lines-q-progress (every 15 min)
20:25:09 prep exit=0 in 117 s
20:25:09 start livematch
20:25:09 watching livematch: 3 stop rule(s)
20:25:12 progress livematch: 0/248 (0%) battles, 0 failed
20:39:15 livematch exit=0 in 845 s
20:39:15 start scan
20:39:15 watching scan: 4 stop rule(s)
```
