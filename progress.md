# Queue pc-melee-open: progress

Updated 2026-11-29 14:16:03 PC time (14:16 UTC), runner pid 100492.

- `moprep` done, exit 0 in 3 min
- `moaa` done, exit 0 in 26 min
- `mobb` running
- `moml` skipped
- `mohd` skipped
- `moread` skipped
- `mopr` skipped

### mobb

**138 of 276 battles** (50%), 0 failed. Running 15 min, 548 battles/h, about 15 min left (ends ~14:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 36.0 overall, first 100 37.6, last 100 34.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 138 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 138 battles unrun (about 15 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
14:00:57 start mobb
14:00:57 watching mobb: 2 stop rule(s)
14:00:59 progress pushed to origin claude/pc-melee-open-progress (every 15 min)
14:01:57 progress mobb: 6/276 (2%) battles, 358/h, ETA 45 min, 0 failed, skips 64.7/battle (last 100)
```
