# Queue pc-team-learners: progress

Updated 2026-12-24 11:07:51 PC time (11:07 UTC), runner pid 147204.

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

**85 of 288 battles** (30%), 0 failed. Running 17 min, 307 battles/h, about 40 min left (ends ~11:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 283.0 overall, first 85 283.0, last 85 283.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 85 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 500 over 200` | halt | waiting | 85 of 200 battles to read |

Stopping now would leave 203 battles unrun (about 40 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:55:52 watching tltbl: 3 stop rule(s)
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
```
