# Queue pc-aps-check5: progress

Updated 2026-12-19 18:04:36 PC time (18:04 UTC), runner pid 173784.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~12:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 5.8, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.28 | - | - | - | 11.2 |
| bb | 62 | 0 | 83.80 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 811 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 798 h before this step started: check it is not stale

### census

**5739 of 7272 battles** (79%), 0 failed. Running 5.6 h, 960 battles/h, about 1.6 h left (ends ~19:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.4 overall, first 100 36.0, last 100 30.6; engine disables 2291.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1913 | 0 | 94.35 | - | - | - | 39.0 |
| aa | 1914 | 0 | 94.40 | +0.06 (1146 robots) | ±0.15 | -0.17 .. +0.28 | 38.3 |
| m | 1912 | 0 | 95.29 | +0.92 (1145 robots) | ±0.21 | +0.60 .. +1.23 | 41.0 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.06 pts over 1146 robots; 1% band ±0.27 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 5739 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 34.4 a battle over the last 200 (first 200: 39.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.06 pts over 1146 robots, stop band ±0.31 |

Stopping now would leave 1533 battles unrun (about 1.6 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:19:17 progress livematch: 0/124 (0%) battles, 0 failed
12:27:30 livematch exit=0 in 500 s
12:27:30 start census
12:27:30 watching census: 5 stop rule(s)
12:49:36 progress census: 505/7272 (7%) battles, 1372/h, ETA 4.9 h, 0 failed, skips 34.7/battle (last 100), aa +0.49, m +0.53
13:19:53 progress census: 1061/7272 (15%) battles, 1104/h, ETA 5.6 h, 0 failed, skips 35.6/battle (last 100), aa +0.31, m +0.98
13:50:12 progress census: 1614/7272 (22%) battles, 1094/h, ETA 5.2 h, 0 failed, skips 36.7/battle (last 100), aa +0.40, m +1.06
14:20:32 progress census: 2181/7272 (30%) battles, 1108/h, ETA 4.6 h, 0 failed, skips 34.8/battle (last 100), aa +0.24, m +1.01
14:50:52 progress census: 2719/7272 (37%) battles, 1070/h, ETA 4.3 h, 0 failed, skips 42.1/battle (last 100), aa +0.27, m +1.00
15:21:13 progress census: 3223/7272 (44%) battles, 994/h, ETA 4.1 h, 0 failed, skips 40.9/battle (last 100), aa +0.16, m +1.03
15:51:33 progress census: 3725/7272 (51%) battles, 1000/h, ETA 3.5 h, 0 failed, skips 35.2/battle (last 100), aa +0.15, m +0.97
16:21:52 progress census: 4173/7272 (57%) battles, 890/h, ETA 3.5 h, 0 failed, skips 40.7/battle (last 100), aa +0.20, m +0.96
16:52:06 progress census: 4629/7272 (64%) battles, 900/h, ETA 2.9 h, 0 failed, skips 39.0/battle (last 100), aa +0.12, m +0.97
17:22:18 progress census: 5070/7272 (70%) battles, 866/h, ETA 2.5 h, 0 failed, skips 42.2/battle (last 100), aa +0.07, m +0.96
17:52:30 progress census: 5544/7272 (76%) battles, 948/h, ETA 1.8 h, 0 failed, skips 38.2/battle (last 100), aa +0.05, m +0.91
```
