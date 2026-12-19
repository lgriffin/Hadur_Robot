# Queue pc-aps-check5: progress

Updated 2026-12-19 19:35:13 PC time (19:35 UTC), runner pid 173784.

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

**7100 of 7272 battles** (98%), 0 failed. Running 7.1 h, 896 battles/h, about 12 min left (ends ~19:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.2 overall, first 100 36.0, last 100 37.5; engine disables 2838.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2368 | 0 | 94.34 | - | - | - | 38.9 |
| aa | 2368 | 0 | 94.36 | +0.02 (1211 robots) | ±0.13 | -0.18 .. +0.22 | 38.2 |
| m | 2364 | 0 | 95.25 | +0.90 (1211 robots) | ±0.19 | +0.61 .. +1.19 | 40.4 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.02 pts over 1211 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7100 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 37.3 a battle over the last 200 (first 200: 39.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.02 pts over 1211 robots, stop band ±0.28 |

Stopping now would leave 172 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
18:22:47 progress census: 6018/7272 (83%) battles, 930/h, ETA 1.3 h, 0 failed, skips 41.4/battle (last 100), aa +0.06, m +0.91
18:52:52 progress census: 6471/7272 (89%) battles, 904/h, ETA 53 min, 0 failed, skips 42.3/battle (last 100), aa +0.02, m +0.91
19:23:04 progress census: 6922/7272 (95%) battles, 886/h, ETA 24 min, 0 failed, skips 36.2/battle (last 100), aa +0.02, m +0.89
```
