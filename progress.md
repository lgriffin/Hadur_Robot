# Queue pc-plan-screen: progress

Updated 2026-12-07 19:01:45 PC time (19:01 UTC), runner pid 131864.

- `prep` pending
- `livematch` pending
- `pilot` pending
- `learner` pending
- `field` pending
- `read` pending
- `pr` pending

### Queue log (last lines)

```
00:28:11 start livematch
00:28:11 watching livematch: 3 stop rule(s)
00:28:51 progress livematch: 18/124 (15%) battles, 1649/h, ETA 4 min, 0 failed, skips 5.1/battle (last 100), bb +0.23
00:36:07 livematch exit=0 in 475 s
00:36:07 start pilot
00:36:07 watching pilot: 4 stop rule(s)
00:59:08 progress pilot: 671/672 (100%) battles, 1748/h, ETA 0 min, 0 failed, skips 10.7/battle (last 100), aa +0.55, pla -4.03, plb -5.11, plc -4.65, pld -4.05, ple -3.58
00:59:44 pilot exit=3 in 1417 s
00:59:46 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1255
00:59:46 skip learner (after pilot, which has not finished exit=0)
00:59:46 skip field (after learner, which has not finished exit=0)
00:59:46 skip read (after field, which has not finished exit=0)
00:59:46 skip pr (after read, which has not finished exit=0)
00:59:46 ALLDONE
19:01:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
```
