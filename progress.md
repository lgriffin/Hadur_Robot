# Queue pc-team-forensics: progress

Updated 2026-12-24 19:36:10 PC time (19:36 UTC), runner pid 202572.

- `tfprep` done, exit 0 in 1 min
- `tfrun` done, exit 0 in 43 min
- `tfread` done, exit 0 in 10 min
- `tfpr` done, exit 0 in 0 min

### tfrun

**270 of 270 battles** (100%), 0 failed. Running 43 min, 377 battles/h, about 0 min left (ends ~19:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 136.7 overall, first 100 183.1, last 100 91.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 270 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:41:41 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:41:41 start tfprep
18:41:44 progress pushed to origin claude/pc-team-forensics-progress (every 15 min)
18:42:37 tfprep exit=0 in 56 s
18:42:37 start tfrun
18:42:37 watching tfrun: 2 stop rule(s)
18:42:41 progress tfrun: 0/270 (0%) battles, 0 failed
19:13:00 progress tfrun: 168/270 (62%) battles, 332/h, ETA 18 min, 0 failed, skips 133.5/battle (last 100)
19:25:33 tfrun exit=0 in 2575 s
19:25:33 start tfread
19:36:01 tfread exit=0 in 628 s
19:36:01 start tfpr
19:36:10 tfpr exit=0 in 8 s
19:36:10 ALLDONE
```
