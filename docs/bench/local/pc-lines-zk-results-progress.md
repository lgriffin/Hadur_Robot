# Queue pc-lines-zk: progress

Updated 2026-12-27 02:35:35 PC time (02:35 UTC), runner pid 44908.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~02:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.3, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.96 | - | - | - | 12.7 |
| bb | 124 | 0 | 83.99 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 993 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 980 h before this step started: check it is not stale

### scan

**20 of 72 battles** (28%), 0 failed. Running 1 min, 2167 battles/h, about 1 min left (ends ~02:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 20 17.6, last 20 17.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 10 | 0 | 82.68 | - | - | - | 17.4 |
| aa | 7 | 0 | 84.65 | +1.97 (1 robots) | - | - | 16.9 |
| ln | 3 | 0 | 85.29 | +1.80 (1 robots) | - | - | 19.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +1.97 pts over 1 robots; 1% band ±4.07 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 20 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | waiting | 3 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 52 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:19:27 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
02:19:27 start prep
02:19:30 progress pushed to origin claude/pc-lines-zk-progress (every 15 min)
02:21:14 prep exit=0 in 106 s
02:21:14 start livematch
02:21:14 watching livematch: 3 stop rule(s)
02:21:28 progress livematch: 3/248 (1%) battles, 767/h, ETA 19 min, 0 failed, skips 0.0/battle (last 100)
02:35:02 livematch exit=0 in 828 s
02:35:02 start scan
02:35:02 watching scan: 4 stop rule(s)
```
