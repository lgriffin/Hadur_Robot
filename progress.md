# Queue pc-team-family2: progress

Updated 2026-11-30 02:49:48 PC time (02:49 UTC), runner pid 76832.

- `tgprep` done, exit 0 in 3 min
- `tgpf4` done, exit 0 in 16 min
- `tgpilot` done, exit 0 in 0 min
- `tgbb` running
- `tgfd` pending
- `tgf4` pending
- `tggate` pending
- `tgpr` pending

### tgpf4

**128 of 128 battles** (100%), 0 failed. Running 16 min, 477 battles/h, about 0 min left (ends ~01:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.4 overall, first 100 22.6, last 100 18.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tgbb

**696 of 1080 battles** (64%), 0 failed. Running 1.7 h, 409 battles/h, about 56 min left (ends ~03:46 PC time). Last battle 1 min ago.
Skipped turns a battle: 18.4 overall, first 100 33.0, last 100 8.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 696 |
| `stall 30m` | halt | ok | last battle 1 min ago |
| `skips 60 over 200` | halt | ok | 9.5 a battle over the last 200 (first 200: 27.4) |

Stopping now would leave 384 battles unrun (about 56 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:48:58 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:48:58 start tgprep
00:49:00 progress pushed to origin claude/pc-team-family2-progress (every 15 min)
00:51:36 tgprep exit=0 in 157 s
00:51:36 start tgpf4
00:51:36 watching tgpf4: 3 stop rule(s)
00:51:59 progress tgpf4: 0/128 (0%) battles, 0 failed
01:07:43 tgpf4 exit=0 in 967 s
01:07:43 start tgpilot
01:07:43 tgpilot exit=0 in 0 s
01:07:43 start tgbb
01:07:43 watching tgbb: 3 stop rule(s)
01:22:11 progress tgbb: 63/1080 (6%) battles, 261/h, ETA 3.9 h, 0 failed, skips 34.4/battle (last 100)
01:52:24 progress tgbb: 269/1080 (25%) battles, 361/h, ETA 2.2 h, 0 failed, skips 21.0/battle (last 100)
02:22:37 progress tgbb: 516/1080 (48%) battles, 413/h, ETA 1.4 h, 0 failed, skips 19.6/battle (last 100)
```
