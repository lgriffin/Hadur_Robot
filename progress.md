# Queue pc-inc-lift: progress

Updated 2026-12-29 11:13:45 PC time (11:13 UTC), runner pid 9180.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 16 min
- `scan` done, exit 0 in 18 min
- `scang` running
- `read` pending
- `readg` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 913 battles/h, about 0 min left (ends ~10:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.4, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.15 | - | - | - | 12.2 |
| bb | 124 | 0 | 83.71 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1049 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1036 h before this step started: check it is not stale

### scan

**192 of 192 battles** (100%), 0 failed. Running 18 min, 652 battles/h, about 0 min left (ends ~11:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 100 13.7, last 100 13.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 67.30 | - | - | - | 13.5 |
| aa | 48 | 0 | 67.79 | +0.49 (1 robots) | - | - | 13.6 |
| l3 | 48 | 0 | 69.37 | +1.82 (1 robots) | - | - | 13.7 |
| l2 | 48 | 0 | 71.84 | +4.29 (1 robots) | - | - | 13.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.49 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 13.0 a battle over the last 24 (first 24: 14.9) |
| `stall 60m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scang

**73 of 144 battles** (51%), 0 failed. Running 8 min, 556 battles/h, about 8 min left (ends ~11:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.8 overall, first 73 15.8, last 73 15.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 77.18 | - | - | - | 16.1 |
| aa | 25 | 0 | 76.44 | -0.74 (1 robots) | - | - | 16.0 |
| l3 | 24 | 0 | 76.78 | -0.02 (1 robots) | - | - | 15.4 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.74 pts over 1 robots; 1% band ±2.36 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 73 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 15.2 a battle over the last 24 (first 24: 16.6) |
| `stall 60m` | halt | ok | last battle 0 min ago |

Stopping now would leave 71 battles unrun (about 8 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:28:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
10:28:26 start prep
10:28:29 progress pushed to origin claude/pc-inc-lift-progress (every 15 min)
10:31:55 prep exit=0 in 209 s
10:31:55 start livematch
10:31:55 watching livematch: 3 stop rule(s)
10:32:28 progress livematch: 11/248 (4%) battles, 1231/h, ETA 12 min, 0 failed, skips 6.8/battle (last 100), bb +0.31
10:48:14 livematch exit=0 in 978 s
10:48:14 start scan
10:48:14 watching scan: 4 stop rule(s)
11:02:41 progress scan: 166/192 (86%) battles, 689/h, ETA 2 min, 0 failed, skips 13.5/battle (last 100), aa +0.57, l3 +2.11, l2 +4.68
11:05:53 scan exit=0 in 1059 s
11:05:53 start scang
11:05:53 watching scang: 4 stop rule(s)
```
