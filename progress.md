# Queue pc-dg-pair-2: progress

Updated 2026-12-19 20:16:31 PC time (20:16 UTC), runner pid 188440.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 14 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~20:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 7.3, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.59 | - | - | - | 11.9 |
| bb | 124 | 0 | 83.85 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 818 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 805 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 14 min, 315 battles/h, about 0 min left (ends ~20:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 25.7 overall, first 72 25.7, last 72 25.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 54.17 | - | - | - | 14.5 |
| aa | 24 | 0 | 54.52 | +0.35 (1 robots) | - | - | 14.1 |
| dp | 24 | 0 | 68.02 | +13.68 (1 robots) | - | - | 48.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.35 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 23.3 a battle over the last 24 (first 24: 27.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:47:01 start prep
19:47:05 progress pushed to origin claude/pc-dg-pair-2-progress (every 15 min)
19:48:52 prep exit=0 in 110 s
19:48:52 start livematch
19:48:52 watching livematch: 3 stop rule(s)
19:49:02 progress livematch: 0/248 (0%) battles, 0 failed
20:02:41 livematch exit=0 in 828 s
20:02:41 start scan
20:02:41 watching scan: 4 stop rule(s)
20:16:22 scan exit=0 in 821 s
20:16:22 start read
20:16:24 read exit=0 in 1 s
20:16:24 start pr
20:16:31 pr exit=0 in 6 s
20:16:31 ALLDONE
```
