# Queue pc-inc-lead: progress

Updated 2026-12-20 10:31:36 PC time (10:31 UTC), runner pid 171264.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1104 battles/h, about 0 min left (ends ~10:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.8, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.32 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.20 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 832 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 819 h before this step started: check it is not stale

### scan

**91 of 96 battles** (95%), 0 failed. Running 7 min, 764 battles/h, about 0 min left (ends ~10:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.6 overall, first 91 26.6, last 91 26.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 23 | 0 | 66.56 | - | - | - | 26.3 |
| aa | 22 | 0 | 67.67 | +1.11 (1 robots) | - | - | 25.3 |
| lf | 23 | 0 | 68.24 | +1.14 (1 robots) | - | - | 25.8 |
| lg | 23 | 0 | 69.03 | +1.93 (1 robots) | - | - | 28.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +1.11 pts over 1 robots; 1% band ±2.46 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 91 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 23.2 a battle over the last 24 (first 24: 31.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:08:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:08:24 start prep
10:08:27 progress pushed to origin claude/pc-inc-lead-progress (every 15 min)
10:10:58 prep exit=0 in 153 s
10:10:58 start livematch
10:10:58 watching livematch: 3 stop rule(s)
10:11:25 progress livematch: 16/248 (6%) battles, 2119/h, ETA 7 min, 0 failed, skips 9.0/battle (last 100), bb +0.17
10:24:27 livematch exit=0 in 808 s
10:24:27 start scan
10:24:27 watching scan: 4 stop rule(s)
```
