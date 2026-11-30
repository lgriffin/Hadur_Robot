# Queue pc-aps-check: progress

Updated 2026-11-30 00:40:38 PC time (00:40 UTC), runner pid 45516.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 948 battles/h, about 0 min left (ends ~17:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.1, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.39 | - | - | - | 10.2 |
| bb | 62 | 0 | 83.98 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 336 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 323 h before this step started: check it is not stale

### census

**7154 of 7272 battles** (98%), 0 failed. Running 7.2 h, 864 battles/h, about 8 min left (ends ~00:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 40.0 overall, first 100 37.7, last 100 35.9; engine disables 3075.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2386 | 0 | 93.93 | - | - | - | 40.8 |
| aa | 2385 | 0 | 93.99 | +0.06 (1210 robots) | ±0.13 | -0.14 .. +0.27 | 39.2 |
| m | 2383 | 0 | 94.21 | +0.25 (1210 robots) | ±0.12 | +0.06 .. +0.44 | 39.9 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.06 pts over 1210 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7154 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 40.3 a battle over the last 200 (first 200: 35.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.06 pts over 1210 robots, stop band ±0.28 |

Stopping now would leave 118 battles unrun (about 8 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:30:21 watching census: 5 stop rule(s)
17:53:07 progress census: 522/7272 (7%) battles, 1376/h, ETA 4.9 h, 0 failed, skips 36.6/battle (last 100), aa +0.21, m +0.31
18:23:25 progress census: 1134/7272 (16%) battles, 1214/h, ETA 5.1 h, 0 failed, skips 41.0/battle (last 100), aa +0.37, m +0.47
18:53:53 progress census: 1719/7272 (24%) battles, 1154/h, ETA 4.8 h, 0 failed, skips 39.0/battle (last 100), aa +0.25, m +0.35
19:24:06 progress census: 2274/7272 (31%) battles, 1108/h, ETA 4.5 h, 0 failed, skips 46.7/battle (last 100), aa +0.26, m +0.27
19:54:30 progress census: 2813/7272 (39%) battles, 1050/h, ETA 4.2 h, 0 failed, skips 46.1/battle (last 100), aa +0.24, m +0.40
20:24:46 progress census: 3310/7272 (46%) battles, 990/h, ETA 4.0 h, 0 failed, skips 32.8/battle (last 100), aa +0.29, m +0.32
20:54:59 progress census: 3806/7272 (52%) battles, 992/h, ETA 3.5 h, 0 failed, skips 41.1/battle (last 100), aa +0.22, m +0.31
21:25:21 progress census: 4294/7272 (59%) battles, 972/h, ETA 3.1 h, 0 failed, skips 39.6/battle (last 100), aa +0.18, m +0.27
21:55:37 progress census: 4775/7272 (66%) battles, 960/h, ETA 2.6 h, 0 failed, skips 40.6/battle (last 100), aa +0.16, m +0.28
22:25:52 progress census: 5206/7272 (72%) battles, 840/h, ETA 2.5 h, 0 failed, skips 43.4/battle (last 100), aa +0.12, m +0.33
22:56:00 progress census: 5633/7272 (77%) battles, 854/h, ETA 1.9 h, 0 failed, skips 37.1/battle (last 100), aa +0.11, m +0.34
23:26:07 progress census: 6072/7272 (83%) battles, 876/h, ETA 1.4 h, 0 failed, skips 40.2/battle (last 100), aa +0.07, m +0.33
23:56:21 progress census: 6515/7272 (90%) battles, 880/h, ETA 52 min, 0 failed, skips 40.0/battle (last 100), aa +0.08, m +0.29
00:26:37 progress census: 6963/7272 (96%) battles, 896/h, ETA 21 min, 0 failed, skips 45.5/battle (last 100), aa +0.07, m +0.26
```
