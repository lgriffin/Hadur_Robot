# Queue pc-team-open: progress

Updated 2026-12-29 19:04:17 PC time (19:04 UTC), runner pid 26660.

- `topprep` done, exit 0 in 3 min
- `tooa` running
- `toaa` pending
- `togate` pending
- `topr` pending

### tooa

**120 of 120 battles** (100%), 0 failed. Running 13 min, 575 battles/h, about 0 min left (ends ~19:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 3.0 overall, first 100 3.0, last 100 3.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 120 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 120 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:49:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:49:11 start topprep
18:49:14 progress pushed to origin claude/pc-team-open-progress (every 15 min)
18:51:46 topprep exit=0 in 155 s
18:51:46 start tooa
18:51:46 watching tooa: 3 stop rule(s)
18:52:12 progress tooa: 0/120 (0%) battles, 0 failed
```
