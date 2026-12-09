# Queue pc-team-cpu: progress

Updated 2026-12-09 23:41:07 PC time (23:41 UTC), runner pid 105184.

- `tcprep` done, exit 0 in 2 min
- `tcpc` done, exit 0 in 15 min
- `tcbb` done, exit 0 in 15 min
- `tclive` running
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

**144 of 144 battles** (100%), 0 failed. Running 15 min, 594 battles/h, about 0 min left (ends ~23:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 100 20.5, last 100 14.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 144 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tclive

**137 of 144 battles** (95%), 0 failed. Running 15 min, 562 battles/h, about 1 min left (ends ~23:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.6 overall, first 100 2.0, last 100 1.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 137 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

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
23:26:29 tcbb exit=0 in 873 s
23:26:29 start tclive
23:26:29 watching tclive: 2 stop rule(s)
23:28:00 progress tclive: 0/144 (0%) battles, 0 failed
```
