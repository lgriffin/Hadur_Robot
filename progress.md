# Queue pc-aps-check5: progress

Updated 2026-12-19 15:48:30 PC time (15:48 UTC), runner pid 173784.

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

**3676 of 7272 battles** (51%), 0 failed. Running 3.4 h, 994 battles/h, about 3.6 h left (ends ~19:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.4 overall, first 100 36.0, last 100 36.7; engine disables 1456.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1228 | 0 | 94.29 | - | - | - | 39.2 |
| aa | 1226 | 0 | 94.43 | +0.14 (913 robots) | ±0.19 | -0.15 .. +0.42 | 38.7 |
| m | 1222 | 0 | 95.36 | +0.97 (911 robots) | ±0.23 | +0.62 .. +1.33 | 40.2 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.14 pts over 913 robots; 1% band ±0.33 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3676 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 39.7 a battle over the last 200 (first 200: 39.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.14 pts over 913 robots, stop band ±0.39 |

Stopping now would leave 3596 battles unrun (about 3.6 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:16:15 start prep
12:16:18 progress pushed to origin claude/pc-aps-check5-progress (every 15 min)
12:19:09 prep exit=0 in 173 s
12:19:09 start livematch
12:19:09 watching livematch: 3 stop rule(s)
12:19:17 progress livematch: 0/124 (0%) battles, 0 failed
12:27:30 livematch exit=0 in 500 s
12:27:30 start census
12:27:30 watching census: 5 stop rule(s)
12:49:36 progress census: 505/7272 (7%) battles, 1372/h, ETA 4.9 h, 0 failed, skips 34.7/battle (last 100), aa +0.49, m +0.53
13:19:53 progress census: 1061/7272 (15%) battles, 1104/h, ETA 5.6 h, 0 failed, skips 35.6/battle (last 100), aa +0.31, m +0.98
13:50:12 progress census: 1614/7272 (22%) battles, 1094/h, ETA 5.2 h, 0 failed, skips 36.7/battle (last 100), aa +0.40, m +1.06
14:20:32 progress census: 2181/7272 (30%) battles, 1108/h, ETA 4.6 h, 0 failed, skips 34.8/battle (last 100), aa +0.24, m +1.01
14:50:52 progress census: 2719/7272 (37%) battles, 1070/h, ETA 4.3 h, 0 failed, skips 42.1/battle (last 100), aa +0.27, m +1.00
15:21:13 progress census: 3223/7272 (44%) battles, 994/h, ETA 4.1 h, 0 failed, skips 40.9/battle (last 100), aa +0.16, m +1.03
```
