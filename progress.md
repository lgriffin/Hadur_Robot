# Queue pc-idle-aim: progress

Updated 2026-12-28 11:19:19 PC time (11:19 UTC), runner pid 56980.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 1.5 h
- `turnlog` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1076 battles/h, about 0 min left (ends ~09:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.3, last 100 8.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.20 | - | - | - | 12.1 |
| bb | 124 | 0 | 83.60 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1024 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1011 h before this step started: check it is not stale

### scan

**3792 of 3792 battles** (100%), 0 failed. Running 1.5 h, 2480 battles/h, about 0 min left (ends ~11:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 31.1 overall, first 100 27.6, last 100 24.0; engine disables 947.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1264 | 0 | 97.39 | - | - | - | 31.6 |
| aa | 1264 | 0 | 97.45 | +0.05 (316 robots) | ±0.20 | -0.26 .. +0.36 | 31.8 |
| si | 1264 | 0 | 97.36 | -0.06 (316 robots) | ±0.20 | -0.37 .. +0.25 | 29.9 |

APS = mean difference over the robots read x 316 panel robots / 316 pairings.
A/A: aa - c +0.05 pts over 316 robots; 1% band ±0.33 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3792 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### turnlog

**48 of 48 battles** (100%), 0 failed. Running 2 min, 1738 battles/h, about 0 min left (ends ~11:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.2 overall, first 48 14.2, last 48 14.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| cl | 24 | 0 | 95.88 | - | - | - | 14.0 |
| sl | 24 | 0 | 94.10 | - | - | - | 14.5 |

APS = mean difference over the robots read x 12 panel robots / 12 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:47:29 livematch exit=0 in 829 s
09:47:29 start scan
09:47:29 watching scan: 3 stop rule(s)
10:04:14 progress scan: 712/3792 (19%) battles, 2550/h, ETA 1.2 h, 0 failed, skips 37.4/battle (last 100), aa -0.21, si -0.32
10:34:36 progress scan: 2016/3792 (53%) battles, 2574/h, ETA 41 min, 0 failed, skips 33.6/battle (last 100), aa +0.04, si -0.16
11:04:56 progress scan: 3283/3792 (87%) battles, 2504/h, ETA 12 min, 0 failed, skips 26.1/battle (last 100), aa +0.05, si -0.05
11:17:18 scan exit=0 in 5389 s
11:17:18 start turnlog
11:17:18 watching turnlog: 3 stop rule(s)
11:18:57 turnlog exit=0 in 99 s
11:18:57 start read
11:19:10 read exit=0 in 12 s
11:19:10 start pr
11:19:19 pr exit=0 in 9 s
11:19:19 ALLDONE
```
