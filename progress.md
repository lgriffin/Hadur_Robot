# Queue pc-team-anatomy: progress

Updated 2026-12-10 04:01:20 PC time (04:01 UTC), runner pid 156276.

- `taprep` done, exit 0 in 1 min
- `tahad` running
- `taogi` pending
- `taread` pending
- `tapr` pending

### tahad

**348 of 540 battles** (64%), 0 failed. Running 60 min, 350 battles/h, about 33 min left (ends ~04:34 PC time). Last battle 2 min ago.
Skipped turns a battle: 0.8 overall, first 100 1.8, last 100 0.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 348 |
| `stall 30m` | halt | ok | last battle 2 min ago |
| `skips 60 over 200` | halt | ok | 0.4 a battle over the last 200 (first 200: 1.2) |

Stopping now would leave 192 battles unrun (about 33 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:00:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
03:00:48 start taprep
03:00:50 progress pushed to origin claude/pc-team-anatomy-progress (every 15 min)
03:01:36 taprep exit=0 in 47 s
03:01:36 start tahad
03:01:36 watching tahad: 3 stop rule(s)
03:01:49 progress tahad: 0/540 (0%) battles, 0 failed
03:32:05 progress tahad: 167/540 (31%) battles, 329/h, ETA 1.1 h, 0 failed, skips 0.8/battle (last 100)
```
