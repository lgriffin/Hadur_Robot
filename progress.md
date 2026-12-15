# Queue pc-locks80: progress

Updated 2026-12-15 16:33:34 PC time (16:33 UTC), runner pid 164776.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 49 min
- `stage` done, exit 0 in 0 min
- `lock-vl` done, exit 0 in 11 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 831 battles/h, about 0 min left (ends ~15:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.1, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.79 | - | - | - | 12.9 |
| bb | 62 | 0 | 84.49 | +0.37 (31 robots) | ±0.07 | +0.26 .. +0.49 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 718 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 705 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 49 min, 1398 battles/h, about 0 min left (ends ~16:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 11.9, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 75.85 | - | - | - | 11.5 |
| aa | 576 | 0 | 76.02 | +0.00 (12 robots) | ±0.00 | -0.00 .. +0.01 | 11.5 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.17 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 12.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-vl

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 11 min, 511 battles/h, about 0 min left (ends ~16:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 96 12.7, last 96 12.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 68.87 | - | - | - | 12.5 |
| vl | 96 | 0 | 69.29 | +0.00 (2 robots) | ±0.00 | -0.00 .. +0.00 | 12.7 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.1 a battle over the last 24 (first 24: 14.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:33:30 start lock
15:33:30 watching lock: 4 stop rule(s)
15:54:54 progress lock: 528/1152 (46%) battles, 1480/h, ETA 25 min, 0 failed, skips 11.8/battle (last 100), aa +0.00
16:22:04 lock exit=0 in 2914 s
16:22:04 start stage
16:22:06 stage exit=0 in 1 s
16:22:06 start lock-vl
16:22:06 watching lock-vl: 4 stop rule(s)
16:25:11 progress lock-vl: 118/192 (61%) battles, 430/h, ETA 10 min, 0 failed, skips 14.2/battle (last 100), vl -0.00
16:33:22 lock-vl exit=0 in 675 s
16:33:22 start gate
16:33:24 gate exit=0 in 1 s
16:33:24 start pr
16:33:34 pr exit=0 in 10 s
16:33:34 ALLDONE
```
