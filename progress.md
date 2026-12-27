# Queue pc-nv21: progress

Updated 2026-12-27 20:20:46 PC time (20:20 UTC), runner pid 29360.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 17 min, 902 battles/h, about 0 min left (ends ~20:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.2, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.03 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.68 | +0.32 (31 robots) | ±0.06 | +0.23 .. +0.42 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1010 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 997 h before this step started: check it is not stale

### scan

**40 of 128 battles** (31%), 0 failed. Running 10 min, 235 battles/h, about 22 min left (ends ~20:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.2 overall, first 40 16.2, last 40 16.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 7 | 0 | 36.08 | - | - | - | 14.1 |
| aa | 13 | 0 | 35.75 | -0.33 (2 robots) | ±0.04 | -0.40 .. -0.27 | 16.0 |
| fr | 11 | 0 | 58.03 | +22.18 (2 robots) | ±2.06 | +19.03 .. +25.32 | 19.3 |
| rs | 9 | 0 | 32.60 | -3.25 (2 robots) | ±3.18 | -8.11 .. +1.61 | 14.6 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c -0.33 pts over 2 robots; 1% band ±3.87 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 40 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 16.5 a battle over the last 24 (first 24: 15.8) |
| `stall 60m` | halt | ok | last battle 0 min ago |

Stopping now would leave 88 battles unrun (about 22 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:50:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:50:33 start prep
19:50:36 progress pushed to origin claude/pc-nv21-progress (every 15 min)
19:54:02 prep exit=0 in 209 s
19:54:02 start livematch
19:54:02 watching livematch: 3 stop rule(s)
19:54:35 progress livematch: 11/248 (4%) battles, 1231/h, ETA 12 min, 0 failed, skips 6.4/battle (last 100), bb +0.29
20:10:33 livematch exit=0 in 990 s
20:10:33 start scan
20:10:33 watching scan: 4 stop rule(s)
```
