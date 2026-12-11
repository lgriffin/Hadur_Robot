# Queue pc-locks70: progress

Updated 2026-12-11 07:45:03 PC time (07:45 UTC), runner pid 146460.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-cx` done, exit 0 in 3 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 872 battles/h, about 0 min left (ends ~07:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.5, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.01 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.11 | +0.36 (31 robots) | ±0.08 | +0.24 .. +0.48 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 613 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 600 h before this step started: check it is not stale

### lock

**1344 of 1344 battles** (100%), 0 failed. Running 30 min, 2672 battles/h, about 0 min left (ends ~07:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.5, last 100 10.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 81.65 | - | - | - | 10.9 |
| aa | 672 | 0 | 81.50 | -0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 10.9 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c -0.15 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.1 a battle over the last 24 (first 24: 12.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cx

**384 of 384 battles** (100%), 0 failed, 192 read back from an earlier run. Running 3 min, 3988 battles/h, about 0 min left (ends ~07:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.3 overall, first 100 12.8, last 100 11.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 93.02 | - | - | - | 11.3 |
| cx | 192 | 0 | 95.30 | +0.01 (4 robots) | ±0.00 | +0.00 .. +0.01 | 12.3 |

APS = mean difference over the robots read x 4 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 384 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.2 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:11:33 livematch exit=0 in 511 s
07:11:33 start lock
07:11:33 watching lock: 4 stop rule(s)
07:33:45 progress lock: 1020/1344 (76%) battles, 2756/h, ETA 7 min, 0 failed, skips 11.3/battle (last 100), aa -0.00
07:41:58 lock exit=0 in 1825 s
07:41:58 start stage
07:42:01 stage exit=0 in 2 s
07:42:01 start lock-cx
07:42:01 watching lock-cx: 4 stop rule(s)
07:44:55 lock-cx exit=0 in 173 s
07:44:55 start gate
07:44:56 gate exit=0 in 1 s
07:44:56 start pr
07:45:03 pr exit=0 in 7 s
07:45:03 ALLDONE
```
