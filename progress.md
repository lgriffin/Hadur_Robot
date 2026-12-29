# Queue pc-melee-sweep2: progress

Updated 2026-12-29 17:28:36 PC time (17:28 UTC), runner pid 24360.

- `sxprep` done, exit 0 in 3 min
- `sxaa` done, exit 0 in 46 min
- `sxbb` running
- `sxrsw` pending
- `sxread` pending
- `sxpr` pending

### sxaa

**368 of 368 battles** (100%), 0 failed. Running 46 min, 483 battles/h, about 0 min left (ends ~17:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.8 overall, first 100 35.1, last 100 33.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 368 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### sxbb

**88 of 368 battles** (24%), 0 failed. Running 11 min, 463 battles/h, about 36 min left (ends ~18:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.4 overall, first 88 33.4, last 88 33.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 88 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 280 battles unrun (about 36 min); every battle already fought is kept and a rerun resumes from it.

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
17:17:11 sxaa exit=0 in 2743 s
17:17:11 start sxbb
17:17:11 watching sxbb: 2 stop rule(s)
```
