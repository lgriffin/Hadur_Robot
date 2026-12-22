# Queue pc-team-break: progress

Updated 2026-12-22 17:21:33 PC time (17:21 UTC), runner pid 176904.

- `tbprep` done, exit 0 in 3 min
- `tbaa` done, exit 0 in 3 min
- `tbbb` done, exit 0 in 3 min
- `tbpr` done, exit 0 in 0 min

### tbaa

**48 of 48 battles** (100%), 0 failed. Running 3 min, 869 battles/h, about 0 min left (ends ~17:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 84.2 overall, first 48 84.2, last 48 84.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 48 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 48 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tbbb

**48 of 48 battles** (100%), 0 failed. Running 3 min, 874 battles/h, about 0 min left (ends ~17:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 80.8 overall, first 48 80.8, last 48 80.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 48 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 48 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:11:58 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
17:11:58 start tbprep
17:12:01 progress pushed to origin claude/pc-team-break-progress (every 15 min)
17:14:48 tbprep exit=0 in 169 s
17:14:48 start tbaa
17:14:48 watching tbaa: 3 stop rule(s)
17:14:59 progress tbaa: 0/48 (0%) battles, 0 failed
17:18:07 tbaa exit=0 in 198 s
17:18:07 start tbbb
17:18:07 watching tbbb: 3 stop rule(s)
17:21:25 tbbb exit=0 in 197 s
17:21:25 start tbpr
17:21:33 tbpr exit=0 in 8 s
17:21:33 ALLDONE
```
