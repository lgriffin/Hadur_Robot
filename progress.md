# Queue pc-inc-lift: progress

Updated 2026-12-29 10:58:39 PC time (10:58 UTC), runner pid 9180.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `scang` pending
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

**118 of 192 battles** (61%), 0 failed. Running 10 min, 679 battles/h, about 7 min left (ends ~11:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.8 overall, first 100 13.7, last 100 13.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 28 | 0 | 67.45 | - | - | - | 13.7 |
| aa | 32 | 0 | 68.20 | +0.75 (1 robots) | - | - | 13.9 |
| l3 | 29 | 0 | 70.51 | +2.66 (1 robots) | - | - | 13.8 |
| l2 | 29 | 0 | 72.67 | +4.82 (1 robots) | - | - | 13.8 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.75 pts over 1 robots; 1% band ±2.14 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 118 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 14.0 a battle over the last 24 (first 24: 14.9) |
| `stall 60m` | halt | ok | last battle 0 min ago |

Stopping now would leave 74 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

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
```
