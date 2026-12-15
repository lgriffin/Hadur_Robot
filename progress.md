# Queue pc-bullgf: progress

Updated 2026-12-15 12:36:39 PC time (12:36 UTC), runner pid 130052.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-gfd` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 878 battles/h, about 0 min left (ends ~12:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.0, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.10 | - | - | - | 13.0 |
| bb | 62 | 0 | 83.96 | +0.33 (31 robots) | ±0.08 | +0.21 .. +0.45 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 714 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 701 h before this step started: check it is not stale

### lock

**869 of 1248 battles** (70%), 0 failed. Running 20 min, 2603 battles/h, about 9 min left (ends ~12:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 4.3, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 435 | 0 | 80.24 | - | - | - | 5.5 |
| aa | 434 | 0 | 80.28 | +0.00 (13 robots) | ±0.00 | -0.00 .. +0.01 | 5.7 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.05 pts over 13 robots; 1% band ±0.56 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 869 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 6.1 a battle over the last 24 (first 24: 2.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 379 battles unrun (about 9 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:06:20 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:06:20 start prep
12:06:22 progress pushed to origin claude/pc-bullgf-progress (every 15 min)
12:08:09 prep exit=0 in 108 s
12:08:09 start livematch
12:08:09 watching livematch: 3 stop rule(s)
12:08:21 progress livematch: 0/124 (0%) battles, 0 failed
12:16:37 livematch exit=0 in 508 s
12:16:37 start lock
12:16:37 watching lock: 4 stop rule(s)
```
