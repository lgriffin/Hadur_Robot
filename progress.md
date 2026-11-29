# Queue pc-team-family: progress

Updated 2026-11-29 06:41:10 PC time (06:41 UTC), runner pid 84900.

- `tfprep` done, exit 0 in 3 min
- `tfpfn` done, exit 0 in 16 min
- `tfpfd` running
- `tfpilot` pending
- `tfbb` pending
- `tffn` pending
- `tffd` pending
- `tfgate` pending
- `tfpr` pending

### tfpfn

**128 of 128 battles** (100%), 0 failed. Running 16 min, 477 battles/h, about 0 min left (ends ~06:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 28.0 overall, first 100 31.2, last 100 25.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tfpfd

**82 of 128 battles** (64%), 0 failed. Running 11 min, 436 battles/h, about 6 min left (ends ~06:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.6 overall, first 82 26.6, last 82 26.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 82 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 82 of 200 battles to read |

Stopping now would leave 46 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:10:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
06:10:57 start tfprep
06:11:00 progress pushed to origin claude/pc-team-family-progress (every 15 min)
06:13:48 tfprep exit=0 in 170 s
06:13:48 start tfpfn
06:13:48 watching tfpfn: 3 stop rule(s)
06:13:59 progress tfpfn: 0/128 (0%) battles, 0 failed
06:29:53 tfpfn exit=0 in 965 s
06:29:53 start tfpfd
06:29:53 watching tfpfd: 3 stop rule(s)
```
