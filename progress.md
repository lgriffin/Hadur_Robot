# Queue pc-plan-pad: progress

Updated 2026-12-10 08:32:07 PC time (08:32 UTC), runner pid 129984.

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

**912 of 1728 battles** (53%), 0 failed. Running 18 min, 3124 battles/h, about 16 min left (ends ~08:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.6 overall, first 100 14.3, last 100 11.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 154 | 0 | 86.15 | - | - | - | 12.6 |
| aa | 153 | 0 | 85.94 | -0.68 (23 robots) | ±1.49 | -2.96 .. +1.59 | 12.6 |
| pla | 152 | 0 | 85.67 | +0.31 (23 robots) | ±0.70 | -0.76 .. +1.38 | 12.8 |
| pp3 | 151 | 0 | 84.69 | -0.85 (23 robots) | ±0.89 | -2.22 .. +0.51 | 12.6 |
| pp6 | 150 | 0 | 84.77 | -1.51 (23 robots) | ±0.79 | -2.71 .. -0.30 | 12.7 |
| pp12 | 152 | 0 | 83.11 | -1.96 (23 robots) | ±1.47 | -4.21 .. +0.30 | 12.5 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.68 pts over 23 robots; 1% band ±0.94 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 912 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 154 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 816 battles unrun (about 16 min); every battle already fought is kept and a rerun resumes from it.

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
```
