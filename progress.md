# Queue pc-team-moves: progress

Updated 2026-12-01 11:49:26 PC time (11:49 UTC), runner pid 102592.

- `tvprep` done, exit 0 in 3 min
- `tvpmv` done, exit 0 in 16 min
- `tvpmr` running
- `tvpilot` pending
- `tvbb` pending
- `tvmv` pending
- `tvmr` pending
- `tvgate` pending
- `tvpr` pending

### tvpmv

**128 of 128 battles** (100%), 0 failed. Running 16 min, 481 battles/h, about 0 min left (ends ~11:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 100 19.3, last 100 15.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tvpmr

**78 of 128 battles** (61%), 0 failed. Running 11 min, 416 battles/h, about 7 min left (ends ~11:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 27.1 overall, first 78 27.1, last 78 27.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 78 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 78 of 200 battles to read |

Stopping now would leave 50 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:19:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
11:19:11 start tvprep
11:19:14 progress pushed to origin claude/pc-team-moves-progress (every 15 min)
11:22:13 tvprep exit=0 in 181 s
11:22:13 start tvpmv
11:22:13 watching tvpmv: 3 stop rule(s)
11:23:13 progress tvpmv: 0/128 (0%) battles, 0 failed
11:38:11 tvpmv exit=0 in 957 s
11:38:11 start tvpmr
11:38:11 watching tvpmr: 3 stop rule(s)
```
