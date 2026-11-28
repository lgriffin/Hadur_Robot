# Queue pc-clinch: progress

Updated 2026-11-28 22:41:51 PC time (22:41 UTC), runner pid 55448.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 925 battles/h, about 0 min left (ends ~15:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.3, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.91 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.54 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 309 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 296 h before this step started: check it is not stale

### census

**6593 of 9696 battles** (68%), 0 failed. Running 7.7 h, 836 battles/h, about 3.7 h left (ends ~02:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 40.8 overall, first 100 43.1, last 100 44.8; engine disables 2926.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1646 | 0 | 93.90 | - | - | - | 40.2 |
| aa | 1650 | 0 | 93.90 | +0.01 (1088 robots) | ±0.18 | -0.26 .. +0.28 | 41.6 |
| cb | 1649 | 0 | 93.95 | +0.07 (1088 robots) | ±0.16 | -0.17 .. +0.31 | 40.9 |
| cbe | 1648 | 0 | 94.11 | +0.23 (1088 robots) | ±0.15 | -0.01 .. +0.46 | 40.7 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.01 pts over 1088 robots; 1% band ±0.29 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 6593 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 42.7 a battle over the last 200 (first 200: 41.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.01 pts over 1088 robots, stop band ±0.33 |
| `futility cb,cbe below 0.02 after 30%` | finish | ok | cb +0.07, best case +0.31; cbe +0.23, best case +0.46 APS vs bar +0.02 |

Stopping now would leave 3103 battles unrun (about 3.7 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:24:55 progress census: 499/9696 (5%) battles, 1323/h, ETA 7.0 h, 0 failed, skips 44.8/battle (last 100), aa -0.13, cb -0.03, cbe +0.30
15:55:12 progress census: 1058/9696 (11%) battles, 1116/h, ETA 7.7 h, 0 failed, skips 37.2/battle (last 100), aa +0.06, cb +0.24, cbe +0.31
16:25:31 progress census: 1516/9696 (16%) battles, 900/h, ETA 9.1 h, 0 failed, skips 45.0/battle (last 100), aa +0.03, cb +0.08, cbe +0.09
16:55:48 progress census: 1899/9696 (20%) battles, 742/h, ETA 10.5 h, 0 failed, skips 37.5/battle (last 100), aa +0.01, cb +0.09, cbe +0.22
17:26:08 progress census: 2350/9696 (24%) battles, 892/h, ETA 8.2 h, 0 failed, skips 35.1/battle (last 100), aa +0.03, cb +0.08, cbe +0.16
17:56:27 progress census: 2787/9696 (29%) battles, 860/h, ETA 8.0 h, 0 failed, skips 35.4/battle (last 100), aa -0.03, cb +0.12, cbe +0.19
18:27:01 progress census: 3187/9696 (33%) battles, 774/h, ETA 8.4 h, 0 failed, skips 44.1/battle (last 100), aa -0.02, cb +0.08, cbe +0.17
18:57:08 progress census: 3567/9696 (37%) battles, 756/h, ETA 8.1 h, 0 failed, skips 38.6/battle (last 100), aa +0.01, cb +0.03, cbe +0.13
19:27:26 progress census: 3951/9696 (41%) battles, 756/h, ETA 7.6 h, 0 failed, skips 40.4/battle (last 100), aa -0.04, cb -0.01, cbe +0.18
19:57:37 progress census: 4359/9696 (45%) battles, 804/h, ETA 6.6 h, 0 failed, skips 35.6/battle (last 100), aa -0.07, cb -0.01, cbe +0.21
20:27:53 progress census: 4760/9696 (49%) battles, 792/h, ETA 6.2 h, 0 failed, skips 40.8/battle (last 100), aa -0.02, cb -0.01, cbe +0.21
20:58:06 progress census: 5163/9696 (53%) battles, 784/h, ETA 5.8 h, 0 failed, skips 35.0/battle (last 100), aa -0.03, cb +0.02, cbe +0.23
21:28:19 progress census: 5560/9696 (57%) battles, 788/h, ETA 5.2 h, 0 failed, skips 46.8/battle (last 100), aa +0.00, cb +0.03, cbe +0.25
21:58:27 progress census: 5961/9696 (61%) battles, 790/h, ETA 4.7 h, 0 failed, skips 33.3/battle (last 100), aa +0.02, cb +0.04, cbe +0.26
22:28:40 progress census: 6397/9696 (66%) battles, 868/h, ETA 3.8 h, 0 failed, skips 46.0/battle (last 100), aa +0.02, cb +0.06, cbe +0.25
```
