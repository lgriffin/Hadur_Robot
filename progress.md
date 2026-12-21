# Queue pc-flower-pair: progress

Updated 2026-12-21 17:54:58 PC time (17:54 UTC), runner pid 141856.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 1 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1079 battles/h, about 0 min left (ends ~17:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.2, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.23 | - | - | - | 12.4 |
| bb | 124 | 0 | 84.02 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 864 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 851 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 1 min, 3221 battles/h, about 0 min left (ends ~17:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.1 overall, first 72 20.1, last 72 20.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 85.98 | - | - | - | 16.2 |
| aa | 24 | 0 | 84.00 | -1.98 (1 robots) | - | - | 16.3 |
| pd | 24 | 0 | 93.95 | +8.97 (1 robots) | - | - | 27.8 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -1.98 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.2 a battle over the last 24 (first 24: 23.7) |
| `skips 60 over 24 arms pd` | halt | ok | 27.8 a battle over the last 24 (first 24: 27.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:37:45 start prep
17:37:47 progress pushed to origin claude/pc-flower-pair-progress (every 15 min)
17:39:41 prep exit=0 in 115 s
17:39:41 start livematch
17:39:41 watching livematch: 3 stop rule(s)
17:39:46 progress livematch: 0/248 (0%) battles, 0 failed
17:53:28 livematch exit=0 in 827 s
17:53:28 start scan
17:53:28 watching scan: 5 stop rule(s)
17:54:48 scan exit=0 in 80 s
17:54:48 start read
17:54:51 read exit=0 in 2 s
17:54:51 start pr
17:54:58 pr exit=0 in 7 s
17:54:58 ALLDONE
```
