# Queue pc-lines3-c: progress

Updated 2026-12-24 20:41:48 PC time (20:41 UTC), runner pid 130732.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 3 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1084 battles/h, about 0 min left (ends ~20:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.3, last 100 7.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.56 | - | - | - | 12.4 |
| bb | 124 | 0 | 84.35 | +0.38 (31 robots) | ±0.06 | +0.29 .. +0.46 | 2.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 939 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 926 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 3 min, 1471 battles/h, about 0 min left (ends ~20:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.5 overall, first 72 12.5, last 72 12.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 92.38 | - | - | - | 12.4 |
| aa | 24 | 0 | 92.53 | +0.15 (1 robots) | - | - | 11.0 |
| ln | 24 | 0 | 94.20 | +1.75 (1 robots) | - | - | 14.0 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.15 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 14.0 a battle over the last 24 (first 24: 14.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:22:56 start prep
20:22:59 progress pushed to origin claude/pc-lines3-c-progress (every 15 min)
20:24:57 prep exit=0 in 120 s
20:24:57 start livematch
20:24:57 watching livematch: 3 stop rule(s)
20:25:58 progress livematch: 35/248 (14%) battles, 2075/h, ETA 6 min, 0 failed, skips 7.8/battle (last 100), bb +0.30
20:38:40 livematch exit=0 in 823 s
20:38:40 start scan
20:38:40 watching scan: 4 stop rule(s)
20:41:37 scan exit=0 in 176 s
20:41:37 start read
20:41:39 read exit=0 in 2 s
20:41:39 start pr
20:41:48 pr exit=0 in 8 s
20:41:48 ALLDONE
```
