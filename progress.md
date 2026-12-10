# Queue pc-team-recheck: progress

Updated 2026-12-10 00:46:00 PC time (00:46 UTC), runner pid 146384.

- `trprep` done, exit 0 in 2 min
- `trbb` running
- `trnt` pending
- `trgate` pending
- `trpr` pending

### trbb

**192 of 864 battles** (22%), 0 failed. Running 28 min, 410 battles/h, about 1.6 h left (ends ~02:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.6 overall, first 100 2.6, last 100 2.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 192 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 192 of 200 battles to read |

Stopping now would leave 672 battles unrun (about 1.6 h); every battle already fought is kept and a rerun resumes from it.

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
