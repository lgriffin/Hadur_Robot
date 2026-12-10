# Queue pc-posture-read: progress

Updated 2026-12-10 10:32:26 PC time (10:32 UTC), runner pid 103564.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 941 battles/h, about 0 min left (ends ~09:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.5, last 100 5.7; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.98 | - | - | - | 12.1 |
| bb | 62 | 0 | 84.45 | +0.37 (31 robots) | ±0.07 | +0.26 .. +0.48 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 592 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 579 h before this step started: check it is not stale

### scan

**728 of 732 battles** (99%), 0 failed. Running 37 min, 1030 battles/h, about 0 min left (ends ~10:32 PC time). Last battle 1 min ago.
Skipped turns a battle: 5.3 overall, first 100 7.0, last 100 4.5; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 243 | 0 | 76.86 | - | - | - | 14.0 |
| bb | 243 | 0 | 82.96 | +6.10 (61 robots) | ±1.35 | +4.04 .. +8.16 | 1.7 |
| dg | 242 | 0 | 77.01 | +0.15 (61 robots) | ±1.16 | -1.64 .. +1.93 | 0.2 |

APS = mean difference over the robots read x 61 panel robots / 61 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 728 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 13.0 a battle over the last 200 (first 200: 14.4) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 579 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 398 h before this step started: check it is not stale

### Queue log (last lines)

```
09:46:56 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
09:46:56 start prep
09:46:59 progress pushed to origin claude/pc-posture-read-progress (every 15 min)
09:47:18 prep exit=0 in 21 s
09:47:18 start livematch
09:47:18 watching livematch: 3 stop rule(s)
09:47:57 progress livematch: 14/124 (11%) battles, 1314/h, ETA 5 min, 0 failed, skips 13.7/battle (last 100), bb +0.24
09:55:13 livematch exit=0 in 474 s
09:55:13 start scan
09:55:13 watching scan: 4 stop rule(s)
10:18:17 progress scan: 528/732 (72%) battles, 1374/h, ETA 9 min, 0 failed, skips 4.7/battle (last 100), bb +6.09, dg +0.57
```
