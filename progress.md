# Queue pc-transplant-2: progress

Updated 2026-12-18 00:06:08 PC time (00:06 UTC), runner pid 173856.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**8026 of 14016 battles** (57%), 0 failed, 6997 read back from an earlier run. Running 30 min, 2058 battles/h, about 2.9 h left (ends ~03:00 PC time). Last battle -0 min ago.
Skipped turns a battle: 19.4 overall, first 100 21.1, last 100 20.1; engine disables 48.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 514 | 0 | 86.38 | - | - | - | 19.7 |
| aa | 514 | 0 | 86.52 | -0.02 (243 robots) | ±0.39 | -0.62 .. +0.58 | 19.2 |
| bm | 3503 | 0 | 86.92 | +0.29 (243 robots) | ±0.61 | -0.65 .. +1.22 | 24.4 |
| bb | 3495 | 0 | 89.38 | +2.89 (243 robots) | ±0.65 | +1.90 .. +3.89 | 1.4 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c -0.02 pts over 243 robots; 1% band ±0.52 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 8026 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 20.0 a battle over the last 200 (first 200: 20.0) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 5990 battles unrun (about 2.9 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 761 h before this step started: check it is not stale

### Queue log (last lines)

```
20:30:34 progress scan: 13416/14016 (96%) battles, 1324/h, ETA 27 min, 6 failed, skips 22.0/battle (last 100), aa -0.09, bm +0.36, bb +2.83
21:00:45 progress scan: 14012/14016 (100%) battles, 1184/h, ETA 0 min, 8 failed, skips 15.2/battle (last 100), aa -0.11, bm +0.35, bb +2.81
21:30:55 progress scan: 14013/14016 (100%) battles, 2/h, ETA 1.5 h, 9 failed, skips 15.2/battle (last 100), aa -0.11, bm +0.35, bb +2.81
21:34:57 STOP scan by rule stall 30m: last battle 31 min ago; 14013 battles fought and kept, 3 battles left unrun (about 0 min)
21:34:59 scan exit=75 in 31160 s (halted, stall 30m)
21:35:01 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2048
21:35:01 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
23:35:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:35:52 skip prep (already exit=0)
23:35:52 skip livematch (already exit=0)
23:35:52 skip pilot (already exit=0)
23:35:52 start scan
23:35:52 watching scan: 4 stop rule(s)
23:35:54 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
23:36:54 progress scan: 7016/14016 (50%) battles, 0 failed, aa -0.35, bm -0.47, bb -0.24
```
