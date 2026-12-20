# Queue pc-dg-cap2: progress

Updated 2026-12-20 20:04:31 PC time (20:04 UTC), runner pid 168420.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**64 of 72 battles** (89%), 0 failed, 16 read back from an earlier run. Running 15 min, 191 battles/h, about 3 min left (ends ~20:07 PC time). Last battle 1 min ago.
Skipped turns a battle: 8.7 overall, first 48 8.7, last 48 8.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 20 | 0 | 67.28 | - | - | - | 6.8 |
| aa | 22 | 0 | 67.21 | -0.06 (1 robots) | - | - | 9.1 |
| dq | 22 | 0 | 74.71 | +7.47 (1 robots) | - | - | 94.4 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.06 pts over 1 robots; 1% band ±2.55 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 100 over 16 arms c aa` | halt | ok | 12.8 a battle over the last 16 (first 16: 1.8) |
| `skips 200 over 8 arms dq` | halt | waiting | 6 of 8 battles to read |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 8 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:26:44 progress livematch: 0/248 (0%) battles, 0 failed
16:40:32 livematch exit=0 in 836 s
16:40:32 start scan
16:40:32 watching scan: 5 stop rule(s)
16:57:01 STOP scan by rule skips 60 over 16 arms c aa: 60.1 a battle over the last 16 (first 16: 36.8); 53 battles fought and kept, 19 battles left unrun (about 6 min)
16:57:02 scan exit=75 in 989 s (halted, skips 60 over 16 arms c aa)
16:57:06 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2276
16:57:06 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
19:49:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:49:24 skip prep (already exit=0)
19:49:24 skip livematch (already exit=0)
19:49:24 start scan
19:49:24 watching scan: 5 stop rule(s)
19:49:26 progress pushed to origin claude/pc-dg-cap2-progress (every 15 min)
19:50:24 progress scan: 16/72 (22%) battles, 0 failed
```
