# Queue pc-team-learners: progress

Updated 2026-12-24 11:33:05 PC time (11:33 UTC), runner pid 147204.

- `tlprep` done, exit 0 in 2 min
- `tltbl` done, exit 0 in 14 min
- `tlaa` done, exit 0 in 42 min
- `tlpr` done, exit 0 in 0 min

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

**288 of 288 battles** (100%), 0 failed. Running 42 min, 414 battles/h, about 0 min left (ends ~11:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 200.8 overall, first 100 277.9, last 100 168.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 288 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 500 over 200` | halt | ok | 164.1 a battle over the last 200 (first 200: 216.6) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
11:32:57 tlaa exit=0 in 2504 s
11:32:57 start tlpr
11:33:05 tlpr exit=0 in 7 s
11:33:05 ALLDONE
```
