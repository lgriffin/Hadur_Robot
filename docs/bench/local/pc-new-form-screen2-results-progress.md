# Queue pc-new-form-screen2: progress

Updated 2026-12-28 23:27:27 PC time (23:27 UTC), runner pid 3392.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `screen` done, exit 0 in 10 min
- `select` done, exit 0 in 0 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1128 battles/h, about 0 min left (ends ~23:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.4, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.60 | - | - | - | 12.1 |
| bb | 124 | 0 | 84.05 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.44 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1037 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1024 h before this step started: check it is not stale

### screen

**744 of 744 battles** (100%), 0 failed. Running 10 min, 4392 battles/h, about 0 min left (ends ~23:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.1 overall, first 100 16.4, last 100 16.9; engine disables 6.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 372 | 0 | 92.34 | - | - | - | 17.5 |
| nf | 372 | 0 | 87.39 | -4.94 (62 robots) | ±1.23 | -6.82 .. -3.06 | 16.7 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 744 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan

**216 of 216 battles** (100%), 0 failed. Running 3 min, 4393 battles/h, about 0 min left (ends ~23:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.8 overall, first 100 15.9, last 100 15.7; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 95.22 | - | - | - | 16.0 |
| aa | 72 | 0 | 95.30 | +0.07 (3 robots) | ±0.11 | -0.09 .. +0.24 | 16.0 |
| nf | 72 | 0 | 96.49 | +1.23 (3 robots) | ±0.71 | +0.15 .. +2.32 | 15.4 |
A/A: aa - c +0.07 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms nf` | halt | ok | 14.9 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
22:59:09 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:59:09 start prep
22:59:12 progress pushed to origin claude/pc-new-form-screen2-progress (every 15 min)
23:01:08 prep exit=0 in 119 s
23:01:08 start livematch
23:01:08 watching livematch: 3 stop rule(s)
23:01:10 progress livematch: 0/248 (0%) battles, 0 failed
23:14:20 livematch exit=0 in 791 s
23:14:20 start screen
23:14:20 watching screen: 3 stop rule(s)
23:24:29 screen exit=0 in 609 s
23:24:29 start select
23:24:30 select exit=0 in 0 s
23:24:30 start scan
23:24:30 watching scan: 4 stop rule(s)
```
