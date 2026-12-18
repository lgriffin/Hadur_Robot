# Queue pc-gun-pass: progress

Updated 2026-12-18 11:30:26 PC time (11:30 UTC), runner pid 172020.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 18 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1088 battles/h, about 0 min left (ends ~11:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.17 | - | - | - | 11.9 |
| bb | 124 | 0 | 84.26 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 785 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 772 h before this step started: check it is not stale

### scan

**576 of 576 battles** (100%), 0 failed. Running 18 min, 1930 battles/h, about 0 min left (ends ~11:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.5 overall, first 100 11.6, last 100 9.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 71.19 | - | - | - | 10.4 |
| aa | 192 | 0 | 71.61 | +0.41 (8 robots) | ±0.46 | -0.29 .. +1.12 | 10.5 |
| gp | 192 | 0 | 75.15 | +3.75 (8 robots) | ±1.22 | +1.88 .. +5.62 | 10.6 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c +0.41 pts over 8 robots; 1% band ±0.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 8.9 a battle over the last 24 (first 24: 13.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:57:03 progress pushed to origin claude/pc-gun-pass-progress (every 15 min)
10:58:41 prep exit=0 in 100 s
10:58:41 start livematch
10:58:41 watching livematch: 3 stop rule(s)
10:59:01 progress livematch: 6/248 (2%) battles, 1071/h, ETA 14 min, 0 failed, skips 2.8/battle (last 100)
11:12:22 livematch exit=0 in 820 s
11:12:22 start scan
11:12:22 watching scan: 4 stop rule(s)
11:29:20 progress scan: 565/576 (98%) battles, 1998/h, ETA 0 min, 0 failed, skips 10.1/battle (last 100), aa +0.42, gp +3.68
11:30:17 scan exit=0 in 1074 s
11:30:17 start read
11:30:18 read exit=0 in 1 s
11:30:18 start pr
11:30:26 pr exit=0 in 7 s
11:30:26 ALLDONE
```
