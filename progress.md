# Queue pc-team-moves: progress

Updated 2026-12-01 11:34:19 PC time (11:34 UTC), runner pid 102592.

- `tvprep` done, exit 0 in 3 min
- `tvpmv` running
- `tvpmr` pending
- `tvpilot` pending
- `tvbb` pending
- `tvmv` pending
- `tvmr` pending
- `tvgate` pending
- `tvpr` pending

### tvpmv

**94 of 128 battles** (73%), 0 failed. Running 12 min, 466 battles/h, about 4 min left (ends ~11:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.1 overall, first 94 20.1, last 94 20.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 94 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 94 of 200 battles to read |

Stopping now would leave 34 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:19:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
11:19:11 start tvprep
11:19:14 progress pushed to origin claude/pc-team-moves-progress (every 15 min)
11:22:13 tvprep exit=0 in 181 s
11:22:13 start tvpmv
11:22:13 watching tvpmv: 3 stop rule(s)
11:23:13 progress tvpmv: 0/128 (0%) battles, 0 failed
```
