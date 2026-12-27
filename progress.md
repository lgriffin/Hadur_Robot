# Queue pc-team-poolgf: progress

Updated 2026-12-27 10:27:01 PC time (10:27 UTC), runner pid 40996.

- `tpprep` done, exit 0 in 2 min
- `tppg` done, exit 0 in 10 min
- `tpaa` running
- `tpgate` pending
- `tppr` pending

### tppg

**72 of 72 battles** (100%), 0 failed. Running 10 min, 419 battles/h, about 0 min left (ends ~10:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.7 overall, first 72 2.7, last 72 2.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 72 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 72 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tpaa

**12 of 72 battles** (17%), 0 failed. Running 2 min, 294 battles/h, about 12 min left (ends ~10:39 PC time). Last battle 1 min ago.
Skipped turns a battle: 2.7 overall, first 12 2.7, last 12 2.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 12 |
| `stall 30m` | halt | ok | last battle 1 min ago |
| `skips 60 over 200` | halt | waiting | 12 of 200 battles to read |

Stopping now would leave 60 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:11:54 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
10:11:54 start tpprep
10:11:57 progress pushed to origin claude/pc-team-poolgf-progress (every 15 min)
10:14:15 tpprep exit=0 in 141 s
10:14:15 start tppg
10:14:15 watching tppg: 3 stop rule(s)
10:14:55 progress tppg: 0/72 (0%) battles, 0 failed
10:24:33 tppg exit=0 in 618 s
10:24:33 start tpaa
10:24:33 watching tpaa: 3 stop rule(s)
```
