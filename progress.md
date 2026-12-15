# Queue pc-aps-check4: progress

Updated 2026-12-15 00:39:33 PC time (00:39 UTC), runner pid 148820.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 908 battles/h, about 0 min left (ends ~16:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.5, last 100 6.5; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.11 | - | - | - | 11.9 |
| bb | 62 | 0 | 84.32 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.47 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 694 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 681 h before this step started: check it is not stale

### census

**7129 of 7272 battles** (98%), 0 failed. Running 8.4 h, 680 battles/h, about 13 min left (ends ~00:51 PC time). Last battle -0 min ago.
Skipped turns a battle: 38.3 overall, first 100 35.5, last 100 38.8; engine disables 2929.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2378 | 0 | 94.49 | - | - | - | 39.4 |
| aa | 2374 | 0 | 94.44 | -0.05 (1212 robots) | ±0.14 | -0.26 .. +0.16 | 38.2 |
| m | 2377 | 0 | 94.54 | +0.07 (1212 robots) | ±0.13 | -0.13 .. +0.27 | 37.4 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.05 pts over 1212 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7129 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 37.7 a battle over the last 200 (first 200: 35.1) |
| `stall 30m` | halt | ok | last battle -0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.05 pts over 1212 robots, stop band ±0.28 |

Stopping now would leave 143 battles unrun (about 13 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:06:20 progress census: 960/7272 (13%) battles, 1018/h, ETA 6.2 h, 0 failed, skips 38.2/battle (last 100), aa +0.01, m +0.13
17:36:28 progress census: 1457/7272 (20%) battles, 990/h, ETA 5.9 h, 0 failed, skips 41.2/battle (last 100), aa +0.01, m +0.07
18:06:50 progress census: 1915/7272 (26%) battles, 892/h, ETA 6.0 h, 0 failed, skips 47.8/battle (last 100), aa -0.01, m +0.19
18:37:10 progress census: 2394/7272 (33%) battles, 944/h, ETA 5.2 h, 0 failed, skips 42.5/battle (last 100), aa -0.01, m +0.16
19:07:34 progress census: 2804/7272 (39%) battles, 808/h, ETA 5.5 h, 0 failed, skips 41.4/battle (last 100), aa -0.11, m +0.11
19:37:47 progress census: 3238/7272 (45%) battles, 868/h, ETA 4.6 h, 0 failed, skips 43.9/battle (last 100), aa -0.09, m +0.13
20:08:12 progress census: 3669/7272 (50%) battles, 854/h, ETA 4.2 h, 0 failed, skips 38.9/battle (last 100), aa -0.02, m +0.07
20:38:36 progress census: 4121/7272 (57%) battles, 902/h, ETA 3.5 h, 0 failed, skips 35.3/battle (last 100), aa -0.04, m +0.09
21:08:50 progress census: 4510/7272 (62%) battles, 776/h, ETA 3.6 h, 0 failed, skips 45.8/battle (last 100), aa -0.05, m +0.08
21:39:01 progress census: 4887/7272 (67%) battles, 752/h, ETA 3.2 h, 0 failed, skips 44.7/battle (last 100), aa -0.02, m +0.09
22:09:17 progress census: 5295/7272 (73%) battles, 816/h, ETA 2.4 h, 0 failed, skips 30.0/battle (last 100), aa -0.04, m +0.06
22:39:32 progress census: 5672/7272 (78%) battles, 748/h, ETA 2.1 h, 0 failed, skips 43.4/battle (last 100), aa -0.03, m +0.06
23:09:48 progress census: 6069/7272 (83%) battles, 786/h, ETA 1.5 h, 0 failed, skips 40.4/battle (last 100), aa -0.00, m +0.06
23:40:20 progress census: 6441/7272 (89%) battles, 742/h, ETA 1.1 h, 0 failed, skips 38.7/battle (last 100), aa -0.03, m +0.05
00:10:10 progress census: 6795/7272 (93%) battles, 712/h, ETA 40 min, 0 failed, skips 41.5/battle (last 100), aa -0.04, m +0.07
```
