# Queue pc-plan-pad: progress

Updated 2026-12-10 08:47:19 PC time (08:47 UTC), runner pid 129984.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 914 battles/h, about 0 min left (ends ~08:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 4.9, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.31 | - | - | - | 9.6 |
| bb | 62 | 0 | 84.41 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 590 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 577 h before this step started: check it is not stale

### scan

**1348 of 1728 battles** (78%), 0 failed. Running 33 min, 2354 battles/h, about 10 min left (ends ~08:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.1 overall, first 100 14.3, last 100 10.8; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 224 | 0 | 86.06 | - | - | - | 12.1 |
| aa | 225 | 0 | 85.44 | -0.62 (24 robots) | ±1.09 | -2.28 .. +1.05 | 12.1 |
| pla | 225 | 0 | 85.82 | +0.08 (24 robots) | ±0.59 | -0.82 .. +0.99 | 12.2 |
| pp3 | 224 | 0 | 84.78 | -0.96 (24 robots) | ±0.70 | -2.03 .. +0.11 | 12.0 |
| pp6 | 226 | 0 | 83.96 | -1.78 (24 robots) | ±0.85 | -3.08 .. -0.47 | 12.2 |
| pp12 | 224 | 0 | 82.75 | -2.98 (24 robots) | ±1.81 | -5.76 .. -0.21 | 11.9 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.62 pts over 24 robots; 1% band ±0.78 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1348 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 11.9 a battle over the last 200 (first 200: 12.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 380 battles unrun (about 10 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:01:44 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:01:44 start prep
08:01:47 progress pushed to origin claude/pc-plan-pad-progress (every 15 min)
08:06:27 prep exit=0 in 283 s
08:06:27 start livematch
08:06:27 watching livematch: 3 stop rule(s)
08:06:47 progress livematch: 3/124 (2%) battles, 562/h, ETA 13 min, 0 failed, skips 4.7/battle (last 100)
08:14:36 livematch exit=0 in 488 s
08:14:36 start scan
08:14:36 watching scan: 4 stop rule(s)
08:37:11 progress scan: 1089/1728 (63%) battles, 2893/h, ETA 13 min, 0 failed, skips 10.9/battle (last 100), aa -0.75, pla -0.07, pp3 -0.98, pp6 -1.78, pp12 -2.97
```
