# Queue pc-locks52: progress

Updated 2026-12-06 13:02:56 PC time (13:02 UTC), runner pid 6936.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 33 min
- `stage` done, exit 0 in 0 min
- `lock-kb` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 942 battles/h, about 0 min left (ends ~12:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.0, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.83 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.44 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.47 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 499 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 486 h before this step started: check it is not stale

### lock

**1536 of 1536 battles** (100%), 0 failed. Running 33 min, 2870 battles/h, about 0 min left (ends ~13:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.2, last 100 10.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 768 | 0 | 83.47 | - | - | - | 10.9 |
| aa | 768 | 0 | 83.47 | -0.00 (16 robots) | ±0.00 | -0.01 .. +0.01 | 10.8 |

APS = mean difference over the robots read x 16 panel robots / 1217 pairings.
A/A: aa - c -0.00 pts over 16 robots; 1% band ±0.42 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1536 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.9 a battle over the last 24 (first 24: 13.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kb

**360 of 384 battles** (94%), 0 failed, 192 read back from an earlier run. Running 2 min, 4272 battles/h, about 0 min left (ends ~13:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.8 overall, first 100 13.1, last 100 12.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 96.95 | - | - | - | 11.0 |
| kb | 168 | 0 | 99.04 | +0.01 (4 robots) | ±0.00 | +0.00 .. +0.01 | 12.8 |

APS = mean difference over the robots read x 4 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 360 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.1 a battle over the last 24 (first 24: 16.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 24 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:18:24 start prep
12:18:26 progress pushed to origin claude/pc-locks52-progress (every 15 min)
12:20:05 prep exit=0 in 101 s
12:20:05 start livematch
12:20:05 watching livematch: 3 stop rule(s)
12:20:25 progress livematch: 6/124 (5%) battles, 1075/h, ETA 7 min, 0 failed, skips 6.3/battle (last 100), bb +0.11
12:27:59 livematch exit=0 in 474 s
12:27:59 start lock
12:27:59 watching lock: 4 stop rule(s)
12:50:46 progress lock: 1106/1536 (72%) battles, 2914/h, ETA 9 min, 0 failed, skips 10.9/battle (last 100), aa -0.00
13:00:31 lock exit=0 in 1951 s
13:00:31 start stage
13:00:34 stage exit=0 in 3 s
13:00:34 start lock-kb
13:00:34 watching lock-kb: 4 stop rule(s)
```
