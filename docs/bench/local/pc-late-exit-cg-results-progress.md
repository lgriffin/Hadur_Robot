# Queue pc-late-exit-cg: progress

Updated 2026-12-28 23:47:52 PC time (23:47 UTC), runner pid 25036.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `half` done, exit 0 in 2 min
- `live` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1076 battles/h, about 0 min left (ends ~23:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.5, last 100 7.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.56 | - | - | - | 12.8 |
| bb | 124 | 0 | 83.95 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1038 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1025 h before this step started: check it is not stale

### half

**72 of 72 battles** (100%), 0 failed. Running 2 min, 1837 battles/h, about 0 min left (ends ~23:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 37.8 overall, first 72 37.8, last 72 37.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 64.71 | - | - | - | 37.2 |
| aa | 24 | 0 | 65.60 | +0.89 (1 robots) | - | - | 36.8 |
| le | 24 | 0 | 75.70 | +10.54 (1 robots) | - | - | 39.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.89 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### live

**57 of 72 battles** (79%), 0 failed. Running 2 min, 1578 battles/h, about 1 min left (ends ~23:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.1 overall, first 57 14.1, last 57 14.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 19 | 0 | 95.81 | - | - | - | 13.3 |
| aa | 20 | 0 | 95.57 | -0.24 (1 robots) | - | - | 15.4 |
| le | 18 | 0 | 95.03 | -0.66 (1 robots) | - | - | 13.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.24 pts over 1 robots; 1% band ±2.64 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 57 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 15 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:27:41 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
23:27:41 start prep
23:27:45 progress pushed to origin claude/pc-late-exit-cg-progress (every 15 min)
23:29:31 prep exit=0 in 109 s
23:29:31 start livematch
23:29:31 watching livematch: 3 stop rule(s)
23:29:42 progress livematch: 0/248 (0%) battles, 0 failed
23:43:20 livematch exit=0 in 829 s
23:43:20 start half
23:43:20 watching half: 3 stop rule(s)
23:45:41 half exit=0 in 141 s
23:45:41 start live
23:45:41 watching live: 3 stop rule(s)
```
