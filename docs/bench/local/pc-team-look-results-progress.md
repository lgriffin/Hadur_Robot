# Queue pc-team-look: progress

Updated 2026-12-27 02:18:23 PC time (02:18 UTC), runner pid 41260.

- `tlprep` done, exit 0 in 2 min
- `tllk` done, exit 0 in 49 min
- `tlaa` running
- `tlgate` pending
- `tlpr` pending

### tllk

**360 of 360 battles** (100%), 0 failed. Running 49 min, 441 battles/h, about 0 min left (ends ~01:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.4 overall, first 100 2.5, last 100 2.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 360 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 2.3 a battle over the last 200 (first 200: 2.5) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tlaa

**354 of 360 battles** (98%), 0 failed. Running 47 min, 449 battles/h, about 1 min left (ends ~02:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.5 overall, first 100 2.3, last 100 2.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 354 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 2.4 a battle over the last 200 (first 200: 2.5) |

Stopping now would leave 6 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:39:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
00:39:45 start tlprep
00:39:47 progress pushed to origin claude/pc-team-look-progress (every 15 min)
00:42:05 tlprep exit=0 in 140 s
00:42:05 start tllk
00:42:05 watching tllk: 3 stop rule(s)
00:42:46 progress tllk: 0/360 (0%) battles, 0 failed
01:12:58 progress tllk: 194/360 (54%) battles, 377/h, ETA 26 min, 0 failed, skips 2.4/battle (last 100)
01:31:05 tllk exit=0 in 2939 s
01:31:05 start tlaa
01:31:05 watching tlaa: 3 stop rule(s)
01:43:09 progress tlaa: 77/360 (21%) battles, 383/h, ETA 44 min, 0 failed, skips 2.1/battle (last 100)
02:13:21 progress tlaa: 302/360 (84%) battles, 429/h, ETA 8 min, 0 failed, skips 2.3/battle (last 100)
```
