# Queue pc-race-start: progress

Updated 2026-12-27 14:56:44 PC time (14:56 UTC), runner pid 35504.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 1.1 h
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1047 battles/h, about 0 min left (ends ~13:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 7.7, last 100 7.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.86 | - | - | - | 13.3 |
| bb | 124 | 0 | 84.11 | +0.36 (31 robots) | ±0.06 | +0.28 .. +0.45 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1004 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 991 h before this step started: check it is not stale

### scan

**216 of 216 battles** (100%), 0 failed. Running 1.1 h, 162 battles/h, about 0 min left (ends ~14:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.2 overall, first 100 14.2, last 100 14.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 64.08 | - | - | - | 14.6 |
| aa | 72 | 0 | 62.77 | -1.31 (3 robots) | ±1.59 | -3.75 .. +1.12 | 14.1 |
| rg | 72 | 0 | 59.23 | -4.19 (3 robots) | ±6.54 | -14.20 .. +5.82 | 13.8 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c -1.31 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 250 over 16 arms c aa rg` | halt | ok | 11.7 a battle over the last 16 (first 16: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:38:47 prep exit=0 in 122 s
13:38:47 start livematch
13:38:47 watching livematch: 3 stop rule(s)
13:39:46 progress livematch: 33/248 (13%) battles, 2036/h, ETA 6 min, 0 failed, skips 7.0/battle (last 100), bb +0.33
13:53:00 livematch exit=0 in 852 s
13:53:00 start scan
13:53:00 watching scan: 4 stop rule(s)
14:09:59 progress scan: 70/216 (32%) battles, 247/h, ETA 35 min, 0 failed, skips 13.9/battle (last 100), aa -0.88, rg -2.42
14:40:12 progress scan: 193/216 (89%) battles, 246/h, ETA 6 min, 0 failed, skips 14.4/battle (last 100), aa -1.23, rg -3.99
14:56:37 scan exit=0 in 3816 s
14:56:37 start read
14:56:37 read exit=0 in 0 s
14:56:37 start pr
14:56:44 pr exit=0 in 6 s
14:56:44 ALLDONE
```
