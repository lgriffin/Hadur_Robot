# Queue pc-transplant: progress

Updated 2026-12-07 19:18:14 PC time (19:18 UTC), runner pid 134896.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `pilot` done, exit 0 in 1.1 h
- `scan` running
- `read` pending
- `pr` pending

### scan

**8281 of 12258 battles** (68%), 0 failed, 8159 read back from an earlier run. Running 7 min, 1039 battles/h, about 3.8 h left (ends ~23:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 28.6 overall, first 100 30.6, last 100 29.8; engine disables 22.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 91.32 | - | - | - | 31.9 |
| aa | 60 | 0 | 90.31 | -0.99 (58 robots) | ±1.06 | -2.60 .. +0.63 | 25.3 |
| hp | 2042 | 0 | 90.76 | -0.53 (58 robots) | ±0.89 | -1.90 .. +0.83 | 28.2 |
| bm | 2040 | 0 | 89.50 | -1.06 (58 robots) | ±1.27 | -3.00 .. +0.88 | 32.0 |
| mb | 2039 | 0 | 89.06 | -1.19 (58 robots) | ±1.47 | -3.44 .. +1.06 | 30.2 |
| bb | 2038 | 0 | 92.11 | +0.82 (58 robots) | ±1.11 | -0.89 .. +2.52 | 0.9 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.
A/A: aa - c -0.99 pts over 58 robots; 1% band ±1.51 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 8281 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 62 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3977 battles unrun (about 3.8 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 516 h before this step started: check it is not stale

### Queue log (last lines)

```
17:46:59 progress scan: 11434/12258 (93%) battles, 1226/h, ETA 40 min, 9 failed, skips 30.0/battle (last 100), aa +0.16, hp -0.04, bm -1.30, mb -1.73, bb +1.30
18:17:17 progress scan: 12030/12258 (98%) battles, 1176/h, ETA 12 min, 9 failed, skips 35.7/battle (last 100), aa +0.16, hp -0.02, bm -1.29, mb -1.75, bb +1.34
18:47:31 progress scan: 12253/12258 (100%) battles, 442/h, ETA 1 min, 9 failed, skips 18.1/battle (last 100), aa +0.14, hp -0.02, bm -1.30, mb -1.72, bb +1.34
19:01:35 STOP scan by rule stall 30m: last battle 30 min ago; 12253 battles fought and kept, 5 battles left unrun (about 0 min)
19:01:36 scan exit=75 in 36317 s (halted, stall 30m)
19:01:40 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1259
19:01:40 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
19:11:10 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:11:10 skip prep (already exit=0)
19:11:10 skip livematch (already exit=0)
19:11:10 skip pilot (already exit=0)
19:11:10 start scan
19:11:10 watching scan: 4 stop rule(s)
19:11:12 progress pushed to origin claude/pc-transplant-progress (every 15 min)
19:12:17 progress scan: 8159/12258 (67%) battles, 0 failed
```
