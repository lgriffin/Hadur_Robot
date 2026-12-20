# Queue pc-dg-cap2: progress

Updated 2026-12-20 20:06:35 PC time (20:06 UTC), runner pid 168420.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 17 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### scan

**72 of 72 battles** (100%), 0 failed, 16 read back from an earlier run. Running 17 min, 198 battles/h, about 0 min left (ends ~20:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.2 overall, first 56 9.2, last 56 9.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 67.39 | - | - | - | 7.9 |
| aa | 24 | 0 | 67.72 | +0.34 (1 robots) | - | - | 9.4 |
| dq | 24 | 0 | 74.67 | +7.11 (1 robots) | - | - | 87.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.34 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 100 over 16 arms c aa` | halt | ok | 12.4 a battle over the last 16 (first 16: 1.8) |
| `skips 200 over 8 arms dq` | halt | ok | 12.4 a battle over the last 8 (first 8: 12.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:57:06 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2276
16:57:06 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
19:49:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:49:24 skip prep (already exit=0)
19:49:24 skip livematch (already exit=0)
19:49:24 start scan
19:49:24 watching scan: 5 stop rule(s)
19:49:26 progress pushed to origin claude/pc-dg-cap2-progress (every 15 min)
19:50:24 progress scan: 16/72 (22%) battles, 0 failed
20:06:24 scan exit=0 in 1019 s
20:06:24 start read
20:06:26 read exit=0 in 2 s
20:06:26 start pr
20:06:35 pr exit=0 in 8 s
20:06:35 ALLDONE
```
