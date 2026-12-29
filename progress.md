# Queue pc-melee-sweep2: progress

Updated 2026-12-29 17:13:30 PC time (17:13 UTC), runner pid 24360.

- `sxprep` done, exit 0 in 3 min
- `sxaa` running
- `sxbb` pending
- `sxrsw` pending
- `sxread` pending
- `sxpr` pending

### sxaa

**336 of 368 battles** (91%), 0 failed. Running 42 min, 480 battles/h, about 4 min left (ends ~17:17 PC time). Last battle 1 min ago.
Skipped turns a battle: 34.0 overall, first 100 35.1, last 100 33.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 336 |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 32 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:28:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
16:28:11 start sxprep
16:28:14 progress pushed to origin claude/pc-melee-sweep2-progress (every 15 min)
16:31:28 sxprep exit=0 in 196 s
16:31:28 start sxaa
16:31:28 watching sxaa: 2 stop rule(s)
16:32:13 progress sxaa: 0/368 (0%) battles, 0 failed
17:02:25 progress sxaa: 216/368 (59%) battles, 419/h, ETA 22 min, 0 failed, skips 34.0/battle (last 100)
```
