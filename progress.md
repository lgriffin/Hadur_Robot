# Queue pc-aps-check9: progress

Updated 2027-01-01 01:24:06 PC time (01:24 UTC), runner pid 22296.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `read` pending
- `pr` pending
- `own` pending
- `ownread` pending
- `prown` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~17:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.9, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.44 | - | - | - | 12.9 |
| bb | 62 | 0 | 82.97 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1104 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1091 h before this step started: check it is not stale

### census

**7108 of 7314 battles** (97%), 0 failed. Running 7.7 h, 774 battles/h, about 16 min left (ends ~01:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 42.5 overall, first 100 37.3, last 100 39.8; engine disables 3275.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2371 | 0 | 95.56 | - | - | - | 43.9 |
| aa | 2368 | 0 | 95.58 | +0.02 (1217 robots) | ±0.11 | -0.14 .. +0.18 | 42.0 |
| m | 2369 | 0 | 95.27 | -0.30 (1217 robots) | ±0.15 | -0.54 .. -0.06 | 41.7 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.02 pts over 1217 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7108 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 41.9 a battle over the last 400 (first 400: 41.0) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 41.9 a battle over the last 400 (first 400: 41.0), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.02 pts over 1217 robots, stop band ±0.28 |

Stopping now would leave 206 battles unrun (about 16 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:06:34 progress census: 463/7314 (6%) battles, 1217/h, ETA 5.6 h, 0 failed, skips 37.9/battle (last 100), aa +0.24, m -0.21
18:36:53 progress census: 1011/7314 (14%) battles, 1094/h, ETA 5.8 h, 0 failed, skips 46.3/battle (last 100), aa +0.17, m -0.35
19:07:11 progress census: 1506/7314 (21%) battles, 974/h, ETA 6.0 h, 0 failed, skips 48.9/battle (last 100), aa +0.19, m -0.44
19:37:29 progress census: 2017/7314 (28%) battles, 1014/h, ETA 5.2 h, 0 failed, skips 43.1/battle (last 100), aa +0.13, m -0.33
20:07:46 progress census: 2511/7314 (34%) battles, 974/h, ETA 4.9 h, 0 failed, skips 49.3/battle (last 100), aa +0.11, m -0.34
20:38:02 progress census: 2977/7314 (41%) battles, 928/h, ETA 4.7 h, 0 failed, skips 45.9/battle (last 100), aa +0.13, m -0.37
21:08:22 progress census: 3404/7314 (47%) battles, 852/h, ETA 4.6 h, 0 failed, skips 32.0/battle (last 100), aa +0.09, m -0.35
21:38:41 progress census: 3893/7314 (53%) battles, 966/h, ETA 3.5 h, 0 failed, skips 35.1/battle (last 100), aa +0.06, m -0.35
22:09:01 progress census: 4396/7314 (60%) battles, 980/h, ETA 3.0 h, 0 failed, skips 39.4/battle (last 100), aa +0.05, m -0.34
22:39:21 progress census: 4797/7314 (66%) battles, 796/h, ETA 3.2 h, 0 failed, skips 42.4/battle (last 100), aa +0.01, m -0.32
23:09:40 progress census: 5233/7314 (72%) battles, 858/h, ETA 2.4 h, 0 failed, skips 36.6/battle (last 100), aa -0.00, m -0.29
23:39:58 progress census: 5691/7314 (78%) battles, 900/h, ETA 1.8 h, 0 failed, skips 41.5/battle (last 100), aa +0.01, m -0.33
00:10:20 progress census: 6129/7314 (84%) battles, 850/h, ETA 1.4 h, 0 failed, skips 46.9/battle (last 100), aa +0.04, m -0.33
00:40:39 progress census: 6547/7314 (90%) battles, 818/h, ETA 56 min, 0 failed, skips 34.6/battle (last 100), aa +0.04, m -0.33
01:10:58 progress census: 6937/7314 (95%) battles, 754/h, ETA 30 min, 0 failed, skips 38.0/battle (last 100), aa +0.04, m -0.31
```
