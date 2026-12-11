# Queue pc-s3-sd: progress

Updated 2026-12-11 16:17:50 PC time (16:17 UTC), runner pid 22932.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 922 battles/h, about 0 min left (ends ~16:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.1 overall, first 100 6.2, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.33 | - | - | - | 11.4 |
| bb | 62 | 0 | 84.21 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.46 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 622 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 609 h before this step started: check it is not stale

### scan

**177 of 2160 battles** (8%), 0 failed. Running 4 min, 2423 battles/h, about 49 min left (ends ~17:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.4 overall, first 100 12.6, last 100 12.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 59 | 0 | 81.94 | - | - | - | 11.9 |
| aa | 59 | 0 | 83.04 | +1.63 (37 robots) | ±1.83 | -1.17 .. +4.44 | 12.3 |
| sd | 59 | 0 | 80.89 | -1.00 (37 robots) | ±1.79 | -3.74 .. +1.74 | 13.0 |

APS = mean difference over the robots read x 60 panel robots / 60 pairings.
A/A: aa - c +1.63 pts over 37 robots; 1% band ±1.53 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 177 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | waiting | 59 of 100 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1983 battles unrun (about 49 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:02:41 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:02:41 start prep
16:02:43 progress pushed to origin claude/pc-s3-sd-progress (every 15 min)
16:05:22 prep exit=0 in 161 s
16:05:22 start livematch
16:05:22 watching livematch: 3 stop rule(s)
16:05:43 progress livematch: 5/124 (4%) battles, 893/h, ETA 8 min, 0 failed, skips 3.6/battle (last 100), bb -0.10
16:13:27 livematch exit=0 in 484 s
16:13:27 start scan
16:13:27 watching scan: 4 stop rule(s)
```
