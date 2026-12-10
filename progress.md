# Queue pc-team-recheck: progress

Updated 2026-12-10 01:01:09 PC time (01:01 UTC), runner pid 146384.

- `trprep` done, exit 0 in 2 min
- `trbb` running
- `trnt` pending
- `trgate` pending
- `trpr` pending

### trbb

**413 of 864 battles** (48%), 0 failed. Running 43 min, 573 battles/h, about 47 min left (ends ~01:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.0 overall, first 100 2.6, last 100 0.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 413 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 1.4 a battle over the last 200 (first 200: 2.6) |

Stopping now would leave 451 battles unrun (about 47 min); every battle already fought is kept and a rerun resumes from it.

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
```
