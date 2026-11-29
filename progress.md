# Queue pc-melee-open: progress

Updated 2026-11-29 05:51:50 PC time (05:51 UTC), runner pid 95332.

- `moprep` done, exit 0 in 3 min
- `moaa` done, exit 0 in 26 min
- `mobb` running
- `moml` pending
- `mohd` pending
- `moread` pending
- `mopr` pending

### moaa

**276 of 276 battles** (100%), 0 failed. Running 26 min, 649 battles/h, about 0 min left (ends ~05:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.9 overall, first 100 35.7, last 100 32.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 276 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### mobb

**161 of 276 battles** (58%), 0 failed. Running 17 min, 574 battles/h, about 12 min left (ends ~06:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 35.0 overall, first 100 36.5, last 100 35.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 161 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 115 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:06:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:06:33 start moprep
05:06:35 progress pushed to origin claude/pc-melee-open-progress (every 15 min)
05:09:29 moprep exit=0 in 176 s
05:09:29 start moaa
05:09:29 watching moaa: 2 stop rule(s)
05:09:33 progress moaa: 0/276 (0%) battles, 0 failed
05:35:01 moaa exit=0 in 1531 s
05:35:01 start mobb
05:35:01 watching mobb: 2 stop rule(s)
05:39:45 progress mobb: 36/276 (13%) battles, 455/h, ETA 32 min, 0 failed, skips 34.9/battle (last 100)
```
