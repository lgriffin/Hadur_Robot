# Queue pc-range-read: progress

Updated 2026-12-14 04:18:57 PC time (04:18 UTC), runner pid 105476.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `scan` done, exit 0 in 5.5 h
- `read` running
- `pr` pending
- `clean` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 966 battles/h, about 0 min left (ends ~22:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.4 overall, first 100 2.6, last 100 2.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.12 | - | - | - | 4.5 |
| bb | 124 | 0 | 83.21 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.43 | 0.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 677 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 664 h before this step started: check it is not stale

### scan

**6912 of 6912 battles** (100%), 0 failed. Running 5.5 h, 510 battles/h, about 0 min left (ends ~04:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 100 1.3, last 100 10.7; engine disables 474.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2304 | 0 | 81.54 | - | - | - | 19.3 |
| aa | 2304 | 0 | 81.54 | +0.00 (192 robots) | ±0.22 | -0.34 .. +0.34 | 20.8 |
| bb | 2304 | 0 | 85.41 | +3.87 (192 robots) | ±0.67 | +2.84 .. +4.90 | 1.5 |

APS = mean difference over the robots read x 192 panel robots / 192 pairings.
A/A: aa - c +0.00 pts over 192 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 6912 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 19.3 a battle over the last 200 (first 200: 5.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 664 h before this step started: check it is not stale

### read

**0 battles**, 0 failed. Running 3 min. Last battle 3 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `stall 60m` | halt | ok | last battle 3 min ago |

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
22:47:44 watching scan: 4 stop rule(s)
23:02:48 progress scan: 416/6912 (6%) battles, 1657/h, ETA 3.9 h, 0 failed, skips 0.3/battle (last 100), aa +0.14, bb +2.62
23:33:07 progress scan: 1117/6912 (16%) battles, 1392/h, ETA 4.2 h, 0 failed, skips 16.9/battle (last 100), aa +0.16, bb +3.61
00:03:27 progress scan: 1786/6912 (26%) battles, 1312/h, ETA 3.9 h, 0 failed, skips 11.9/battle (last 100), aa +0.00, bb +3.71
00:33:51 progress scan: 2467/6912 (36%) battles, 1342/h, ETA 3.3 h, 0 failed, skips 14.3/battle (last 100), aa +0.03, bb +3.77
01:04:10 progress scan: 3162/6912 (46%) battles, 1368/h, ETA 2.7 h, 0 failed, skips 11.2/battle (last 100), aa +0.11, bb +3.88
01:34:31 progress scan: 3807/6912 (55%) battles, 1274/h, ETA 2.4 h, 0 failed, skips 15.0/battle (last 100), aa +0.08, bb +3.89
02:04:52 progress scan: 4426/6912 (64%) battles, 1224/h, ETA 2.0 h, 0 failed, skips 14.2/battle (last 100), aa -0.04, bb +3.90
02:35:11 progress scan: 5086/6912 (74%) battles, 1304/h, ETA 1.4 h, 0 failed, skips 22.2/battle (last 100), aa +0.03, bb +3.94
03:05:23 progress scan: 5737/6912 (83%) battles, 1294/h, ETA 54 min, 0 failed, skips 11.3/battle (last 100), aa -0.04, bb +3.90
03:35:33 progress scan: 6420/6912 (93%) battles, 1352/h, ETA 22 min, 0 failed, skips 13.6/battle (last 100), aa +0.02, bb +3.91
04:05:47 progress scan: 6911/6912 (100%) battles, 972/h, ETA 0 min, 0 failed, skips 10.8/battle (last 100), aa +0.00, bb +3.87
04:16:12 scan exit=0 in 19707 s
04:16:12 start read
04:16:12 watching read: 1 stop rule(s)
```
