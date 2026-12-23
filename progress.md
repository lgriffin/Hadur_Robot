# Queue dry-grande: progress

Updated 2026-12-23 02:57:57 PC time (02:57 UTC), runner pid 15134.

- `prep` done, exit 0 in 2 min
- `livematch` failed, exit 3 in 5 min
- `lock` done, exit 0 in 6 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**4 of 4 battles** (100%), 0 failed. Running 5 min, 50 battles/h, about 0 min left (ends ~02:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 66.5 overall, first 4 66.5, last 4 66.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2 | 0 | 55.69 | - | - | - | 4.5 |
| bb | 2 | 0 | 82.12 | +0.04 (2 robots) | ±0.01 | +0.03 .. +0.06 | 128.5 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock

**4 of 4 battles** (100%), 0 failed. Running 6 min, 38 battles/h, about 0 min left (ends ~02:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 4 10.8, last 4 10.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1 | 0 | 60.36 | - | - | - | 11.0 |
| aa | 1 | 0 | 60.40 | +0.00 (1 robots) | - | - | 5.0 |
| gp | 1 | 0 | 76.99 | +0.01 (1 robots) | - | - | 13.0 |
| gm | 1 | 0 | 59.62 | -0.00 (1 robots) | - | - | 14.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.
A/A: aa - c +0.04 pts over 1 robots; 1% band ±11.68 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 4 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:51:42   livematch: - BeepBoop skips 128 turns a battle (at most 100.0)
02:51:42   livematch: 
02:51:42   livematch: Marginal:
02:51:42   livematch: 
02:51:42   livematch: - gap off live by +4.08 +- 16.70 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise
02:51:42   livematch: - BeepBoop off its live level by +3.62 +- 4.47 points: past the tolerance 3.0, but the 95% interval reaches it, so seed noise
02:51:42   livematch: 
02:51:42 start lock
02:51:42 watching lock: 4 stop rule(s)
02:57:57 lock exit=0 in 375 s
02:57:57 start gate
02:57:57 gate exit=0 in 0 s
02:57:57 start pr
02:57:57 pr exit=0 in 0 s
02:57:57 ALLDONE
```
