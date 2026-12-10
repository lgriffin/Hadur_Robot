# Queue pc-melee-silence: progress

Updated 2026-12-10 07:29:45 PC time (07:29 UTC), runner pid 27052.

- `slprep` done, exit 0 in 3 min
- `slaa` done, exit 0 in 12 min
- `slbb` running
- `slqh` pending
- `slqr` pending
- `slread` pending
- `slpr` pending

### slaa

**96 of 96 battles** (100%), 0 failed. Running 12 min, 500 battles/h, about 0 min left (ends ~07:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.4 overall, first 96 32.4, last 96 32.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 96 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### slbb

**0 of 96 battles** (0%), 0 failed. Running 1 min. Last battle 1 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 0 |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 96 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:14:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:14:38 start slprep
07:14:40 progress pushed to origin claude/pc-melee-silence-progress (every 15 min)
07:17:34 slprep exit=0 in 176 s
07:17:34 start slaa
07:17:34 watching slaa: 2 stop rule(s)
07:17:39 progress slaa: 0/96 (0%) battles, 0 failed
07:29:05 slaa exit=0 in 690 s
07:29:05 start slbb
07:29:05 watching slbb: 2 stop rule(s)
```
