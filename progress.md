# Queue pc-team-forensics: progress

Updated 2026-12-24 19:11:59 PC time (19:11 UTC), runner pid 202572.

- `tfprep` done, exit 0 in 1 min
- `tfrun` running
- `tfread` pending
- `tfpr` pending

### tfrun

**168 of 270 battles** (62%), 0 failed. Running 29 min, 343 battles/h, about 18 min left (ends ~19:29 PC time). Last battle 2 min ago.
Skipped turns a battle: 163.8 overall, first 100 183.1, last 100 133.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 168 |
| `stall 30m` | halt | ok | last battle 2 min ago |

Stopping now would leave 102 battles unrun (about 18 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:41:41 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:41:41 start tfprep
18:41:44 progress pushed to origin claude/pc-team-forensics-progress (every 15 min)
18:42:37 tfprep exit=0 in 56 s
18:42:37 start tfrun
18:42:37 watching tfrun: 2 stop rule(s)
18:42:41 progress tfrun: 0/270 (0%) battles, 0 failed
```
