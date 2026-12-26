# Queue pc-team-calib: progress

Updated 2026-12-26 01:40:10 PC time (01:40 UTC), runner pid 179604.

- `tcprep` done, exit 0 in 2 min
- `tcca` done, exit 0 in 1.4 h
- `tcaa` running
- `tcgate` pending
- `tcpr` pending

### tcca

**576 of 576 battles** (100%), 0 failed. Running 1.4 h, 405 battles/h, about 0 min left (ends ~01:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 3.1 overall, first 100 2.8, last 100 2.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 576 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 3.1 a battle over the last 200 (first 200: 3.1) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tcaa

**182 of 576 battles** (32%), 0 failed. Running 33 min, 326 battles/h, about 1.2 h left (ends ~02:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 3.1 overall, first 100 2.8, last 100 3.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 182 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 182 of 200 battles to read |

Stopping now would leave 394 battles unrun (about 1.2 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:38:55 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
23:38:55 start tcprep
23:38:57 progress pushed to origin claude/pc-team-calib-progress (every 15 min)
23:41:19 tcprep exit=0 in 144 s
23:41:19 start tcca
23:41:19 watching tcca: 3 stop rule(s)
23:41:56 progress tcca: 0/576 (0%) battles, 0 failed
00:12:15 progress tcca: 170/576 (30%) battles, 330/h, ETA 1.2 h, 0 failed, skips 3.1/battle (last 100)
00:42:34 progress tcca: 413/576 (72%) battles, 405/h, ETA 24 min, 0 failed, skips 3.1/battle (last 100)
01:06:43 tcca exit=0 in 5124 s
01:06:43 start tcaa
01:06:44 watching tcaa: 3 stop rule(s)
01:12:53 progress tcaa: 36/576 (6%) battles, 350/h, ETA 1.5 h, 0 failed, skips 2.9/battle (last 100)
```
