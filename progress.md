# Queue pc-transplant-2: progress

Updated 2026-12-18 19:10:11 PC time (19:10 UTC), runner pid 73252.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `pilot` done, exit 0 in 16 min
- `scan` done, exit 0 in 5.1 h
- `read` failed, exit 1 in 0 min
- `pr` skipped

### Queue log (last lines)

```
03:09:06 progress scan: 13248/14016 (95%) battles, 1624/h, ETA 28 min, 2 failed, skips 42.5/battle (last 100), aa -0.23, bm +0.20, bb +2.66
03:39:27 progress scan: 14009/14016 (100%) battles, 1504/h, ETA 0 min, 4 failed, skips 19.4/battle (last 100), aa -0.21, bm +0.21, bb +2.67
04:09:39 progress scan: 14012/14016 (100%) battles, 6/h, ETA 40 min, 6 failed, skips 19.4/battle (last 100), aa -0.21, bm +0.21, bb +2.67
04:39:00 scan exit=0 in 18188 s
04:39:00 start read
04:40:09 read exit=1 in 68 s
04:40:09 skip pr (after read, which has not finished exit=0)
04:40:09 ALLDONE
18:53:14 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
18:53:14 start read
18:53:17 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
18:53:21 read exit=1 in 6 s
18:53:21 skip pr (after read, which has not finished exit=0)
18:53:21 ALLDONE
19:10:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
```
