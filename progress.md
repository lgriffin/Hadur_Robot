# Queue pc-team-learners: progress

Updated 2026-12-24 11:22:58 PC time (11:22 UTC), runner pid 147204.

- `tlprep` done, exit 0 in 2 min
- `tltbl` done, exit 0 in 14 min
- `tlaa` running
- `tlpr` pending

### tltbl

**288 of 288 battles** (100%), 0 failed. Running 14 min, 1271 battles/h, about 0 min left (ends ~10:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 233.4 overall, first 100 304.2, last 100 209.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 288 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 500 over 200` | halt | ok | 202.2 a battle over the last 200 (first 200: 247.8) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tlaa

**220 of 288 battles** (76%), 0 failed. Running 32 min, 416 battles/h, about 10 min left (ends ~11:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 213.2 overall, first 100 277.9, last 100 170.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 220 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 500 over 200` | halt | ok | 212.0 a battle over the last 200 (first 200: 216.6) |

Stopping now would leave 68 battles unrun (about 10 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:56:31 progress tltbl: 0/288 (0%) battles, 0 failed
18:25:46 STOP tltbl by rule skips 60 over 200: 248.4 a battle over the last 200 (first 200: 247.9); 203 battles fought and kept, 85 battles left unrun (about 13 min)
18:25:48 tltbl exit=75 in 1795 s (halted, skips 60 over 200)
18:25:50 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2530
18:25:50 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
10:37:37 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
10:37:37 skip tlprep (already exit=0)
10:37:37 start tltbl
10:37:37 watching tltbl: 3 stop rule(s)
10:37:42 progress pushed to origin claude/pc-team-learners-progress (every 15 min)
10:38:37 progress tltbl: 203/288 (70%) battles, 12091/h, ETA 0 min, 0 failed, skips 196.2/battle (last 100)
10:51:13 tltbl exit=0 in 815 s
10:51:13 start tlaa
10:51:13 watching tlaa: 3 stop rule(s)
11:08:51 progress tlaa: 95/288 (33%) battles, 323/h, ETA 36 min, 0 failed, skips 285.0/battle (last 100)
```
