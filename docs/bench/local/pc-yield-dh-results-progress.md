# Queue pc-yield-dh: progress

Updated 2026-12-24 23:55:21 PC time (23:55 UTC), runner pid 201784.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1058 battles/h, about 0 min left (ends ~23:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.0 overall, first 100 7.4, last 100 7.9; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.01 | - | - | - | 13.5 |
| bb | 124 | 0 | 83.68 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 942 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 929 h before this step started: check it is not stale

### scan

**56 of 72 battles** (78%), 0 failed. Running 1 min, 2817 battles/h, about 0 min left (ends ~23:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.4 overall, first 56 16.4, last 56 16.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 17 | 0 | 98.16 | - | - | - | 16.5 |
| aa | 20 | 0 | 98.02 | -0.14 (1 robots) | - | - | 16.1 |
| yr | 19 | 0 | 99.07 | +0.98 (1 robots) | - | - | 16.5 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.14 pts over 1 robots; 1% band ±2.72 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 56 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.0 a battle over the last 24 (first 24: 17.8) |
| `skips 60 over 24 arms yr` | halt | waiting | 19 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 16 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:38:12 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
23:38:12 start prep
23:38:15 progress pushed to origin claude/pc-yield-dh-progress (every 15 min)
23:40:05 prep exit=0 in 113 s
23:40:05 start livematch
23:40:05 watching livematch: 3 stop rule(s)
23:40:13 progress livematch: 0/248 (0%) battles, 0 failed
23:54:09 livematch exit=0 in 844 s
23:54:09 start scan
23:54:09 watching scan: 5 stop rule(s)
```
