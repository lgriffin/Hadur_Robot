# Queue pc-locks59: progress

Updated 2026-12-09 01:20:16 PC time (01:20 UTC), runner pid 105132.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-kd56` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 908 battles/h, about 0 min left (ends ~01:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.0, last 100 5.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.67 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.48 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.48 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 559 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 546 h before this step started: check it is not stale

### lock

**222 of 1152 battles** (19%), 0 failed. Running 5 min, 2526 battles/h, about 22 min left (ends ~01:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.4 overall, first 100 11.6, last 100 11.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 110 | 0 | 78.32 | - | - | - | 11.6 |
| aa | 112 | 0 | 78.10 | -0.00 (12 robots) | ±0.01 | -0.01 .. +0.01 | 11.1 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.22 pts over 12 robots; 1% band ±1.11 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 222 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.5 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 930 battles unrun (about 22 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:05:08 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
01:05:08 start prep
01:05:10 progress pushed to origin claude/pc-locks59-progress (every 15 min)
01:06:48 prep exit=0 in 99 s
01:06:48 start livematch
01:06:48 watching livematch: 3 stop rule(s)
01:07:09 progress livematch: 5/124 (4%) battles, 850/h, ETA 8 min, 0 failed, skips 4.8/battle (last 100), bb +0.04
01:14:59 livematch exit=0 in 491 s
01:14:59 start lock
01:14:59 watching lock: 4 stop rule(s)
```
