# Queue pc-dg-cap2: progress

Updated 2026-12-20 16:54:59 PC time (16:54 UTC), runner pid 141272.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1067 battles/h, about 0 min left (ends ~16:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.0, last 100 7.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.50 | - | - | - | 12.2 |
| bb | 124 | 0 | 84.04 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.0 |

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

**48 of 72 battles** (67%), 0 failed. Running 14 min, 199 battles/h, about 7 min left (ends ~17:02 PC time). Last battle 1 min ago.
Skipped turns a battle: 72.2 overall, first 48 72.2, last 48 72.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 67.40 | - | - | - | 41.9 |
| aa | 16 | 0 | 67.93 | +0.53 (1 robots) | - | - | 50.1 |
| dq | 16 | 0 | 74.04 | +6.38 (1 robots) | - | - | 124.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.53 pts over 1 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 16 arms c aa` | halt | ok | 55.2 a battle over the last 16 (first 16: 36.8) |
| `skips 150 over 8 arms dq` | halt | ok | 134.4 a battle over the last 8 (first 8: 115.0) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 24 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:24:43 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:24:43 start prep
16:24:45 progress pushed to origin claude/pc-dg-cap2-progress (every 15 min)
16:26:36 prep exit=0 in 112 s
16:26:36 start livematch
16:26:36 watching livematch: 3 stop rule(s)
16:26:44 progress livematch: 0/248 (0%) battles, 0 failed
16:40:32 livematch exit=0 in 836 s
16:40:32 start scan
16:40:32 watching scan: 5 stop rule(s)
```
