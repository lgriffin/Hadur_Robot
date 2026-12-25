# Queue pc-lines-zg: progress

Updated 2026-12-25 19:38:57 PC time (19:38 UTC), runner pid 209924.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 36 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1060 battles/h, about 0 min left (ends ~19:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 6.8, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.90 | - | - | - | 12.3 |
| bb | 124 | 0 | 84.37 | +0.37 (31 robots) | ±0.05 | +0.29 .. +0.45 | 2.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 961 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 948 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 36 min, 218 battles/h, about 0 min left (ends ~19:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.0 overall, first 100 13.4, last 100 12.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 94.48 | - | - | - | 13.3 |
| aa | 48 | 0 | 94.84 | +0.36 (2 robots) | ±0.92 | -1.05 .. +1.78 | 12.1 |
| ln | 48 | 0 | 96.00 | +1.34 (2 robots) | ±1.68 | -1.23 .. +3.91 | 13.8 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.36 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 13.2 a battle over the last 24 (first 24: 14.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:47:06 progress pushed to origin claude/pc-lines-zg-progress (every 15 min)
18:49:03 prep exit=0 in 119 s
18:49:03 start livematch
18:49:03 watching livematch: 3 stop rule(s)
18:49:04 progress livematch: 0/248 (0%) battles, 0 failed
19:03:06 livematch exit=0 in 842 s
19:03:06 start scan
19:03:06 watching scan: 4 stop rule(s)
19:19:24 progress scan: 59/144 (41%) battles, 217/h, ETA 23 min, 0 failed, skips 13.9/battle (last 100), aa +0.55, ln +1.25
19:38:47 scan exit=0 in 2141 s
19:38:47 start read
19:38:49 read exit=0 in 2 s
19:38:49 start pr
19:38:57 pr exit=0 in 7 s
19:38:57 ALLDONE
```
