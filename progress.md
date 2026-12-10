# Queue pc-team-recheck: progress

Updated 2026-12-10 02:01:45 PC time (02:01 UTC), runner pid 146384.

- `trprep` done, exit 0 in 2 min
- `trbb` done, exit 0 in 1.3 h
- `trnt` running
- `trgate` pending
- `trpr` pending

### trbb

**864 of 864 battles** (100%), 0 failed. Running 1.3 h, 658 battles/h, about 0 min left (ends ~01:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.4 overall, first 100 2.6, last 100 0.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 864 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 0.8 a battle over the last 200 (first 200: 2.6) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### trnt

**147 of 864 battles** (17%), 0 failed. Running 25 min, 353 battles/h, about 2.0 h left (ends ~04:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.7 overall, first 100 2.9, last 100 2.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 147 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 147 of 200 battles to read |

Stopping now would leave 717 battles unrun (about 2.0 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:15:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:15:42 start trprep
00:15:45 progress pushed to origin claude/pc-team-recheck-progress (every 15 min)
00:17:54 trprep exit=0 in 132 s
00:17:54 start trbb
00:17:54 watching trbb: 3 stop rule(s)
00:18:44 progress trbb: 0/864 (0%) battles, 0 failed
00:49:02 progress trbb: 228/864 (26%) battles, 440/h, ETA 1.4 h, 0 failed, skips 2.8/battle (last 100)
01:19:20 progress trbb: 620/864 (72%) battles, 606/h, ETA 24 min, 0 failed, skips 1.3/battle (last 100)
01:36:44 trbb exit=0 in 4729 s
01:36:44 start trnt
01:36:44 watching trnt: 3 stop rule(s)
01:49:38 progress trnt: 67/864 (8%) battles, 312/h, ETA 2.6 h, 0 failed, skips 2.8/battle (last 100)
```
