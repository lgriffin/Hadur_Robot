# Queue pc-melee-open: progress

Updated 2026-11-29 14:46:15 PC time (14:46 UTC), runner pid 100492.

- `moprep` done, exit 0 in 3 min
- `moaa` done, exit 0 in 26 min
- `mobb` done, exit 0 in 26 min
- `moml` running
- `mohd` skipped
- `moread` skipped
- `mopr` skipped

### mobb

**276 of 276 battles** (100%), 0 failed. Running 26 min, 648 battles/h, about 0 min left (ends ~14:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.5 overall, first 100 37.6, last 100 30.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 276 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### moml

**204 of 276 battles** (74%), 0 failed. Running 20 min, 620 battles/h, about 7 min left (ends ~14:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.8 overall, first 100 33.9, last 100 31.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 204 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 72 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
14:26:31 mobb exit=0 in 1533 s
14:26:31 start moml
14:26:31 watching moml: 2 stop rule(s)
14:32:10 progress moml: 48/276 (17%) battles, 509/h, ETA 27 min, 0 failed, skips 30.0/battle (last 100)
```
