# Queue pc-team-recheck: progress

Updated 2026-12-10 00:30:51 PC time (00:30 UTC), runner pid 146384.

- `trprep` done, exit 0 in 2 min
- `trbb` running
- `trnt` pending
- `trgate` pending
- `trpr` pending

### trbb

**72 of 864 battles** (8%), 0 failed. Running 13 min, 334 battles/h, about 2.4 h left (ends ~02:53 PC time). Last battle 1 min ago.
Skipped turns a battle: 2.6 overall, first 72 2.6, last 72 2.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 72 |
| `stall 30m` | halt | ok | last battle 1 min ago |
| `skips 60 over 200` | halt | waiting | 72 of 200 battles to read |

Stopping now would leave 792 battles unrun (about 2.4 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:15:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:15:42 start trprep
00:15:45 progress pushed to origin claude/pc-team-recheck-progress (every 15 min)
00:17:54 trprep exit=0 in 132 s
00:17:54 start trbb
00:17:54 watching trbb: 3 stop rule(s)
00:18:44 progress trbb: 0/864 (0%) battles, 0 failed
```
