# Queue pc-aps-check10: progress

Updated 2027-01-01 18:54:02 PC time (18:54 UTC), runner pid 32164.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 7 min
- `census` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 7 min, 1041 battles/h, about 0 min left (ends ~08:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.7, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.59 | - | - | - | 12.3 |
| bb | 62 | 0 | 84.21 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1119 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1106 h before this step started: check it is not stale

### census

**7109 of 7314 battles** (97%), 0 failed. Running 10.5 h, 640 battles/h, about 19 min left (ends ~19:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 43.2 overall, first 100 42.2, last 100 44.5; engine disables 3046.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2367 | 0 | 95.55 | - | - | - | 43.7 |
| aa | 2370 | 0 | 95.55 | +0.01 (1218 robots) | ±0.11 | -0.16 .. +0.17 | 43.3 |
| m | 2372 | 0 | 95.69 | +0.14 (1218 robots) | ±0.16 | -0.11 .. +0.39 | 42.7 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.01 pts over 1218 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7109 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 37.5 a battle over the last 400 (first 400: 46.1) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 37.5 a battle over the last 400 (first 400: 46.1), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.01 pts over 1218 robots, stop band ±0.28 |

Stopping now would leave 205 battles unrun (about 19 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:47:17 progress census: 2509/7314 (34%) battles, 652/h, ETA 7.4 h, 0 failed, skips 37.5/battle (last 100), aa -0.03, m +0.19
12:17:35 progress census: 2848/7314 (39%) battles, 670/h, ETA 6.7 h, 0 failed, skips 33.7/battle (last 100), aa +0.00, m +0.12
12:47:58 progress census: 3179/7314 (43%) battles, 660/h, ETA 6.3 h, 0 failed, skips 31.5/battle (last 100), aa -0.03, m +0.19
13:18:11 progress census: 3518/7314 (48%) battles, 678/h, ETA 5.6 h, 0 failed, skips 29.1/battle (last 100), aa -0.05, m +0.23
13:48:28 progress census: 3856/7314 (53%) battles, 662/h, ETA 5.2 h, 0 failed, skips 36.5/battle (last 100), aa -0.05, m +0.16
14:18:41 progress census: 4159/7314 (57%) battles, 598/h, ETA 5.3 h, 0 failed, skips 52.6/battle (last 100), aa -0.04, m +0.16
14:48:54 progress census: 4477/7314 (61%) battles, 634/h, ETA 4.5 h, 0 failed, skips 70.3/battle (last 100), aa -0.06, m +0.20
15:19:14 progress census: 4794/7314 (66%) battles, 628/h, ETA 4.0 h, 0 failed, skips 58.5/battle (last 100), aa -0.06, m +0.16
15:49:17 progress census: 5093/7314 (70%) battles, 596/h, ETA 3.7 h, 0 failed, skips 63.0/battle (last 100), aa -0.04, m +0.13
16:19:28 progress census: 5410/7314 (74%) battles, 634/h, ETA 3.0 h, 0 failed, skips 57.4/battle (last 100), aa -0.05, m +0.11
16:49:43 progress census: 5741/7314 (78%) battles, 656/h, ETA 2.4 h, 0 failed, skips 32.6/battle (last 100), aa -0.05, m +0.12
17:20:01 progress census: 6091/7314 (83%) battles, 694/h, ETA 1.8 h, 0 failed, skips 45.4/battle (last 100), aa -0.02, m +0.14
17:50:19 progress census: 6402/7314 (88%) battles, 618/h, ETA 1.5 h, 0 failed, skips 36.8/battle (last 100), aa +0.01, m +0.16
18:20:40 progress census: 6748/7314 (92%) battles, 670/h, ETA 51 min, 0 failed, skips 43.0/battle (last 100), aa +0.01, m +0.14
18:51:11 progress census: 7077/7314 (97%) battles, 644/h, ETA 22 min, 0 failed, skips 38.0/battle (last 100), aa +0.00, m +0.14
```
