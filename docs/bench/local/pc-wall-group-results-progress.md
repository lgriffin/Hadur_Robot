# Queue pc-wall-group: progress

Updated 2027-01-01 19:22:14 PC time (19:22 UTC), runner pid 20104.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**3072 of 3072 battles** (100%), 0 failed, 2871 read back from an earlier run. Running 4 min, 2983 battles/h, about 0 min left (ends ~19:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.4 overall, first 100 27.0, last 100 18.0; engine disables 20.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1024 | 0 | 91.25 | - | - | - | 20.6 |
| aa | 1024 | 0 | 91.38 | +0.13 (64 robots) | ±0.16 | -0.11 .. +0.37 | 20.9 |
| wg | 1024 | 0 | 92.23 | +0.91 (64 robots) | ±0.37 | +0.35 .. +1.47 | 21.7 |

APS = mean difference over the robots read x 64 panel robots / 64 pairings.
A/A: aa - c +0.13 pts over 64 robots; 1% band ±0.36 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3072 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 16 arms wg` | halt | ok | 18.2 a battle over the last 16 (first 16: 30.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:36:40 livematch exit=0 in 795 s
07:36:40 start scan
07:36:40 watching scan: 4 stop rule(s)
07:53:49 progress scan: 1337/3072 (44%) battles, 4680/h, ETA 22 min, 0 failed, skips 18.3/battle (last 100), aa +0.02, wg +0.77
08:14:04 STOP scan by rule skips 60 over 16 arms wg: 66.7 a battle over the last 16 (first 16: 16.9); 2871 battles fought and kept, 201 battles left unrun (about 3 min)
08:14:04 scan exit=75 in 2244 s (halted, skips 60 over 16 arms wg)
08:14:06 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/3521
08:14:06 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
19:18:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:18:11 skip prep (already exit=0)
19:18:11 skip livematch (already exit=0)
19:18:11 start scan
19:18:11 watching scan: 4 stop rule(s)
19:18:14 progress pushed to origin claude/pc-wall-group-progress (every 15 min)
19:19:12 progress scan: 2909/3072 (95%) battles, 2265/h, ETA 4 min, 0 failed, skips 26.7/battle (last 100), aa +0.13, wg +0.92
```
