# Queue pc-locks73: progress

Updated 2026-12-11 19:40:16 PC time (19:40 UTC), runner pid 120880.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-la` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 852 battles/h, about 0 min left (ends ~19:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.0, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.70 | - | - | - | 11.3 |
| bb | 62 | 0 | 83.94 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 626 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 613 h before this step started: check it is not stale

### lock

**170 of 1248 battles** (14%), 0 failed. Running 4 min, 2292 battles/h, about 28 min left (ends ~20:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.0, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 87 | 0 | 75.87 | - | - | - | 11.2 |
| aa | 83 | 0 | 77.44 | +0.02 (13 robots) | ±0.01 | -0.01 .. +0.04 | 10.4 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +1.57 pts over 13 robots; 1% band ±1.27 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 170 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.0 a battle over the last 24 (first 24: 12.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1078 battles unrun (about 28 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:25:08 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:25:08 start prep
19:25:11 progress pushed to origin claude/pc-locks73-progress (every 15 min)
19:27:05 prep exit=0 in 116 s
19:27:05 start livematch
19:27:05 watching livematch: 3 stop rule(s)
19:27:09 progress livematch: 0/124 (0%) battles, 0 failed
19:35:49 livematch exit=0 in 524 s
19:35:49 start lock
19:35:49 watching lock: 4 stop rule(s)
```
