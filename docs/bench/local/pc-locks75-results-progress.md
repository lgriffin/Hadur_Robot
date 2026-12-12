# Queue pc-locks75: progress

Updated 2026-12-12 08:20:38 PC time (08:20 UTC), runner pid 33512.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 32 min
- `stage` done, exit 0 in 0 min
- `lock-la` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 877 battles/h, about 0 min left (ends ~07:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 5.9, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.15 | - | - | - | 10.9 |
| bb | 62 | 0 | 84.32 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.43 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 638 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 625 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 32 min, 2304 battles/h, about 0 min left (ends ~08:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.5 overall, first 100 11.5, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 76.58 | - | - | - | 10.5 |
| aa | 624 | 0 | 76.19 | -0.00 (13 robots) | ±0.00 | -0.01 .. +0.00 | 10.5 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.39 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.8 a battle over the last 24 (first 24: 12.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-la

**80 of 96 battles** (83%), 0 failed, 48 read back from an earlier run. Running 2 min, 1002 battles/h, about 1 min left (ends ~08:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.0 overall, first 32 14.0, last 32 14.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 74.69 | - | - | - | 11.1 |
| la | 32 | 0 | 75.76 | +0.00 (1 robots) | - | - | 14.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 80 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.3 a battle over the last 24 (first 24: 14.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 16 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:36:12 start prep
07:36:14 progress pushed to origin claude/pc-locks75-progress (every 15 min)
07:37:56 prep exit=0 in 104 s
07:37:56 start livematch
07:37:56 watching livematch: 3 stop rule(s)
07:38:12 progress livematch: 1/124 (1%) battles, 223/h, ETA 33 min, 0 failed, skips 0.0/battle (last 100)
07:46:25 livematch exit=0 in 509 s
07:46:25 start lock
07:46:25 watching lock: 4 stop rule(s)
08:08:30 progress lock: 857/1248 (69%) battles, 2329/h, ETA 10 min, 0 failed, skips 10.8/battle (last 100), aa -0.00
08:18:42 lock exit=0 in 1936 s
08:18:42 start stage
08:18:43 stage exit=0 in 1 s
08:18:43 start lock-la
08:18:43 watching lock-la: 4 stop rule(s)
```
