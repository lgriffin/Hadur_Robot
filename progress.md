# Queue pc-lines-zp: progress

Updated 2026-12-27 15:17:04 PC time (15:17 UTC), runner pid 52668.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 4 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1050 battles/h, about 0 min left (ends ~15:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.5, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.82 | - | - | - | 12.8 |
| bb | 124 | 0 | 83.75 | +0.33 (31 robots) | ±0.05 | +0.25 .. +0.41 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1005 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 992 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 4 min, 2237 battles/h, about 0 min left (ends ~15:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.3 overall, first 100 27.3, last 100 26.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 85.71 | - | - | - | 26.5 |
| aa | 48 | 0 | 85.97 | +0.26 (2 robots) | ±0.89 | -1.10 .. +1.62 | 25.4 |
| ln | 48 | 0 | 87.86 | +2.02 (2 robots) | ±0.35 | +1.48 .. +2.56 | 27.1 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.26 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 25.5 a battle over the last 24 (first 24: 28.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:56:48 start prep
14:56:50 progress pushed to origin claude/pc-lines-zp-progress (every 15 min)
14:58:54 prep exit=0 in 126 s
14:58:54 start livematch
14:58:54 watching livematch: 3 stop rule(s)
14:59:50 progress livematch: 32/248 (13%) battles, 2081/h, ETA 6 min, 0 failed, skips 7.1/battle (last 100), bb +0.25
15:13:04 livematch exit=0 in 850 s
15:13:04 start scan
15:13:04 watching scan: 4 stop rule(s)
15:16:56 scan exit=0 in 231 s
15:16:56 start read
15:16:57 read exit=0 in 0 s
15:16:57 start pr
15:17:04 pr exit=0 in 7 s
15:17:04 ALLDONE
```
