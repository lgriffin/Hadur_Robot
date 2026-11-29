# Queue pc-melee-open: progress

Updated 2026-11-29 14:00:57 PC time (14:00 UTC), runner pid 100492.

- `moprep` done, exit 0 in 3 min
- `moaa` done, exit 0 in 26 min
- `mobb` failed, exit 1 in 36 min
- `moml` skipped
- `mohd` skipped
- `moread` skipped
- `mopr` skipped

### Queue log (last lines)

```
05:09:33 progress moaa: 0/276 (0%) battles, 0 failed
05:35:01 moaa exit=0 in 1531 s
05:35:01 start mobb
05:35:01 watching mobb: 2 stop rule(s)
05:39:45 progress mobb: 36/276 (13%) battles, 455/h, ETA 32 min, 0 failed, skips 34.9/battle (last 100)
06:09:57 progress mobb: 275/276 (100%) battles, 472/h, ETA 0 min, 0 failed, skips 28.2/battle (last 100)
06:10:52 mobb exit=1 in 2151 s
06:10:52 skip moml (after mobb, which has not finished exit=0)
06:10:52 skip mohd (after moml, which has not finished exit=0)
06:10:52 skip moread (after mohd, which has not finished exit=0)
06:10:52 skip mopr (after moread, which has not finished exit=0)
06:10:52 ALLDONE
14:00:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:00:57 skip moprep (already exit=0)
14:00:57 skip moaa (already exit=0)
```
