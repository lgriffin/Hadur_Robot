# Queue pc-transplant-2: progress

Updated 2026-12-16 23:01:23 PC time (23:01 UTC), runner pid 179652.

- `prep` done, exit 0 in 13 min
- `livematch` done, exit 0 in 21 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**7996 of 14016 battles** (57%), 0 failed, 7965 read back from an earlier run. Running 15 min, 122 battles/h, about 49.3 h left (ends ~00:19 PC time). Last battle 2 min ago.
Skipped turns a battle: 40.1 overall, first 31 40.1, last 31 40.1; engine disables 7.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 211 | 0 | 88.11 | - | - | - | 31.2 |
| aa | 203 | 0 | 88.00 | +0.06 (166 robots) | ±0.87 | -1.28 .. +1.40 | 26.3 |
| bm | 1337 | 0 | 90.42 | -0.80 (166 robots) | ±0.94 | -2.24 .. +0.64 | 32.1 |
| bb | 2164 | 0 | 92.11 | +2.36 (166 robots) | ±0.82 | +1.11 .. +3.61 | 0.9 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c +0.06 pts over 166 robots; 1% band ±0.82 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7996 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 5 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 2 min ago |

Stopping now would leave 6020 battles unrun (about 49.3 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 736 h before this step started: check it is not stale

### Queue log (last lines)

```
20:50:30 progress pilot: 733/400 (183%) battles, 1794/h, ETA -11 min, 0 failed, skips 38.8/battle (last 100), aa -0.26, hp +0.23, bm -2.22, bb +5.09
20:56:21 pilot exit=0 in 955 s
20:56:21 start scan
20:56:21 watching scan: 4 stop rule(s)
21:21:16 progress scan: 7625/14016 (54%) battles, 629/h, ETA 10.2 h, 0 failed, skips 20.9/battle (last 100), aa -0.19, bm -1.34, bb +0.72
21:51:30 progress scan: 7725/14016 (55%) battles, 198/h, ETA 31.8 h, 0 failed, skips 17.0/battle (last 100), aa +0.25, bm -0.85, bb +1.56
22:21:42 progress scan: 7786/14016 (56%) battles, 122/h, ETA 51.1 h, 0 failed, skips 25.7/battle (last 100), aa +0.27, bm -1.13, bb +1.85
22:46:06 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:46:06 skip prep (already exit=0)
22:46:06 skip livematch (already exit=0)
22:46:06 skip pilot (already exit=0)
22:46:06 start scan
22:46:06 watching scan: 4 stop rule(s)
22:46:17 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
22:48:10 progress scan: 7965/14016 (57%) battles, 0 failed, aa +0.18, bm -0.88, bb +2.27
```
