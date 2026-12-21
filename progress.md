# Queue pc-fire-idle2: progress

Updated 2026-12-21 18:16:15 PC time (18:16 UTC), runner pid 171420.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 5 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1061 battles/h, about 0 min left (ends ~18:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.3, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.79 | - | - | - | 11.9 |
| bb | 124 | 0 | 84.32 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 2.4 |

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

**216 of 216 battles** (100%), 0 failed. Running 5 min, 2583 battles/h, about 0 min left (ends ~18:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 100 13.3, last 100 12.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 94.45 | - | - | - | 12.2 |
| aa | 72 | 0 | 95.04 | +1.76 (3 robots) | ±2.31 | -1.77 .. +5.30 | 12.7 |
| fi | 72 | 0 | 97.27 | +7.56 (3 robots) | ±11.73 | -10.40 .. +25.52 | 13.1 |

APS = mean difference over the robots read x 3 panel robots / 1 pairings.
A/A: aa - c +0.59 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.4 a battle over the last 24 (first 24: 16.1) |
| `skips 60 over 24 arms fi` | halt | ok | 12.2 a battle over the last 24 (first 24: 14.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:55:03 start prep
17:55:06 progress pushed to origin claude/pc-fire-idle2-progress (every 15 min)
17:57:03 prep exit=0 in 119 s
17:57:03 start livematch
17:57:03 watching livematch: 3 stop rule(s)
17:57:05 progress livematch: 0/248 (0%) battles, 0 failed
18:11:04 livematch exit=0 in 841 s
18:11:04 start scan
18:11:04 watching scan: 5 stop rule(s)
18:16:05 scan exit=0 in 301 s
18:16:05 start read
18:16:07 read exit=0 in 2 s
18:16:07 start pr
18:16:15 pr exit=0 in 7 s
18:16:15 ALLDONE
```
