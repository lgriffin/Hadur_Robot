# Queue pc-mahrgf: progress

Updated 2026-12-15 13:28:19 PC time (13:28 UTC), runner pid 162068.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-gfm` done, exit 0 in 0 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 864 battles/h, about 0 min left (ends ~12:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.4 overall, first 100 2.6, last 100 2.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.48 | - | - | - | 4.6 |
| bb | 62 | 0 | 84.14 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.46 | 0.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 715 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 702 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 30 min, 2516 battles/h, about 0 min left (ends ~13:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.5 overall, first 100 4.8, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 80.00 | - | - | - | 8.5 |
| aa | 624 | 0 | 80.14 | +0.00 (13 robots) | ±0.00 | -0.01 .. +0.01 | 8.4 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.14 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.4 a battle over the last 24 (first 24: 3.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-gfm

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 0 min, 6137 battles/h, about 0 min left (ends ~13:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.9 overall, first 48 19.9, last 48 19.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 85.81 | - | - | - | 8.6 |
| gfm | 48 | 0 | 87.43 | +0.00 (1 robots) | - | - | 19.9 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 18.1 a battle over the last 24 (first 24: 21.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:57:54 livematch exit=0 in 516 s
12:57:54 start lock
12:57:54 watching lock: 4 stop rule(s)
13:20:38 progress lock: 996/1248 (80%) battles, 2629/h, ETA 6 min, 0 failed, skips 11.2/battle (last 100), aa +0.00
13:27:39 lock exit=0 in 1785 s
13:27:39 start stage
13:27:41 stage exit=0 in 1 s
13:27:41 start lock-gfm
13:27:41 watching lock-gfm: 4 stop rule(s)
13:28:09 lock-gfm exit=0 in 28 s
13:28:09 start gate
13:28:11 gate exit=0 in 2 s
13:28:11 start pr
13:28:19 pr exit=0 in 7 s
13:28:19 ALLDONE
```
