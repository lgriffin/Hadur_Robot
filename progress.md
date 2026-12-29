# Queue pc-lines-zx: progress

Updated 2026-12-29 13:32:36 PC time (13:32 UTC), runner pid 51012.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 1.1 h
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1156 battles/h, about 0 min left (ends ~12:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.1, last 100 7.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.40 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.94 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1050 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1038 h before this step started: check it is not stale

### scan

**3528 of 3528 battles** (100%), 0 failed. Running 1.1 h, 3056 battles/h, about 0 min left (ends ~13:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.1 overall, first 100 16.0, last 100 14.8; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1176 | 0 | 91.03 | - | - | - | 15.5 |
| aa | 1176 | 0 | 91.00 | -0.03 (49 robots) | ±0.21 | -0.35 .. +0.30 | 15.5 |
| rm | 1176 | 0 | 85.59 | -5.43 (49 robots) | ±1.75 | -8.10 .. -2.76 | 14.3 |

APS = mean difference over the robots read x 49 panel robots / 49 pairings.
A/A: aa - c -0.03 pts over 49 robots; 1% band ±0.34 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3528 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms rm` | halt | ok | 13.8 a battle over the last 24 (first 24: 15.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:11:43 prep exit=0 in 111 s
12:11:43 start livematch
12:11:43 watching livematch: 3 stop rule(s)
12:11:52 progress livematch: 0/248 (0%) battles, 0 failed
12:24:35 livematch exit=0 in 772 s
12:24:35 start scan
12:24:35 watching scan: 4 stop rule(s)
12:42:10 progress scan: 939/3528 (27%) battles, 3204/h, ETA 48 min, 0 failed, skips 14.9/battle (last 100), aa -0.40, rm -5.22
13:12:33 progress scan: 2523/3528 (72%) battles, 3130/h, ETA 19 min, 0 failed, skips 14.4/battle (last 100), aa -0.10, rm -5.52
13:32:28 scan exit=0 in 4072 s
13:32:28 start read
13:32:29 read exit=0 in 1 s
13:32:29 start pr
13:32:36 pr exit=0 in 7 s
13:32:36 ALLDONE
```
