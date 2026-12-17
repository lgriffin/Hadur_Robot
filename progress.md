# Queue pc-locks88: progress

Updated 2026-12-17 03:50:03 PC time (03:50 UTC), runner pid 190284.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 0 min
- `lock` running
- `stage` pending
- `lock-wx` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed, 124 read back from an earlier run. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 67.16 | - | - | - | 36.3 |
| bb | 62 | 0 | 83.85 | +0.42 (31 robots) | ±0.08 | +0.31 .. +0.54 | 17.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun; every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 754 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 741 h before this step started: check it is not stale

### lock

**452 of 1152 battles** (39%), 0 failed. Running 13 min, 2050 battles/h, about 20 min left (ends ~04:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.9 overall, first 100 13.1, last 100 11.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 226 | 0 | 79.78 | - | - | - | 11.8 |
| aa | 226 | 0 | 79.88 | +0.00 (12 robots) | ±0.01 | -0.01 .. +0.01 | 12.1 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.10 pts over 12 robots; 1% band ±0.78 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 452 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.2 a battle over the last 24 (first 24: 13.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 700 battles unrun (about 20 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:42:30 watching lock: 4 stop rule(s)
19:47:37 STOP lock by rule skips 60 over 24: 88.2 a battle over the last 24 (first 24: 88.3); 25 battles fought and kept, 1127 battles left unrun (about 3.8 h)
19:47:46 lock exit=75 in 315 s (halted, skips 60 over 24)
19:47:48 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1908
19:47:52 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
03:34:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
03:34:52 start prep
03:34:54 progress pushed to origin claude/pc-locks88-progress (every 15 min)
03:36:39 prep exit=0 in 107 s
03:36:39 start livematch
03:36:39 watching livematch: 3 stop rule(s)
03:36:49 livematch exit=0 in 9 s
03:36:49 start lock
03:36:49 watching lock: 4 stop rule(s)
03:36:53 progress lock: 25/1152 (2%) battles, 0 failed, aa +0.02
```
