# Queue pc-simplelock: progress

Updated 2026-12-03 04:57:03 PC time (04:57 UTC), runner pid 56952.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 896 battles/h, about 0 min left (ends ~22:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.2, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.65 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.06 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 413 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 400 h before this step started: check it is not stale

### census

**6399 of 7272 battles** (88%), 0 failed. Running 6.1 h, 904 battles/h, about 58 min left (ends ~05:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 36.2 overall, first 100 36.1, last 100 32.4; engine disables 2327.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2130 | 0 | 93.91 | - | - | - | 37.2 |
| aa | 2134 | 0 | 93.90 | -0.01 (1192 robots) | ±0.16 | -0.25 .. +0.23 | 35.8 |
| sk | 2135 | 0 | 93.81 | -0.10 (1192 robots) | ±0.14 | -0.32 .. +0.12 | 35.7 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.01 pts over 1192 robots; 1% band ±0.25 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 6399 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 34.3 a battle over the last 200 (first 200: 35.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.01 pts over 1192 robots, stop band ±0.29 |
| `futility sk below 0.02 after 30%` | finish | ok | sk -0.10, best case +0.12 APS vs bar +0.02 |

Stopping now would leave 873 battles unrun (about 58 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:48:12 livematch exit=0 in 498 s
22:48:12 start census
22:48:12 watching census: 6 stop rule(s)
23:11:07 progress census: 482/7272 (7%) battles, 1263/h, ETA 5.4 h, 0 failed, skips 39.0/battle (last 100), aa +0.22, sk -0.27
23:41:26 progress census: 1102/7272 (15%) battles, 1216/h, ETA 5.1 h, 0 failed, skips 27.1/battle (last 100), aa +0.14, sk -0.27
00:11:44 progress census: 1702/7272 (23%) battles, 1174/h, ETA 4.7 h, 0 failed, skips 31.2/battle (last 100), aa -0.00, sk -0.22
00:42:06 progress census: 2262/7272 (31%) battles, 1108/h, ETA 4.5 h, 0 failed, skips 34.4/battle (last 100), aa +0.00, sk -0.24
01:12:28 progress census: 2787/7272 (38%) battles, 1040/h, ETA 4.3 h, 0 failed, skips 42.5/battle (last 100), aa +0.04, sk -0.25
01:42:47 progress census: 3278/7272 (45%) battles, 978/h, ETA 4.1 h, 0 failed, skips 44.5/battle (last 100), aa -0.00, sk -0.22
02:13:02 progress census: 3778/7272 (52%) battles, 1000/h, ETA 3.5 h, 0 failed, skips 36.0/battle (last 100), aa +0.00, sk -0.16
02:43:14 progress census: 4277/7272 (59%) battles, 998/h, ETA 3.0 h, 0 failed, skips 33.9/battle (last 100), aa +0.00, sk -0.15
03:13:26 progress census: 4771/7272 (66%) battles, 970/h, ETA 2.6 h, 0 failed, skips 38.5/battle (last 100), aa +0.02, sk -0.12
03:43:37 progress census: 5228/7272 (72%) battles, 902/h, ETA 2.3 h, 0 failed, skips 39.1/battle (last 100), aa +0.02, sk -0.13
04:13:47 progress census: 5726/7272 (79%) battles, 994/h, ETA 1.6 h, 0 failed, skips 41.5/battle (last 100), aa +0.00, sk -0.11
04:43:57 progress census: 6186/7272 (85%) battles, 910/h, ETA 1.2 h, 0 failed, skips 28.9/battle (last 100), aa -0.01, sk -0.11
```
