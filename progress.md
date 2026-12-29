# Queue pc-lines-zy: progress

Updated 2026-12-29 21:22:12 PC time (21:22 UTC), runner pid 55584.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 15 min
- `screen` done, exit 0 in 11 min
- `select` done, exit 0 in 0 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 991 battles/h, about 0 min left (ends ~21:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.7 overall, first 100 7.5, last 100 8.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.29 | - | - | - | 14.3 |
| bb | 124 | 0 | 83.39 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.45 | 3.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1059 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1046 h before this step started: check it is not stale

### screen

**600 of 600 battles** (100%), 0 failed. Running 11 min, 3384 battles/h, about 0 min left (ends ~21:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 38.5 overall, first 100 32.6, last 100 39.4; engine disables 189.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 300 | 0 | 95.03 | - | - | - | 39.7 |
| ln | 300 | 0 | 80.91 | -14.12 (75 robots) | ±3.24 | -19.08 .. -9.17 | 37.2 |

APS = mean difference over the robots read x 75 panel robots / 75 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 600 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 21.3 a battle over the last 24 (first 24: 25.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan

**139 of 288 battles** (48%), 0 failed. Running 2 min, 4048 battles/h, about 2 min left (ends ~21:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.3 overall, first 100 21.6, last 100 20.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 45 | 0 | 80.36 | - | - | - | 21.4 |
| aa | 48 | 0 | 79.54 | -0.08 (4 robots) | ±0.59 | -0.98 .. +0.82 | 21.4 |
| ln | 46 | 0 | 89.61 | +0.95 (4 robots) | ±0.26 | +0.55 .. +1.34 | 21.1 |

APS = mean difference over the robots read x 4 panel robots / 41 pairings.
A/A: aa - c -0.82 pts over 4 robots; 1% band ±1.71 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 139 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 20.3 a battle over the last 24 (first 24: 21.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 149 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:51:54 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:51:54 start prep
20:51:57 progress pushed to origin claude/pc-lines-zy-progress (every 15 min)
20:54:28 prep exit=0 in 153 s
20:54:28 start livematch
20:54:28 watching livematch: 3 stop rule(s)
20:54:55 progress livematch: 8/248 (3%) battles, 1057/h, ETA 14 min, 0 failed, skips 4.8/battle (last 100), bb +0.30
21:09:29 livematch exit=0 in 901 s
21:09:29 start screen
21:09:29 watching screen: 4 stop rule(s)
21:20:08 screen exit=0 in 638 s
21:20:08 start select
21:20:08 select exit=0 in 0 s
21:20:08 start scan
21:20:08 watching scan: 4 stop rule(s)
```
