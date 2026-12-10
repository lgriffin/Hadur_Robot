# Queue pc-melee-silence: progress

Updated 2026-12-10 07:44:54 PC time (07:44 UTC), runner pid 27052.

- `slprep` done, exit 0 in 3 min
- `slaa` done, exit 0 in 12 min
- `slbb` done, exit 0 in 11 min
- `slqh` running
- `slqr` pending
- `slread` pending
- `slpr` pending

### slaa

**96 of 96 battles** (100%), 0 failed. Running 12 min, 500 battles/h, about 0 min left (ends ~07:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.4 overall, first 96 32.4, last 96 32.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 96 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### slbb

**96 of 96 battles** (100%), 0 failed. Running 11 min, 501 battles/h, about 0 min left (ends ~07:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 31.7 overall, first 96 31.7, last 96 31.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 96 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### slqh

**24 of 96 battles** (25%), 0 failed. Running 4 min, 333 battles/h, about 13 min left (ends ~07:57 PC time). Last battle 1 min ago.
Skipped turns a battle: 32.0 overall, first 24 32.0, last 24 32.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 24 |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 72 battles unrun (about 13 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:14:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:14:38 start slprep
07:14:40 progress pushed to origin claude/pc-melee-silence-progress (every 15 min)
07:17:34 slprep exit=0 in 176 s
07:17:34 start slaa
07:17:34 watching slaa: 2 stop rule(s)
07:17:39 progress slaa: 0/96 (0%) battles, 0 failed
07:29:05 slaa exit=0 in 690 s
07:29:05 start slbb
07:29:05 watching slbb: 2 stop rule(s)
07:40:35 slbb exit=0 in 689 s
07:40:35 start slqh
07:40:35 watching slqh: 2 stop rule(s)
```
