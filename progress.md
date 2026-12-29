# Queue pc-lines-zw: progress

Updated 2026-12-29 12:09:46 PC time (12:09 UTC), runner pid 12944.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 35 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1175 battles/h, about 0 min left (ends ~11:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 6.9, last 100 7.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.24 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.04 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1050 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1037 h before this step started: check it is not stale

### scan

**2664 of 2664 battles** (100%), 0 failed. Running 35 min, 4634 battles/h, about 0 min left (ends ~12:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.8 overall, first 100 19.1, last 100 16.3; engine disables 12.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 888 | 0 | 91.19 | - | - | - | 16.3 |
| aa | 888 | 0 | 91.19 | -0.00 (37 robots) | ±0.15 | -0.24 .. +0.24 | 16.1 |
| ln | 888 | 0 | 91.01 | -0.18 (37 robots) | ±0.39 | -0.78 .. +0.42 | 17.8 |

APS = mean difference over the robots read x 37 panel robots / 37 pairings.
A/A: aa - c -0.00 pts over 37 robots; 1% band ±0.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2664 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 17.5 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:20:26 progress pushed to origin claude/pc-lines-zw-progress (every 15 min)
11:22:13 prep exit=0 in 109 s
11:22:13 start livematch
11:22:13 watching livematch: 3 stop rule(s)
11:22:24 progress livematch: 0/248 (0%) battles, 0 failed
11:34:53 livematch exit=0 in 759 s
11:34:53 start scan
11:34:53 watching scan: 4 stop rule(s)
11:52:45 progress scan: 1385/2664 (52%) battles, 4653/h, ETA 16 min, 0 failed, skips 17.0/battle (last 100), aa -0.12, ln -0.31
12:09:38 scan exit=0 in 2084 s
12:09:38 start read
12:09:39 read exit=0 in 1 s
12:09:39 start pr
12:09:46 pr exit=0 in 7 s
12:09:46 ALLDONE
```
