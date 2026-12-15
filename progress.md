# Queue pc-locks84: progress

Updated 2026-12-15 19:32:31 PC time (19:32 UTC), runner pid 160568.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 33 min
- `stage` done, exit 0 in 0 min
- `lock-md` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 864 battles/h, about 0 min left (ends ~18:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.7, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.89 | - | - | - | 10.6 |
| bb | 62 | 0 | 84.82 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.49 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 721 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 708 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 33 min, 2124 battles/h, about 0 min left (ends ~19:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.4 overall, first 100 11.2, last 100 10.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.85 | - | - | - | 10.4 |
| aa | 576 | 0 | 79.93 | +0.00 (12 robots) | ±0.00 | -0.00 .. +0.00 | 10.4 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.08 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.3 a battle over the last 24 (first 24: 12.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-md

**191 of 192 battles** (99%), 0 failed, 96 read back from an earlier run. Running 2 min, 2356 battles/h, about 0 min left (ends ~19:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 95 11.5, last 95 11.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 92.94 | - | - | - | 10.8 |
| md | 95 | 0 | 74.57 | -0.03 (2 robots) | ±0.01 | -0.05 .. -0.01 | 11.5 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 191 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.2 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:47:04 start prep
18:47:07 progress pushed to origin claude/pc-locks84-progress (every 15 min)
18:48:45 prep exit=0 in 100 s
18:48:45 start livematch
18:48:45 watching livematch: 3 stop rule(s)
18:49:05 progress livematch: 3/124 (2%) battles, 536/h, ETA 14 min, 0 failed, skips 4.3/battle (last 100)
18:57:22 livematch exit=0 in 516 s
18:57:22 start lock
18:57:22 watching lock: 4 stop rule(s)
19:19:23 progress lock: 821/1152 (71%) battles, 2238/h, ETA 9 min, 0 failed, skips 10.9/battle (last 100), aa -0.00
19:30:04 lock exit=0 in 1961 s
19:30:04 start stage
19:30:06 stage exit=0 in 2 s
19:30:06 start lock-md
19:30:06 watching lock-md: 4 stop rule(s)
```
