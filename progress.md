# Queue pc-team-cpu: progress

Updated 2026-12-09 23:10:50 PC time (23:10 UTC), runner pid 105184.

- `tcprep` done, exit 0 in 2 min
- `tcpc` running
- `tcbb` pending
- `tclive` pending
- `tcclient` pending
- `tcogipc` pending
- `tcogilive` pending
- `tcread` pending
- `tcpr` pending

### tcpc

**128 of 144 battles** (89%), 0 failed. Running 14 min, 564 battles/h, about 2 min left (ends ~23:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.4 overall, first 100 20.3, last 100 15.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 16 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:55:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:55:42 start tcprep
22:55:44 progress pushed to origin claude/pc-team-cpu-progress (every 15 min)
22:57:12 tcprep exit=0 in 90 s
22:57:12 start tcpc
22:57:12 watching tcpc: 2 stop rule(s)
22:57:43 progress tcpc: 0/144 (0%) battles, 0 failed
```
