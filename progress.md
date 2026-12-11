# Queue pc-locks71: progress

Updated 2026-12-11 08:30:50 PC time (08:30 UTC), runner pid 106756.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-cx` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 876 battles/h, about 0 min left (ends ~07:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.0, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.23 | - | - | - | 10.9 |
| bb | 62 | 0 | 83.89 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 614 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 601 h before this step started: check it is not stale

### lock

**1705 of 2112 battles** (81%), 0 failed. Running 35 min, 2884 battles/h, about 8 min left (ends ~08:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.7 overall, first 100 12.1, last 100 11.8; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 854 | 0 | 86.20 | - | - | - | 11.8 |
| aa | 851 | 0 | 86.23 | +0.00 (22 robots) | ±0.01 | -0.01 .. +0.01 | 11.7 |

APS = mean difference over the robots read x 22 panel robots / 1217 pairings.
A/A: aa - c +0.03 pts over 22 robots; 1% band ±0.40 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1705 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.3 a battle over the last 24 (first 24: 13.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 407 battles unrun (about 8 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:45:16 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:45:16 start prep
07:45:18 progress pushed to origin claude/pc-locks71-progress (every 15 min)
07:47:00 prep exit=0 in 104 s
07:47:00 start livematch
07:47:00 watching livematch: 3 stop rule(s)
07:47:16 progress livematch: 1/124 (1%) battles, 223/h, ETA 33 min, 0 failed, skips 0.0/battle (last 100)
07:55:30 livematch exit=0 in 509 s
07:55:30 start lock
07:55:30 watching lock: 4 stop rule(s)
08:17:39 progress lock: 1082/2112 (51%) battles, 2931/h, ETA 21 min, 0 failed, skips 11.5/battle (last 100), aa -0.00
```
