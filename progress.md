# Queue pc-locks42: progress

Updated 2026-11-29 17:03:44 PC time (17:03 UTC), runner pid 103528.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 1.5 h
- `stage` done, exit 0 in 0 min
- `lock-hp` running
- `lock-zl` pending
- `lock-td` pending
- `lock-stp` pending
- `lock-hfl` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 933 battles/h, about 0 min left (ends ~15:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.2, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.78 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.60 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.48 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 334 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 321 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 1.5 h, 774 battles/h, about 0 min left (ends ~17:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.3 overall, first 100 13.5, last 100 9.9; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 68.71 | - | - | - | 10.3 |
| aa | 624 | 0 | 68.77 | +0.00 (13 robots) | ±0.00 | -0.00 .. +0.01 | 10.3 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.06 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.4 a battle over the last 24 (first 24: 21.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-hp

**161 of 192 battles** (84%), 0 failed, 96 read back from an earlier run. Running 1 min, 3017 battles/h, about 1 min left (ends ~17:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.2 overall, first 65 14.2, last 65 14.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 88.74 | - | - | - | 11.1 |
| hp | 65 | 0 | 90.90 | +0.00 (2 robots) | ±0.00 | -0.00 .. +0.01 | 14.2 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 161 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.8 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 31 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:22:02 prep exit=0 in 254 s
15:22:02 start livematch
15:22:02 watching livematch: 3 stop rule(s)
15:22:50 progress livematch: 24/124 (19%) battles, 1825/h, ETA 3 min, 0 failed, skips 5.3/battle (last 100), bb +0.23
15:30:00 livematch exit=0 in 478 s
15:30:00 start lock
15:30:00 watching lock: 4 stop rule(s)
15:53:05 progress lock: 368/1248 (29%) battles, 957/h, ETA 55 min, 0 failed, skips 10.4/battle (last 100), aa +0.00
16:23:21 progress lock: 743/1248 (60%) battles, 746/h, ETA 41 min, 0 failed, skips 9.7/battle (last 100), aa +0.00
16:53:38 progress lock: 1157/1248 (93%) battles, 824/h, ETA 7 min, 0 failed, skips 9.6/battle (last 100), aa +0.00
17:02:22 lock exit=0 in 5541 s
17:02:22 start stage
17:02:26 stage exit=0 in 4 s
17:02:26 start lock-hp
17:02:26 watching lock-hp: 4 stop rule(s)
```
