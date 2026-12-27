# Queue pc-nv21: progress

Updated 2026-12-27 20:35:52 PC time (20:35 UTC), runner pid 29360.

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

**119 of 128 battles** (93%), 0 failed. Running 25 min, 282 battles/h, about 2 min left (ends ~20:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.2 overall, first 100 16.1, last 100 16.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 30 | 0 | 34.92 | - | - | - | 15.0 |
| aa | 29 | 0 | 36.01 | +1.09 (2 robots) | ±1.46 | -1.15 .. +3.33 | 15.4 |
| fr | 28 | 0 | 56.21 | +20.76 (2 robots) | ±7.37 | +9.48 .. +32.05 | 19.4 |
| rs | 32 | 0 | 32.54 | -2.92 (2 robots) | ±0.43 | -3.58 .. -2.25 | 15.2 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +1.09 pts over 2 robots; 1% band ±2.15 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 119 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 16.5 a battle over the last 24 (first 24: 15.8) |
| `stall 60m` | halt | ok | last battle 0 min ago |

Stopping now would leave 9 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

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
20:24:47 progress scan: 71/128 (55%) battles, 299/h, ETA 11 min, 0 failed, skips 15.8/battle (last 100), aa +1.04, fr +23.21, rs -0.26
```
