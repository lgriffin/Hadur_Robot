# Queue pc-lines-zi: progress

Updated 2026-12-25 20:18:59 PC time (20:18 UTC), runner pid 213064.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1048 battles/h, about 0 min left (ends ~20:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.2 overall, first 100 8.3, last 100 8.0; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.14 | - | - | - | 13.7 |
| bb | 124 | 0 | 84.09 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.45 | 2.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 962 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 949 h before this step started: check it is not stale

### scan

**71 of 72 battles** (99%), 0 failed. Running 14 min, 302 battles/h, about 0 min left (ends ~20:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.7 overall, first 71 8.7, last 71 8.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 23 | 0 | 28.35 | - | - | - | 6.9 |
| aa | 24 | 0 | 27.64 | -0.71 (1 robots) | - | - | 7.0 |
| ln | 24 | 0 | 59.78 | +31.79 (1 robots) | - | - | 12.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.71 pts over 1 robots; 1% band ±2.41 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 71 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 12.2 a battle over the last 24 (first 24: 12.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:48:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:48:38 start prep
19:48:41 progress pushed to origin claude/pc-lines-zi-progress (every 15 min)
19:50:40 prep exit=0 in 121 s
19:50:40 start livematch
19:50:40 watching livematch: 3 stop rule(s)
19:51:41 progress livematch: 33/248 (13%) battles, 1958/h, ETA 7 min, 0 failed, skips 9.5/battle (last 100), bb +0.35
20:04:52 livematch exit=0 in 851 s
20:04:52 start scan
20:04:52 watching scan: 4 stop rule(s)
```
