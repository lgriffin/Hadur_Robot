# Queue pc-ram25: progress

Updated 2026-12-12 20:37:52 PC time (20:37 UTC), runner pid 151532.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 9 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 865 battles/h, about 0 min left (ends ~20:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.2, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.95 | - | - | - | 13.0 |
| bb | 62 | 0 | 84.05 | +0.31 (31 robots) | ±0.07 | +0.20 .. +0.42 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 651 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 638 h before this step started: check it is not stale

### scan

**355 of 1680 battles** (21%), 0 failed. Running 3 min, 7794 battles/h, about 10 min left (ends ~20:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 100 17.8, last 100 16.5; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 73 | 0 | 82.54 | - | - | - | 17.4 |
| aa | 72 | 0 | 82.24 | -0.30 (14 robots) | ±0.44 | -0.97 .. +0.37 | 17.0 |
| n1 | 69 | 0 | 76.20 | -6.17 (14 robots) | ±2.26 | -9.63 .. -2.72 | 16.8 |
| n2 | 73 | 0 | 76.68 | -5.70 (14 robots) | ±2.15 | -8.99 .. -2.41 | 17.0 |
| n3 | 68 | 0 | 76.89 | -5.49 (14 robots) | ±2.37 | -9.11 .. -1.87 | 16.3 |

APS = mean difference over the robots read x 14 panel robots / 14 pairings.
A/A: aa - c -0.30 pts over 14 robots; 1% band ±1.37 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 355 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.4 a battle over the last 24 (first 24: 21.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1325 battles unrun (about 10 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:22:44 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:22:44 start prep
20:22:47 progress pushed to origin claude/pc-ram25-progress (every 15 min)
20:26:30 prep exit=0 in 226 s
20:26:30 start livematch
20:26:30 watching livematch: 3 stop rule(s)
20:26:46 progress livematch: 2/124 (2%) battles, 476/h, ETA 15 min, 0 failed, skips 0.0/battle (last 100)
20:35:07 livematch exit=0 in 516 s
20:35:07 start scan
20:35:07 watching scan: 4 stop rule(s)
```
