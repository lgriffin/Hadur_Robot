# Queue pc-team-forensics: progress

Updated 2026-12-24 18:56:50 PC time (18:56 UTC), runner pid 202572.

- `tfprep` done, exit 0 in 1 min
- `tfrun` running
- `tfread` pending
- `tfpr` pending

### tfrun

**75 of 270 battles** (28%), 0 failed. Running 14 min, 317 battles/h, about 37 min left (ends ~19:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 203.1 overall, first 75 203.1, last 75 203.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 75 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 195 battles unrun (about 37 min); every battle already fought is kept and a rerun resumes from it.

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
