# Queue pc-clinch: progress

Updated 2026-11-29 01:00:40 PC time (01:00 UTC), runner pid 55448.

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

**8350 of 9696 battles** (86%), 0 failed. Running 10.0 h, 760 battles/h, about 1.8 h left (ends ~02:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 40.9 overall, first 100 43.1, last 100 39.2; engine disables 3728.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2087 | 0 | 93.94 | - | - | - | 40.2 |
| aa | 2088 | 0 | 93.93 | -0.02 (1190 robots) | ±0.15 | -0.26 .. +0.21 | 41.4 |
| cb | 2088 | 0 | 93.93 | -0.00 (1190 robots) | ±0.14 | -0.22 .. +0.22 | 41.3 |
| cbe | 2087 | 0 | 94.12 | +0.19 (1190 robots) | ±0.13 | -0.01 .. +0.39 | 40.6 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.02 pts over 1190 robots; 1% band ±0.26 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 8350 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 38.6 a battle over the last 200 (first 200: 41.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.02 pts over 1190 robots, stop band ±0.30 |
| `futility cb,cbe below 0.02 after 30%` | finish | ok | cb -0.00, best case +0.22; cbe +0.19, best case +0.39 APS vs bar +0.02 |

Stopping now would leave 1346 battles unrun (about 1.8 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
00:59:37 progress census: 8338/9696 (86%) battles, 752/h, ETA 1.8 h, 0 failed, skips 40.4/battle (last 100), aa -0.03, cb -0.00, cbe +0.19
```
