# Queue pc-inc-ref: progress

Updated 2026-12-19 09:43:03 PC time (09:43 UTC), runner pid 188796.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 11 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1101 battles/h, about 0 min left (ends ~09:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.8, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.16 | - | - | - | 11.8 |
| bb | 124 | 0 | 83.94 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 808 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 795 h before this step started: check it is not stale

### scan

**96 of 96 battles** (100%), 0 failed. Running 11 min, 501 battles/h, about 0 min left (ends ~09:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.0 overall, first 96 15.0, last 96 15.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 49.39 | - | - | - | 10.6 |
| aa | 24 | 0 | 48.87 | -0.51 (1 robots) | - | - | 10.2 |
| pr | 24 | 0 | 57.20 | +8.07 (1 robots) | - | - | 21.6 |
| pb | 24 | 0 | 65.91 | +16.78 (1 robots) | - | - | 17.5 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.51 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.3 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:15:22 start prep
09:15:25 progress pushed to origin claude/pc-inc-ref-progress (every 15 min)
09:17:54 prep exit=0 in 151 s
09:17:54 start livematch
09:17:54 watching livematch: 3 stop rule(s)
09:18:24 progress livematch: 18/248 (7%) battles, 2142/h, ETA 6 min, 0 failed, skips 8.1/battle (last 100), bb +0.31
09:31:24 livematch exit=0 in 810 s
09:31:24 start scan
09:31:24 watching scan: 4 stop rule(s)
09:42:53 scan exit=0 in 689 s
09:42:53 start read
09:42:56 read exit=0 in 2 s
09:42:56 start pr
09:43:03 pr exit=0 in 7 s
09:43:03 ALLDONE
```
