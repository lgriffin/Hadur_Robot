# Queue pc-team-family2: progress

Updated 2026-11-30 01:04:04 PC time (01:04 UTC), runner pid 76832.

- `tgprep` done, exit 0 in 3 min
- `tgpf4` running
- `tgpilot` pending
- `tgbb` pending
- `tgfd` pending
- `tgf4` pending
- `tggate` pending
- `tgpr` pending

### tgpf4

**96 of 128 battles** (75%), 0 failed. Running 12 min, 462 battles/h, about 4 min left (ends ~01:08 PC time). Last battle 1 min ago.
Skipped turns a battle: 23.4 overall, first 96 23.4, last 96 23.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 96 |
| `stall 30m` | halt | ok | last battle 1 min ago |
| `skips 60 over 200` | halt | waiting | 96 of 200 battles to read |

Stopping now would leave 32 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:48:58 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:48:58 start tgprep
00:49:00 progress pushed to origin claude/pc-team-family2-progress (every 15 min)
00:51:36 tgprep exit=0 in 157 s
00:51:36 start tgpf4
00:51:36 watching tgpf4: 3 stop rule(s)
00:51:59 progress tgpf4: 0/128 (0%) battles, 0 failed
```
