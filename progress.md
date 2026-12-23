# Queue pc-team-learners: progress

Updated 2026-12-23 18:23:45 PC time (18:23 UTC), runner pid 205528.

- `tlprep` done, exit 0 in 2 min
- `tltbl` running
- `tlaa` pending
- `tlpr` pending

### tltbl

**184 of 288 battles** (64%), 0 failed. Running 28 min, 396 battles/h, about 16 min left (ends ~18:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 245.4 overall, first 100 308.2, last 100 195.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 184 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 184 of 200 battles to read |

Stopping now would leave 104 battles unrun (about 16 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:53:30 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
17:53:30 start tlprep
17:53:32 progress pushed to origin claude/pc-team-learners-progress (every 15 min)
17:55:52 tlprep exit=0 in 142 s
17:55:52 start tltbl
17:55:52 watching tltbl: 3 stop rule(s)
17:56:31 progress tltbl: 0/288 (0%) battles, 0 failed
```
