# Queue pc-team-anatomy: progress

Updated 2026-12-10 05:47:14 PC time (05:47 UTC), runner pid 156276.

- `taprep` done, exit 0 in 1 min
- `tahad` done, exit 0 in 1.4 h
- `taogi` running
- `taread` pending
- `tapr` pending

### tahad

**540 of 540 battles** (100%), 0 failed. Running 1.4 h, 375 battles/h, about 0 min left (ends ~04:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 0.6 overall, first 100 1.8, last 100 0.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 540 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 0.2 a battle over the last 200 (first 200: 1.2) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### taogi

**511 of 528 battles** (97%), 0 failed. Running 1.3 h, 387 battles/h, about 3 min left (ends ~05:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 0.0 overall, first 100 0.1, last 100 0.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 511 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 0.0 a battle over the last 200 (first 200: 0.1) |

Stopping now would leave 17 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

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
04:02:21 progress tahad: 349/540 (65%) battles, 345/h, ETA 33 min, 0 failed, skips 0.2/battle (last 100)
04:27:58 tahad exit=0 in 5181 s
04:27:58 start taogi
04:27:58 watching taogi: 3 stop rule(s)
04:32:36 progress taogi: 12/528 (2%) battles, 155/h, ETA 3.3 h, 0 failed, skips 0.1/battle (last 100)
05:02:51 progress taogi: 219/528 (41%) battles, 377/h, ETA 49 min, 0 failed, skips 0.1/battle (last 100)
05:33:07 progress taogi: 401/528 (76%) battles, 369/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
```
