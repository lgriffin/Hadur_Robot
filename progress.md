# Queue pc-team-learners: progress

Updated 2026-12-23 18:25:50 PC time (18:25 UTC), runner pid 205528.

- `tlprep` done, exit 0 in 2 min
- `tltbl` halted, exit 75 in 30 min, HALTED by skips 60 over 200: 248.4 a battle over the last 200 (first 200: 247.9)
- `tlaa` pending
- `tlpr` pending

### tltbl

**203 of 288 battles** (70%), 0 failed. Running 30 min, 407 battles/h, about 13 min left (ends ~18:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 248.0 overall, first 100 308.2, last 100 192.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 203 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | TRIPPED | 248.4 a battle over the last 200 (first 200: 247.9) |

Stopping now would leave 85 battles unrun (about 13 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:53:30 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
17:53:30 start tlprep
17:53:32 progress pushed to origin claude/pc-team-learners-progress (every 15 min)
17:55:52 tlprep exit=0 in 142 s
17:55:52 start tltbl
17:55:52 watching tltbl: 3 stop rule(s)
17:56:31 progress tltbl: 0/288 (0%) battles, 0 failed
18:25:46 STOP tltbl by rule skips 60 over 200: 248.4 a battle over the last 200 (first 200: 247.9); 203 battles fought and kept, 85 battles left unrun (about 13 min)
18:25:48 tltbl exit=75 in 1795 s (halted, skips 60 over 200)
18:25:50 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2530
18:25:50 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
```
