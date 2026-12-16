# Queue pc-transplant-2: progress

Updated 2026-12-16 23:31:42 PC time (23:31 UTC), runner pid 179652.

- `prep` done, exit 0 in 13 min
- `livematch` done, exit 0 in 21 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**8043 of 14016 battles** (57%), 0 failed, 7965 read back from an earlier run. Running 46 min, 94 battles/h, about 63.5 h left (ends ~15:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.2 overall, first 78 39.2, last 78 39.2; engine disables 14.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 222 | 0 | 87.86 | - | - | - | 30.1 |
| aa | 218 | 0 | 87.67 | +0.10 (175 robots) | ±0.83 | -1.18 .. +1.38 | 26.3 |
| bm | 1349 | 0 | 90.28 | -0.87 (174 robots) | ±0.93 | -2.29 .. +0.55 | 32.8 |
| bb | 2173 | 0 | 92.11 | +2.61 (175 robots) | ±0.81 | +1.37 .. +3.85 | 0.9 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c +0.10 pts over 175 robots; 1% band ±0.80 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 8043 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 16 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5973 battles unrun (about 63.5 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 736 h before this step started: check it is not stale

### Queue log (last lines)

```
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
23:17:32 progress scan: 8021/14016 (57%) battles, 112/h, ETA 53.5 h, 0 failed, skips 44.8/battle (last 100), aa +0.08, bm -0.87, bb +2.54
```
