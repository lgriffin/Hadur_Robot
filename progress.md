# Queue pc-skips-pack: progress

Updated 2026-12-22 09:09:42 PC time (09:09 UTC), runner pid 198684.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 57 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1063 battles/h, about 0 min left (ends ~08:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.2, last 100 7.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.70 | - | - | - | 12.2 |
| bb | 124 | 0 | 83.93 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.45 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 878 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 865 h before this step started: check it is not stale

### scan

**336 of 336 battles** (100%), 0 failed. Running 57 min, 298 battles/h, about 0 min left (ends ~09:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.1 overall, first 100 15.0, last 100 15.3; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 112 | 0 | 79.20 | - | - | - | 13.5 |
| aa | 112 | 0 | 79.25 | +0.06 (14 robots) | ±1.09 | -1.61 .. +1.72 | 13.6 |
| pf | 112 | 0 | 79.15 | -0.08 (14 robots) | ±0.38 | -0.66 .. +0.50 | 21.2 |

APS = mean difference over the robots read x 14 panel robots / 14 pairings.
A/A: aa - c +0.06 pts over 14 robots; 1% band ±1.10 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 336 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 300 over 24` | halt | ok | 14.8 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:58:49 prep exit=0 in 118 s
07:58:49 start livematch
07:58:49 watching livematch: 3 stop rule(s)
07:58:51 progress livematch: 0/248 (0%) battles, 0 failed
08:12:49 livematch exit=0 in 839 s
08:12:49 start scan
08:12:49 watching scan: 4 stop rule(s)
08:29:07 progress scan: 126/336 (38%) battles, 464/h, ETA 27 min, 0 failed, skips 15.8/battle (last 100), aa +0.33, pf -0.46
08:59:21 progress scan: 304/336 (90%) battles, 356/h, ETA 5 min, 0 failed, skips 15.4/battle (last 100), aa -0.02, pf -0.04
09:09:31 scan exit=0 in 3402 s
09:09:31 start read
09:09:33 read exit=0 in 1 s
09:09:33 start pr
09:09:42 pr exit=0 in 8 s
09:09:42 ALLDONE
```
