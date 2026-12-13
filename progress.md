# Queue pc-peak-k-learners: progress

Updated 2026-12-13 08:53:25 PC time (08:53 UTC), runner pid 36096.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 57 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1072 battles/h, about 0 min left (ends ~07:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.3, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.18 | - | - | - | 11.4 |
| bb | 124 | 0 | 83.86 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.42 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 662 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 649 h before this step started: check it is not stale

### scan

**360 of 360 battles** (100%), 0 failed. Running 57 min, 314 battles/h, about 0 min left (ends ~08:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.9 overall, first 100 10.7, last 100 9.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 120 | 0 | 63.54 | - | - | - | 9.9 |
| aa | 120 | 0 | 63.39 | -0.14 (5 robots) | ±0.64 | -1.12 .. +0.84 | 10.1 |
| pk5 | 120 | 0 | 64.26 | +0.79 (5 robots) | ±0.79 | -0.42 .. +2.01 | 9.8 |

APS = mean difference over the robots read x 5 panel robots / 5 pairings.
A/A: aa - c -0.14 pts over 5 robots; 1% band ±1.07 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 360 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.3 a battle over the last 24 (first 24: 11.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:42:07 prep exit=0 in 101 s
07:42:07 start livematch
07:42:07 watching livematch: 3 stop rule(s)
07:42:27 progress livematch: 5/248 (2%) battles, 940/h, ETA 16 min, 0 failed, skips 3.0/battle (last 100)
07:56:00 livematch exit=0 in 832 s
07:56:00 start scan
07:56:00 watching scan: 4 stop rule(s)
08:12:43 progress scan: 129/360 (36%) battles, 463/h, ETA 30 min, 0 failed, skips 10.5/battle (last 100), aa -0.88, pk5 +1.13
08:42:57 progress scan: 343/360 (95%) battles, 426/h, ETA 2 min, 0 failed, skips 9.4/battle (last 100), aa -0.14, pk5 +0.85
08:53:17 scan exit=0 in 3437 s
08:53:17 start read
08:53:19 read exit=0 in 1 s
08:53:19 start pr
08:53:25 pr exit=0 in 6 s
08:53:25 ALLDONE
```
