# Queue pc-team-calib: progress

Updated 2026-12-26 00:09:13 PC time (00:09 UTC), runner pid 179604.

- `tcprep` done, exit 0 in 2 min
- `tcca` running
- `tcaa` pending
- `tcgate` pending
- `tcpr` pending

### tcca

**156 of 576 battles** (27%), 0 failed. Running 28 min, 335 battles/h, about 1.3 h left (ends ~01:24 PC time). Last battle 1 min ago.
Skipped turns a battle: 2.9 overall, first 100 2.8, last 100 3.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 156 |
| `stall 30m` | halt | ok | last battle 1 min ago |
| `skips 60 over 200` | halt | waiting | 156 of 200 battles to read |

Stopping now would leave 420 battles unrun (about 1.3 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:38:55 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
23:38:55 start tcprep
23:38:57 progress pushed to origin claude/pc-team-calib-progress (every 15 min)
23:41:19 tcprep exit=0 in 144 s
23:41:19 start tcca
23:41:19 watching tcca: 3 stop rule(s)
23:41:56 progress tcca: 0/576 (0%) battles, 0 failed
```
