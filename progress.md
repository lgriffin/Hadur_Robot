# Queue pc-team-open: progress

Updated 2026-12-29 19:34:29 PC time (19:34 UTC), runner pid 26660.

- `topprep` done, exit 0 in 3 min
- `tooa` done, exit 0 in 24 min
- `toaa` running
- `togate` pending
- `topr` pending

### tooa

**240 of 120 battles** (200%), 0 failed. Running 24 min, 609 battles/h, about -12 min left (ends ~19:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.9 overall, first 100 3.0, last 100 2.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 240 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 2.9 a battle over the last 200 (first 200: 3.0) |

Stopping now would leave -120 battles unrun (about -12 min); every battle already fought is kept and a rerun resumes from it.

### toaa

**188 of 120 battles** (157%), 0 failed. Running 19 min, 592 battles/h, about -7 min left (ends ~19:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.7 overall, first 100 2.8, last 100 2.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 188 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 188 of 200 battles to read |

Stopping now would leave -68 battles unrun (about -7 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:49:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:49:11 start topprep
18:49:14 progress pushed to origin claude/pc-team-open-progress (every 15 min)
18:51:46 topprep exit=0 in 155 s
18:51:46 start tooa
18:51:46 watching tooa: 3 stop rule(s)
18:52:12 progress tooa: 0/120 (0%) battles, 0 failed
19:15:26 tooa exit=0 in 1419 s
19:15:26 start toaa
19:15:26 watching toaa: 3 stop rule(s)
19:22:24 progress toaa: 61/120 (51%) battles, 524/h, ETA 7 min, 0 failed, skips 2.8/battle (last 100)
```
