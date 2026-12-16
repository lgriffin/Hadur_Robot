# Queue pc-locks88: progress

Updated 2026-12-16 19:47:52 PC time (19:47 UTC), runner pid 173652.

- `prep` done, exit 0 in 11 min
- `livematch` done, exit 0 in 22 min
- `lock` halted, exit 75 in 5 min, HALTED by skips 60 over 24: 88.2 a battle over the last 24 (first 24: 88.3)
- `stage` pending
- `lock-wx` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 22 min, 337 battles/h, about 0 min left (ends ~19:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.7 overall, first 100 19.7, last 100 27.3; engine disables 16.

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

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 746 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 733 h before this step started: check it is not stale

### lock

**25 of 1152 battles** (2%), 0 failed. Running 5 min, 285 battles/h, about 4.0 h left (ends ~23:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 85.2 overall, first 25 85.2, last 25 85.2; engine disables 5.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 12 | 0 | 75.65 | - | - | - | 74.2 |
| aa | 13 | 0 | 77.09 | +0.02 (7 robots) | ±0.03 | -0.03 .. +0.07 | 95.4 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +2.47 pts over 7 robots; 1% band ±3.37 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 25 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | TRIPPED | 88.2 a battle over the last 24 (first 24: 88.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1127 battles unrun (about 4.0 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:09:08 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:09:13 start prep
19:09:54 progress pushed to origin claude/pc-locks88-progress (every 15 min)
19:20:26 prep exit=0 in 672 s
19:20:26 start livematch
19:20:26 watching livematch: 3 stop rule(s)
19:21:16 progress livematch: 0/124 (0%) battles, 0 failed
19:42:30 livematch exit=0 in 1324 s
19:42:30 start lock
19:42:30 watching lock: 4 stop rule(s)
19:47:37 STOP lock by rule skips 60 over 24: 88.2 a battle over the last 24 (first 24: 88.3); 25 battles fought and kept, 1127 battles left unrun (about 3.8 h)
19:47:46 lock exit=75 in 315 s (halted, skips 60 over 24)
19:47:48 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1908
19:47:52 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
```
