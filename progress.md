# Queue pc-shield-hold: progress

Updated 2026-12-11 00:54:15 PC time (00:54 UTC), runner pid 153480.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `aajar` pending
- `pin` failed, exit 1 in 0 min
- `mid` skipped
- `tight` skipped
- `read` skipped
- `pr` skipped

### Queue log (last lines)

```
10:44:01 watching livematch: 3 stop rule(s)
10:44:36 progress livematch: 15/124 (12%) battles, 1573/h, ETA 4 min, 0 failed, skips 5.1/battle (last 100), bb +0.17
10:52:04 livematch exit=0 in 482 s
10:52:04 start pin
10:52:04 watching pin: 3 stop rule(s)
10:52:07 pin exit=1 in 3 s
10:52:10 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1376
10:52:10 skip mid (after pin, which has not finished exit=0)
10:52:10 skip tight (after mid, which has not finished exit=0)
10:52:10 skip read (after tight, which has not finished exit=0)
10:52:10 skip pr (after read, which has not finished exit=0)
10:52:10 ALLDONE
00:54:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:54:15 skip prep (already exit=0)
00:54:15 skip livematch (already exit=0)
```
