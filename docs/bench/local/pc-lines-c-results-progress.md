# Queue pc-lines-c: progress

Updated 2026-12-20 12:17:25 PC time (12:17 UTC), runner pid 190268.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~12:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.8, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.98 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.95 | +0.33 (31 robots) | ±0.06 | +0.25 .. +0.41 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 834 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 821 h before this step started: check it is not stale

### scan

**502 of 576 battles** (87%), 0 failed. Running 5 min, 5486 battles/h, about 1 min left (ends ~12:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.1 overall, first 100 18.9, last 100 19.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 167 | 0 | 94.67 | - | - | - | 14.6 |
| aa | 166 | 0 | 94.78 | +0.11 (8 robots) | ±0.32 | -0.38 .. +0.61 | 15.2 |
| ln | 169 | 0 | 95.88 | +1.16 (8 robots) | ±0.16 | +0.92 .. +1.40 | 27.3 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c +0.11 pts over 8 robots; 1% band ±0.90 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 502 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 21.3 a battle over the last 24 (first 24: 22.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 74 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:56:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
11:56:15 start prep
11:56:17 progress pushed to origin claude/pc-lines-c-progress (every 15 min)
11:58:07 prep exit=0 in 112 s
11:58:07 start livematch
11:58:07 watching livematch: 3 stop rule(s)
11:58:16 progress livematch: 0/248 (0%) battles, 0 failed
12:11:55 livematch exit=0 in 827 s
12:11:55 start scan
12:11:55 watching scan: 4 stop rule(s)
```
