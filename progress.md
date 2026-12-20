# Queue pc-dg-cap2: progress

Updated 2026-12-20 16:57:06 PC time (16:57 UTC), runner pid 141272.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` halted, exit 75 in 16 min, HALTED by skips 60 over 16 arms c aa: 60.1 a battle over the last 16 (first 16: 36.8)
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

**53 of 72 battles** (74%), 0 failed. Running 16 min, 193 battles/h, about 6 min left (ends ~17:02 PC time). Last battle 1 min ago.
Skipped turns a battle: 72.0 overall, first 53 72.0, last 53 72.0; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 18 | 0 | 68.03 | - | - | - | 49.3 |
| aa | 19 | 0 | 68.33 | +0.30 (1 robots) | - | - | 49.2 |
| dq | 16 | 0 | 74.04 | +5.85 (1 robots) | - | - | 124.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.30 pts over 1 robots; 1% band ±2.72 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 53 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 16 arms c aa` | halt | TRIPPED | 60.1 a battle over the last 16 (first 16: 36.8) |
| `skips 150 over 8 arms dq` | halt | ok | 134.4 a battle over the last 8 (first 8: 115.0) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 19 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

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
16:57:01 STOP scan by rule skips 60 over 16 arms c aa: 60.1 a battle over the last 16 (first 16: 36.8); 53 battles fought and kept, 19 battles left unrun (about 6 min)
16:57:02 scan exit=75 in 989 s (halted, skips 60 over 16 arms c aa)
16:57:06 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2276
16:57:06 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
```
