# Queue pc-transplant-2: progress

Updated 2026-12-17 12:23:57 PC time (12:23 UTC), runner pid 189084.

- `prep` pending
- `livematch` pending
- `pilot` pending
- `scan` pending
- `read` pending
- `pr` pending

### Queue log (last lines)

```
04:13:54 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
04:15:09 prep exit=0 in 77 s
04:15:09 start livematch
04:15:09 watching livematch: 3 stop rule(s)
04:15:19 livematch exit=0 in 9 s
04:15:19 start pilot
04:15:19 watching pilot: 3 stop rule(s)
04:15:53 progress pilot: 519/400 (130%) battles, 1995/h, ETA -4 min, 0 failed, skips 19.5/battle (last 100), aa +0.03, hp +0.16, bm -6.31, bb +6.69
04:26:20 pilot exit=1 in 660 s
04:26:22 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1971
04:26:22 skip scan (after pilot, which has not finished exit=0)
04:26:22 skip read (after scan, which has not finished exit=0)
04:26:22 skip pr (after read, which has not finished exit=0)
04:26:22 ALLDONE
12:23:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
```
