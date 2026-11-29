# Queue pc-clinch: progress

Updated 2026-11-29 00:30:25 PC time (00:30 UTC), runner pid 55448.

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

**7970 of 9696 battles** (82%), 0 failed. Running 9.5 h, 746 battles/h, about 2.3 h left (ends ~02:49 PC time). Last battle -0 min ago.
Skipped turns a battle: 40.9 overall, first 100 43.1, last 100 33.8; engine disables 3570.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1993 | 0 | 93.96 | - | - | - | 40.4 |
| aa | 1992 | 0 | 93.95 | -0.01 (1168 robots) | ±0.16 | -0.26 .. +0.23 | 41.4 |
| cb | 1993 | 0 | 93.96 | -0.00 (1168 robots) | ±0.15 | -0.23 .. +0.23 | 41.2 |
| cbe | 1992 | 0 | 94.14 | +0.18 (1168 robots) | ±0.14 | -0.03 .. +0.39 | 40.8 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.01 pts over 1168 robots; 1% band ±0.26 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7970 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 39.5 a battle over the last 200 (first 200: 41.4) |
| `stall 30m` | halt | ok | last battle -0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.01 pts over 1168 robots, stop band ±0.30 |
| `futility cb,cbe below 0.02 after 30%` | finish | ok | cb -0.00, best case +0.23; cbe +0.18, best case +0.39 APS vs bar +0.02 |

Stopping now would leave 1726 battles unrun (about 2.3 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
22:58:50 progress census: 6808/9696 (70%) battles, 812/h, ETA 3.6 h, 0 failed, skips 40.2/battle (last 100), aa -0.01, cb +0.06, cbe +0.22
23:28:59 progress census: 7188/9696 (74%) battles, 746/h, ETA 3.4 h, 0 failed, skips 39.6/battle (last 100), aa -0.02, cb +0.07, cbe +0.24
23:59:13 progress census: 7580/9696 (78%) battles, 772/h, ETA 2.7 h, 0 failed, skips 40.9/battle (last 100), aa -0.03, cb +0.04, cbe +0.23
00:29:22 progress census: 7957/9696 (82%) battles, 752/h, ETA 2.3 h, 0 failed, skips 34.2/battle (last 100), aa -0.01, cb -0.00, cbe +0.18
```
