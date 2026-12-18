# Queue pc-pool-rebuild: progress

Updated 2026-12-18 18:19:19 PC time (18:19 UTC), runner pid 121224.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 868 battles/h, about 0 min left (ends ~11:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.7, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.31 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.36 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.46 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 786 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 773 h before this step started: check it is not stale

### lock

**9293 of 9360 battles** (99%), 0 failed. Running 6.6 h, 1542 battles/h, about 3 min left (ends ~18:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.8 overall, first 100 22.6, last 100 24.5; engine disables 846.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1860 | 0 | 80.15 | - | - | - | 20.7 |
| aa | 1853 | 0 | 80.01 | -0.02 (156 robots) | ±0.03 | -0.06 .. +0.03 | 20.8 |
| pq | 1859 | 0 | 84.05 | +0.51 (156 robots) | ±0.09 | +0.37 .. +0.64 | 37.3 |
| rb | 1862 | 0 | 79.94 | -0.02 (156 robots) | ±0.05 | -0.09 .. +0.06 | 21.0 |
| pp | 1859 | 0 | 84.02 | +0.51 (156 robots) | ±0.09 | +0.37 .. +0.64 | 34.4 |

APS = mean difference over the robots read x 156 panel robots / 1217 pairings.
A/A: aa - c -0.14 pts over 156 robots; 1% band ±0.27 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 9293 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24 arms c aa pq rb` | halt | ok | 30.8 a battle over the last 24 (first 24: 21.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 67 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:42:19 start lock
11:42:19 watching lock: 4 stop rule(s)
12:04:50 progress lock: 658/9360 (7%) battles, 1754/h, ETA 5.0 h, 0 failed, skips 27.2/battle (last 100), aa -0.11, pq +0.43, rb -0.07, pp +0.45
12:35:11 progress lock: 1365/9360 (15%) battles, 1394/h, ETA 5.7 h, 0 failed, skips 25.0/battle (last 100), aa -0.08, pq +0.47, rb -0.04, pp +0.48
13:05:33 progress lock: 2105/9360 (22%) battles, 1464/h, ETA 5.0 h, 0 failed, skips 20.6/battle (last 100), aa -0.08, pq +0.49, rb -0.06, pp +0.49
13:35:57 progress lock: 2846/9360 (30%) battles, 1474/h, ETA 4.4 h, 0 failed, skips 25.7/battle (last 100), aa -0.06, pq +0.51, rb -0.05, pp +0.50
14:06:23 progress lock: 3631/9360 (39%) battles, 1558/h, ETA 3.7 h, 0 failed, skips 25.5/battle (last 100), aa -0.03, pq +0.50, rb -0.05, pp +0.49
14:36:41 progress lock: 4374/9360 (47%) battles, 1476/h, ETA 3.4 h, 0 failed, skips 26.2/battle (last 100), aa -0.03, pq +0.51, rb -0.05, pp +0.50
15:06:52 progress lock: 5086/9360 (54%) battles, 1416/h, ETA 3.0 h, 0 failed, skips 29.1/battle (last 100), aa -0.02, pq +0.51, rb -0.05, pp +0.50
15:36:59 progress lock: 5905/9360 (63%) battles, 1632/h, ETA 2.1 h, 0 failed, skips 24.5/battle (last 100), aa -0.02, pq +0.50, rb -0.05, pp +0.49
16:07:08 progress lock: 6650/9360 (71%) battles, 1482/h, ETA 1.8 h, 0 failed, skips 25.3/battle (last 100), aa -0.01, pq +0.50, rb -0.04, pp +0.50
16:37:24 progress lock: 7101/9360 (76%) battles, 898/h, ETA 2.5 h, 0 failed, skips 29.4/battle (last 100), aa -0.01, pq +0.51, rb -0.03, pp +0.50
17:07:41 progress lock: 7696/9360 (82%) battles, 1178/h, ETA 1.4 h, 0 failed, skips 23.4/battle (last 100), aa -0.02, pq +0.51, rb -0.02, pp +0.50
17:37:57 progress lock: 8229/9360 (88%) battles, 1062/h, ETA 1.1 h, 0 failed, skips 22.5/battle (last 100), aa -0.02, pq +0.51, rb -0.03, pp +0.50
18:08:13 progress lock: 9006/9360 (96%) battles, 1550/h, ETA 14 min, 0 failed, skips 30.1/battle (last 100), aa -0.02, pq +0.51, rb -0.02, pp +0.50
```
