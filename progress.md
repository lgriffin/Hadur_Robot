# Queue pc-locks61: progress

Updated 2026-12-09 12:07:02 PC time (12:07 UTC), runner pid 130976.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-kykz` pending
- `lock-kc5` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~11:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.2, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.50 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.37 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.48 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 569 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 556 h before this step started: check it is not stale

### lock

**1150 of 1152 battles** (100%), 0 failed. Running 1.1 h, 916 battles/h, about 0 min left (ends ~12:07 PC time). Last battle 3 min ago.
Skipped turns a battle: 10.4 overall, first 100 11.4, last 100 10.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 575 | 0 | 79.15 | - | - | - | 10.4 |
| aa | 575 | 0 | 79.02 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.01 | 10.3 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.13 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1150 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.9 a battle over the last 24 (first 24: 14.5) |
| `stall 30m` | halt | ok | last battle 3 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:51:06 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:51:06 start prep
10:51:09 progress pushed to origin claude/pc-locks61-progress (every 15 min)
10:53:46 prep exit=0 in 159 s
10:53:46 start livematch
10:53:46 watching livematch: 3 stop rule(s)
10:54:08 progress livematch: 5/124 (4%) battles, 811/h, ETA 9 min, 0 failed, skips 4.6/battle (last 100), bb +0.07
11:02:07 livematch exit=0 in 500 s
11:02:07 start lock
11:02:07 watching lock: 4 stop rule(s)
11:24:30 progress lock: 460/1152 (40%) battles, 1233/h, ETA 34 min, 0 failed, skips 9.5/battle (last 100), aa +0.00
11:54:53 progress lock: 975/1152 (85%) battles, 1010/h, ETA 11 min, 0 failed, skips 10.2/battle (last 100), aa -0.00
```
