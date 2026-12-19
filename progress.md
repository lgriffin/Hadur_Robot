# Queue pc-pair3: progress

Updated 2026-12-19 09:15:17 PC time (09:15 UTC), runner pid 176580.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 45 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1086 battles/h, about 0 min left (ends ~08:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.9, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.41 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.19 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 807 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 794 h before this step started: check it is not stale

### scan

**2592 of 2592 battles** (100%), 0 failed. Running 45 min, 3416 battles/h, about 0 min left (ends ~09:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.2 overall, first 100 19.8, last 100 16.8; engine disables 54.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 864 | 0 | 91.27 | - | - | - | 15.5 |
| aa | 864 | 0 | 91.28 | +0.02 (36 robots) | ±0.22 | -0.32 .. +0.35 | 15.2 |
| pa | 864 | 0 | 93.48 | +2.21 (36 robots) | ±0.52 | +1.41 .. +3.01 | 26.9 |

APS = mean difference over the robots read x 36 panel robots / 36 pairings.
A/A: aa - c +0.02 pts over 36 robots; 1% band ±0.40 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2592 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.0 a battle over the last 24 (first 24: 24.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:14:56 progress pushed to origin claude/pc-pair3-progress (every 15 min)
08:16:42 prep exit=0 in 109 s
08:16:42 start livematch
08:16:42 watching livematch: 3 stop rule(s)
08:16:54 progress livematch: 0/248 (0%) battles, 0 failed
08:30:24 livematch exit=0 in 821 s
08:30:24 start scan
08:30:24 watching scan: 4 stop rule(s)
08:47:14 progress scan: 1031/2592 (40%) battles, 3677/h, ETA 25 min, 0 failed, skips 19.6/battle (last 100), aa +0.16, pa +2.14
09:15:08 scan exit=0 in 2683 s
09:15:08 start read
09:15:10 read exit=0 in 1 s
09:15:10 start pr
09:15:17 pr exit=0 in 7 s
09:15:17 ALLDONE
```
