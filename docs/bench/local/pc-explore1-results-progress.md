# Queue pc-explore1: progress

Updated 2026-12-12 14:33:56 PC time (14:33 UTC), runner pid 148728.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 9 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 874 battles/h, about 0 min left (ends ~12:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.5, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.08 | - | - | - | 12.1 |
| bb | 62 | 0 | 83.54 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.46 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 643 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 630 h before this step started: check it is not stale

### scan

**2879 of 2880 battles** (100%), 0 failed. Running 1.9 h, 762 battles/h, about 0 min left (ends ~14:34 PC time). Last battle 2 min ago.
Skipped turns a battle: 11.1 overall, first 100 12.8, last 100 11.1; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 719 | 0 | 81.21 | - | - | - | 11.2 |
| aa | 720 | 0 | 81.23 | +0.01 (60 robots) | ±0.35 | -0.52 .. +0.55 | 11.0 |
| em | 720 | 0 | 80.67 | -0.55 (60 robots) | ±0.50 | -1.31 .. +0.21 | 11.1 |
| hc | 720 | 0 | 81.36 | +0.14 (60 robots) | ±0.40 | -0.47 .. +0.75 | 11.1 |

APS = mean difference over the robots read x 60 panel robots / 60 pairings.
A/A: aa - c +0.01 pts over 60 robots; 1% band ±0.44 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2879 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.1 a battle over the last 24 (first 24: 14.7) |
| `stall 30m` | halt | ok | last battle 2 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:29:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:29:38 start prep
12:29:41 progress pushed to origin claude/pc-explore1-progress (every 15 min)
12:32:17 prep exit=0 in 158 s
12:32:17 start livematch
12:32:17 watching livematch: 3 stop rule(s)
12:32:40 progress livematch: 7/124 (6%) battles, 1089/h, ETA 6 min, 0 failed, skips 5.1/battle (last 100), bb +0.14
12:40:48 livematch exit=0 in 511 s
12:40:48 start scan
12:40:48 watching scan: 4 stop rule(s)
13:02:56 progress scan: 665/2880 (23%) battles, 1802/h, ETA 1.2 h, 0 failed, skips 10.8/battle (last 100), aa +0.24, em -0.49, hc +0.31
13:33:16 progress scan: 1578/2880 (55%) battles, 1818/h, ETA 43 min, 0 failed, skips 10.9/battle (last 100), aa -0.10, em -0.75, hc +0.04
14:03:37 progress scan: 2491/2880 (86%) battles, 1796/h, ETA 13 min, 0 failed, skips 10.8/battle (last 100), aa +0.23, em -0.72, hc +0.13
14:33:56 progress scan: 2879/2880 (100%) battles, 762/h, ETA 0 min, 0 failed, skips 11.1/battle (last 100), aa +0.01, em -0.55, hc +0.14
```
