# Queue pc-dd19c: progress

Updated 2026-12-29 00:30:57 PC time (00:30 UTC), runner pid 3040.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 16 min
- `scan` done, exit 0 in 23 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 906 battles/h, about 0 min left (ends ~00:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.0, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.87 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.77 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.46 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1038 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1025 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 23 min, 378 battles/h, about 0 min left (ends ~00:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.3 overall, first 100 11.6, last 100 10.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 59.64 | - | - | - | 11.6 |
| aa | 48 | 0 | 59.02 | -0.62 (1 robots) | - | - | 10.9 |
| lc | 48 | 0 | 61.62 | +2.28 (1 robots) | - | - | 11.5 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.62 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 10.8 a battle over the last 24 (first 24: 12.4) |
| `stall 60m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:48:55 progress pushed to origin claude/pc-dd19c-progress (every 15 min)
23:51:32 prep exit=0 in 159 s
23:51:32 start livematch
23:51:32 watching livematch: 3 stop rule(s)
23:51:53 progress livematch: 7/248 (3%) battles, 1193/h, ETA 12 min, 0 failed, skips 9.0/battle (last 100), bb +0.15
00:07:57 livematch exit=0 in 985 s
00:07:57 start scan
00:07:57 watching scan: 4 stop rule(s)
00:22:06 progress scan: 94/144 (65%) battles, 399/h, ETA 8 min, 0 failed, skips 11.7/battle (last 100), aa -0.65, lc +3.38
00:30:49 scan exit=0 in 1372 s
00:30:49 start read
00:30:51 read exit=0 in 1 s
00:30:51 start pr
00:30:57 pr exit=0 in 5 s
00:30:57 ALLDONE
```
