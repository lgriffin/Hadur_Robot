# Queue pc-transplant-2: progress

Updated 2026-12-16 23:16:32 PC time (23:16 UTC), runner pid 179652.

- `prep` done, exit 0 in 13 min
- `livematch` done, exit 0 in 21 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**8014 of 14016 battles** (57%), 0 failed, 7965 read back from an earlier run. Running 30 min, 98 battles/h, about 61.2 h left (ends ~12:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 50.9 overall, first 49 50.9, last 49 50.9; engine disables 11.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 214 | 0 | 88.02 | - | - | - | 30.9 |
| aa | 211 | 0 | 87.97 | +0.09 (169 robots) | ±0.87 | -1.23 .. +1.42 | 25.5 |
| bm | 1342 | 0 | 90.38 | -0.88 (168 robots) | ±0.96 | -2.35 .. +0.59 | 32.9 |
| bb | 2166 | 0 | 92.11 | +2.51 (169 robots) | ±0.83 | +1.24 .. +3.78 | 0.9 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c +0.09 pts over 169 robots; 1% band ±0.81 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 8014 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 8 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6002 battles unrun (about 61.2 h); every battle already fought is kept and a rerun resumes from it.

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
