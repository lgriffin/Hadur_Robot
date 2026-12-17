# Queue pc-locks90: progress

Updated 2026-12-17 22:58:21 PC time (22:58 UTC), runner pid 186964.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-ky` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 877 battles/h, about 0 min left (ends ~22:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.4, last 100 10.1; engine disables 11.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.73 | - | - | - | 20.7 |
| bb | 62 | 0 | 83.87 | +0.33 (31 robots) | ±0.08 | +0.22 .. +0.45 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 773 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 760 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 30 min, 2496 battles/h, about 0 min left (ends ~22:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.2 overall, first 100 18.1, last 100 18.4; engine disables 173.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 80.17 | - | - | - | 19.4 |
| aa | 624 | 0 | 79.99 | -0.00 (13 robots) | ±0.00 | -0.01 .. +0.00 | 19.0 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.19 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.7 a battle over the last 24 (first 24: 20.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ky

**177 of 192 battles** (92%), 0 failed, 96 read back from an earlier run. Running 1 min, 4246 battles/h, about 0 min left (ends ~22:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.7 overall, first 81 22.7, last 81 22.7; engine disables 10.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 88.75 | - | - | - | 22.2 |
| ky | 81 | 0 | 91.84 | +0.01 (2 robots) | ±0.00 | +0.00 .. +0.01 | 22.7 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 177 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 22.1 a battle over the last 24 (first 24: 24.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 15 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:16:51 start prep
22:16:56 progress pushed to origin claude/pc-locks90-progress (every 15 min)
22:18:33 prep exit=0 in 101 s
22:18:33 start livematch
22:18:33 watching livematch: 3 stop rule(s)
22:18:52 progress livematch: 2/124 (2%) battles, 375/h, ETA 20 min, 0 failed, skips 0.5/battle (last 100)
22:27:02 livematch exit=0 in 508 s
22:27:02 start lock
22:27:02 watching lock: 4 stop rule(s)
22:49:14 progress lock: 960/1248 (77%) battles, 2594/h, ETA 7 min, 0 failed, skips 17.9/battle (last 100), aa -0.00
22:57:09 lock exit=0 in 1806 s
22:57:09 start stage
22:57:12 stage exit=0 in 3 s
22:57:12 start lock-ky
22:57:12 watching lock-ky: 4 stop rule(s)
```
