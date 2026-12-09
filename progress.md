# Queue pc-team-cpu: progress

Updated 2026-12-09 23:25:58 PC time (23:25 UTC), runner pid 105184.

- `tcprep` done, exit 0 in 2 min
- `tcpc` done, exit 0 in 15 min
- `tcbb` running
- `tclive` pending
- `tcclient` pending
- `tcogipc` pending
- `tcogilive` pending
- `tcread` pending
- `tcpr` pending

### tcpc

**144 of 144 battles** (100%), 0 failed. Running 15 min, 587 battles/h, about 0 min left (ends ~23:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 100 20.3, last 100 14.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 144 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tcbb

**134 of 144 battles** (93%), 0 failed. Running 14 min, 573 battles/h, about 1 min left (ends ~23:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.1 overall, first 100 20.5, last 100 15.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 134 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 10 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:55:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:55:42 start tcprep
22:55:44 progress pushed to origin claude/pc-team-cpu-progress (every 15 min)
22:57:12 tcprep exit=0 in 90 s
22:57:12 start tcpc
22:57:12 watching tcpc: 2 stop rule(s)
22:57:43 progress tcpc: 0/144 (0%) battles, 0 failed
23:11:56 tcpc exit=0 in 883 s
23:11:56 start tcbb
23:11:56 watching tcbb: 2 stop rule(s)
```
