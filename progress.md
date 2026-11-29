# Queue pc-locks42: progress

Updated 2026-11-29 17:18:49 PC time (17:18 UTC), runner pid 103528.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 1.5 h
- `stage` done, exit 0 in 0 min
- `lock-hp` done, exit 0 in 2 min
- `lock-zl` done, exit 0 in 1 min
- `lock-td` done, exit 0 in 1 min
- `lock-stp` done, exit 0 in 1 min
- `lock-hfl` running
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

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 2 min, 3197 battles/h, about 0 min left (ends ~17:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.5 overall, first 96 13.5, last 96 13.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 88.74 | - | - | - | 11.1 |
| hp | 96 | 0 | 90.82 | +0.00 (2 robots) | ±0.00 | -0.00 .. +0.01 | 13.5 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.3 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-zl

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 2365 battles/h, about 0 min left (ends ~17:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.6 overall, first 48 16.6, last 48 16.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 96.18 | - | - | - | 11.1 |
| zl | 48 | 0 | 99.95 | +0.00 (1 robots) | - | - | 16.6 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.6 a battle over the last 24 (first 24: 18.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-td

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 4110 battles/h, about 0 min left (ends ~17:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.4 overall, first 48 16.4, last 48 16.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 94.98 | - | - | - | 10.7 |
| td | 48 | 0 | 96.00 | +0.00 (1 robots) | - | - | 16.4 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.6 a battle over the last 24 (first 24: 18.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-stp

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3315 battles/h, about 0 min left (ends ~17:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.1 overall, first 48 17.1, last 48 17.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.85 | - | - | - | 10.6 |
| stp | 48 | 0 | 96.74 | +0.00 (1 robots) | - | - | 17.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.5 a battle over the last 24 (first 24: 18.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-hfl

**80 of 96 battles** (83%), 0 failed, 48 read back from an earlier run. Running 12 min, 163 battles/h, about 6 min left (ends ~17:24 PC time). Last battle 2 min ago.
Skipped turns a battle: 10.9 overall, first 32 10.9, last 32 10.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 38.66 | - | - | - | 9.7 |
| hfl | 32 | 0 | 42.31 | +0.00 (1 robots) | - | - | 10.9 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 80 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.5 a battle over the last 24 (first 24: 11.3) |
| `stall 30m` | halt | ok | last battle 2 min ago |

Stopping now would leave 16 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:02:26 stage exit=0 in 4 s
17:02:26 start lock-hp
17:02:26 watching lock-hp: 4 stop rule(s)
17:04:14 lock-hp exit=0 in 108 s
17:04:14 start lock-zl
17:04:14 watching lock-zl: 4 stop rule(s)
17:05:27 lock-zl exit=0 in 73 s
17:05:27 start lock-td
17:05:27 watching lock-td: 4 stop rule(s)
17:06:09 lock-td exit=0 in 42 s
17:06:09 start lock-stp
17:06:09 watching lock-stp: 4 stop rule(s)
17:07:01 lock-stp exit=0 in 52 s
17:07:01 start lock-hfl
17:07:01 watching lock-hfl: 4 stop rule(s)
```
