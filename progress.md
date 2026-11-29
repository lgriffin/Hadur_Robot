# Queue pc-melee-open: progress

Updated 2026-11-29 05:21:38 PC time (05:21 UTC), runner pid 95332.

- `moprep` done, exit 0 in 3 min
- `moaa` running
- `mobb` pending
- `moml` pending
- `mohd` pending
- `moread` pending
- `mopr` pending

### moaa

**125 of 276 battles** (45%), 0 failed. Running 12 min, 617 battles/h, about 15 min left (ends ~05:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 35.6 overall, first 100 35.7, last 100 35.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 125 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 151 battles unrun (about 15 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:06:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:06:33 start moprep
05:06:35 progress pushed to origin claude/pc-melee-open-progress (every 15 min)
05:09:29 moprep exit=0 in 176 s
05:09:29 start moaa
05:09:29 watching moaa: 2 stop rule(s)
05:09:33 progress moaa: 0/276 (0%) battles, 0 failed
```
