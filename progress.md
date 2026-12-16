# Queue pc-gap-read: progress

Updated 2026-12-16 05:16:42 PC time (05:16 UTC), runner pid 160744.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 1.7 h
- `read` running
- `pr` pending
- `clean` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1123 battles/h, about 0 min left (ends ~03:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 7.9, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.79 | - | - | - | 11.3 |
| bb | 124 | 0 | 83.48 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 730 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 717 h before this step started: check it is not stale

### scan

**2160 of 2160 battles** (100%), 0 failed. Running 1.7 h, 1154 battles/h, about 0 min left (ends ~05:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.4, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 720 | 0 | 70.27 | - | - | - | 9.9 |
| aa | 720 | 0 | 70.35 | +0.07 (20 robots) | ±0.47 | -0.65 .. +0.79 | 9.9 |
| bb | 720 | 0 | 79.94 | +9.63 (20 robots) | ±0.96 | +8.16 .. +11.10 | 0.5 |

APS = mean difference over the robots read x 20 panel robots / 20 pairings.
A/A: aa - c +0.07 pts over 20 robots; 1% band ±0.44 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2160 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 10.0 a battle over the last 200 (first 200: 9.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 717 h before this step started: check it is not stale

### read

**0 battles**, 0 failed. Running 4 min. Last battle 4 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `stall 60m` | halt | ok | last battle 4 min ago |

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
03:15:33 start prep
03:15:35 progress pushed to origin claude/pc-gap-read-progress (every 15 min)
03:16:26 prep exit=0 in 52 s
03:16:26 start livematch
03:16:26 watching livematch: 3 stop rule(s)
03:16:34 progress livematch: 0/248 (0%) battles, 0 failed
03:29:41 livematch exit=0 in 795 s
03:29:41 start scan
03:29:41 watching scan: 4 stop rule(s)
03:46:49 progress scan: 371/2160 (17%) battles, 1299/h, ETA 1.4 h, 0 failed, skips 7.1/battle (last 100), aa -0.29, bb +9.36
04:17:06 progress scan: 1038/2160 (48%) battles, 1318/h, ETA 51 min, 0 failed, skips 6.7/battle (last 100), aa +0.19, bb +9.63
04:47:24 progress scan: 1683/2160 (78%) battles, 1282/h, ETA 22 min, 0 failed, skips 7.2/battle (last 100), aa -0.00, bb +9.61
05:12:56 scan exit=0 in 6194 s
05:12:56 start read
05:12:56 watching read: 1 stop rule(s)
```
