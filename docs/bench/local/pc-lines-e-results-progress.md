# Queue pc-lines-e: progress

Updated 2026-12-20 17:16:47 PC time (17:16 UTC), runner pid 191004.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1082 battles/h, about 0 min left (ends ~17:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.6, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.94 | - | - | - | 11.4 |
| bb | 124 | 0 | 84.40 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 839 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 826 h before this step started: check it is not stale

### scan

**368 of 432 battles** (85%), 0 failed. Running 4 min, 6152 battles/h, about 1 min left (ends ~17:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.3 overall, first 100 20.6, last 100 20.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 93.33 | - | - | - | 16.0 |
| aa | 124 | 0 | 93.18 | -0.15 (6 robots) | ±0.31 | -0.62 .. +0.32 | 16.1 |
| ln | 122 | 0 | 95.01 | +1.75 (6 robots) | ±0.53 | +0.93 .. +2.57 | 28.8 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c -0.15 pts over 6 robots; 1% band ±1.05 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 368 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 19.6 a battle over the last 24 (first 24: 23.2) |
| `skips 60 over 24 arms ln` | halt | ok | 28.8 a battle over the last 24 (first 24: 30.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 64 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:57:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:57:36 start prep
16:57:39 progress pushed to origin claude/pc-lines-e-progress (every 15 min)
16:59:25 prep exit=0 in 109 s
16:59:25 start livematch
16:59:25 watching livematch: 3 stop rule(s)
16:59:37 progress livematch: 2/248 (1%) battles, 594/h, ETA 25 min, 0 failed, skips 0.5/battle (last 100)
17:13:11 livematch exit=0 in 825 s
17:13:11 start scan
17:13:11 watching scan: 5 stop rule(s)
```
