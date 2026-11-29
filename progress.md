# Queue pc-team-family: progress

Updated 2026-11-29 06:26:04 PC time (06:26 UTC), runner pid 84900.

- `tfprep` done, exit 0 in 3 min
- `tfpfn` running
- `tfpfd` pending
- `tfpilot` pending
- `tfbb` pending
- `tffn` pending
- `tffd` pending
- `tfgate` pending
- `tfpr` pending

### tfpfn

**96 of 128 battles** (75%), 0 failed. Running 12 min, 470 battles/h, about 4 min left (ends ~06:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.3 overall, first 96 32.3, last 96 32.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 96 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 96 of 200 battles to read |

Stopping now would leave 32 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:10:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
06:10:57 start tfprep
06:11:00 progress pushed to origin claude/pc-team-family-progress (every 15 min)
06:13:48 tfprep exit=0 in 170 s
06:13:48 start tfpfn
06:13:48 watching tfpfn: 3 stop rule(s)
06:13:59 progress tfpfn: 0/128 (0%) battles, 0 failed
```
