# Queue pc-team-anatomy: progress

Updated 2026-12-10 03:31:05 PC time (03:31 UTC), runner pid 156276.

- `taprep` done, exit 0 in 1 min
- `tahad` running
- `taogi` pending
- `taread` pending
- `tapr` pending

### tahad

**163 of 540 battles** (30%), 0 failed. Running 29 min, 332 battles/h, about 1.1 h left (ends ~04:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.3 overall, first 100 1.8, last 100 0.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 163 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 163 of 200 battles to read |

Stopping now would leave 377 battles unrun (about 1.1 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:00:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
03:00:48 start taprep
03:00:50 progress pushed to origin claude/pc-team-anatomy-progress (every 15 min)
03:01:36 taprep exit=0 in 47 s
03:01:36 start tahad
03:01:36 watching tahad: 3 stop rule(s)
03:01:49 progress tahad: 0/540 (0%) battles, 0 failed
```
