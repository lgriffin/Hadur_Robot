# Queue pc-aps-check: progress

Updated 2026-11-29 20:52:58 PC time (20:52 UTC), runner pid 45516.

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

**3772 of 7272 battles** (52%), 0 failed. Running 3.4 h, 980 battles/h, about 3.6 h left (ends ~00:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.5 overall, first 100 37.7, last 100 42.9; engine disables 1576.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1257 | 0 | 93.79 | - | - | - | 40.3 |
| aa | 1258 | 0 | 94.01 | +0.22 (946 robots) | ±0.22 | -0.12 .. +0.55 | 38.8 |
| m | 1257 | 0 | 94.21 | +0.32 (945 robots) | ±0.17 | +0.06 .. +0.58 | 39.5 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.22 pts over 946 robots; 1% band ±0.33 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3772 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 39.8 a battle over the last 200 (first 200: 35.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.22 pts over 946 robots, stop band ±0.38 |

Stopping now would leave 3500 battles unrun (about 3.6 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:20:48 start prep
17:20:51 progress pushed to origin claude/pc-aps-check-progress (every 15 min)
17:22:30 prep exit=0 in 102 s
17:22:30 start livematch
17:22:30 watching livematch: 3 stop rule(s)
17:22:49 progress livematch: 2/124 (2%) battles, 397/h, ETA 18 min, 0 failed, skips 1.0/battle (last 100)
17:30:21 livematch exit=0 in 470 s
17:30:21 start census
17:30:21 watching census: 5 stop rule(s)
17:53:07 progress census: 522/7272 (7%) battles, 1376/h, ETA 4.9 h, 0 failed, skips 36.6/battle (last 100), aa +0.21, m +0.31
18:23:25 progress census: 1134/7272 (16%) battles, 1214/h, ETA 5.1 h, 0 failed, skips 41.0/battle (last 100), aa +0.37, m +0.47
18:53:53 progress census: 1719/7272 (24%) battles, 1154/h, ETA 4.8 h, 0 failed, skips 39.0/battle (last 100), aa +0.25, m +0.35
19:24:06 progress census: 2274/7272 (31%) battles, 1108/h, ETA 4.5 h, 0 failed, skips 46.7/battle (last 100), aa +0.26, m +0.27
19:54:30 progress census: 2813/7272 (39%) battles, 1050/h, ETA 4.2 h, 0 failed, skips 46.1/battle (last 100), aa +0.24, m +0.40
20:24:46 progress census: 3310/7272 (46%) battles, 990/h, ETA 4.0 h, 0 failed, skips 32.8/battle (last 100), aa +0.29, m +0.32
```
