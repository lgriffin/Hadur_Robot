# Queue pc-locks61: progress

Updated 2026-12-09 12:22:11 PC time (12:22 UTC), runner pid 130976.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 1.1 h
- `stage` done, exit 0 in 0 min
- `lock-kykz` done, exit 0 in 1 min
- `lock-kc5` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~11:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.2, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.50 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.37 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.48 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 569 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 556 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 1.1 h, 884 battles/h, about 0 min left (ends ~12:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.4 overall, first 100 11.4, last 100 10.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.15 | - | - | - | 10.4 |
| aa | 576 | 0 | 79.02 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.01 | 10.3 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.13 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.8 a battle over the last 24 (first 24: 14.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kykz

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 1 min, 4896 battles/h, about 0 min left (ends ~12:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.1 overall, first 96 19.1, last 96 19.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 95.27 | - | - | - | 10.6 |
| kykz | 96 | 0 | 97.39 | +0.00 (2 robots) | ±0.00 | +0.00 .. +0.00 | 19.1 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.9 a battle over the last 24 (first 24: 23.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kc5

**80 of 96 battles** (83%), 0 failed, 48 read back from an earlier run. Running 13 min, 152 battles/h, about 6 min left (ends ~12:28 PC time). Last battle 1 min ago.
Skipped turns a battle: 13.1 overall, first 32 13.1, last 32 13.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 66.40 | - | - | - | 10.3 |
| kc5 | 32 | 0 | 69.21 | +0.00 (1 robots) | - | - | 13.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 80 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.0 a battle over the last 24 (first 24: 13.6) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 16 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:53:46 watching livematch: 3 stop rule(s)
10:54:08 progress livematch: 5/124 (4%) battles, 811/h, ETA 9 min, 0 failed, skips 4.6/battle (last 100), bb +0.07
11:02:07 livematch exit=0 in 500 s
11:02:07 start lock
11:02:07 watching lock: 4 stop rule(s)
11:24:30 progress lock: 460/1152 (40%) battles, 1233/h, ETA 34 min, 0 failed, skips 9.5/battle (last 100), aa +0.00
11:54:53 progress lock: 975/1152 (85%) battles, 1010/h, ETA 11 min, 0 failed, skips 10.2/battle (last 100), aa -0.00
12:08:19 lock exit=0 in 3972 s
12:08:19 start stage
12:08:22 stage exit=0 in 2 s
12:08:22 start lock-kykz
12:08:22 watching lock-kykz: 4 stop rule(s)
12:09:33 lock-kykz exit=0 in 70 s
12:09:33 start lock-kc5
12:09:33 watching lock-kc5: 4 stop rule(s)
```
