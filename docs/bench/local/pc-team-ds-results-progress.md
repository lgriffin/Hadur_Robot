# Queue pc-team-ds: progress

Updated 2026-12-27 10:10:09 PC time (10:10 UTC), runner pid 43040.

- `tsprep` done, exit 0 in 2 min
- `tstd` done, exit 0 in 6 min
- `tsaa` running
- `tsgate` pending
- `tspr` pending

### tstd

**72 of 72 battles** (100%), 0 failed. Running 6 min, 772 battles/h, about 0 min left (ends ~10:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.6 overall, first 72 1.6, last 72 1.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 72 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 72 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tsaa

**60 of 72 battles** (83%), 0 failed. Running 5 min, 701 battles/h, about 1 min left (ends ~10:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.7 overall, first 60 1.7, last 60 1.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 60 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 60 of 200 battles to read |

Stopping now would leave 12 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:57:03 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
09:57:03 start tsprep
09:57:06 progress pushed to origin claude/pc-team-ds-progress (every 15 min)
09:59:25 tsprep exit=0 in 142 s
09:59:25 start tstd
09:59:25 watching tstd: 3 stop rule(s)
10:00:05 progress tstd: 0/72 (0%) battles, 0 failed
10:05:01 tstd exit=0 in 335 s
10:05:01 start tsaa
10:05:01 watching tsaa: 3 stop rule(s)
```
