# Queue pc-touch: progress

Updated 2027-01-02 05:38:32 PC time (05:38 UTC), runner pid 44964.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1092 battles/h, about 0 min left (ends ~05:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 8.4, last 100 7.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.01 | - | - | - | 13.4 |
| bb | 124 | 0 | 83.88 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.45 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1140 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1127 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 2 min, 4690 battles/h, about 0 min left (ends ~05:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.4 overall, first 100 18.4, last 100 16.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 82.99 | - | - | - | 17.4 |
| aa | 48 | 0 | 82.75 | -0.24 (2 robots) | ±0.31 | -0.71 .. +0.23 | 17.0 |
| ln | 48 | 0 | 93.74 | +10.87 (2 robots) | ±16.48 | -14.36 .. +36.09 | 17.9 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c -0.24 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.5 a battle over the last 24 (first 24: 19.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:20:52 start prep
05:20:55 progress pushed to origin claude/pc-touch-progress (every 15 min)
05:22:56 prep exit=0 in 123 s
05:22:56 start livematch
05:22:56 watching livematch: 3 stop rule(s)
05:23:54 progress livematch: 31/248 (12%) battles, 1945/h, ETA 7 min, 0 failed, skips 8.7/battle (last 100), bb +0.21
05:36:34 livematch exit=0 in 817 s
05:36:34 start scan
05:36:34 watching scan: 4 stop rule(s)
05:38:24 scan exit=0 in 110 s
05:38:24 start read
05:38:26 read exit=0 in 1 s
05:38:26 start pr
05:38:32 pr exit=0 in 6 s
05:38:32 ALLDONE
```
