# Queue pc-path-compare: progress

Updated 2026-12-08 21:31:31 PC time (21:31 UTC), runner pid 50572.

- `leaders` done, exit 0 in 3 min
- `sixref` done, exit 0 in 2 min
- `plan` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### leaders

**0 battles**, 0 failed. Running 3 min. Last battle 3 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `stall 60m` | halt | ok | last battle 3 min ago |

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### sixref

**0 battles**, 0 failed. Running 2 min. Last battle 2 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `stall 60m` | halt | ok | last battle 2 min ago |

### plan

**0 battles**, 0 failed. Running 0 min. Last battle 0 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `stall 60m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
21:25:53 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:25:53 start leaders
21:25:53 watching leaders: 1 stop rule(s)
21:25:56 progress pushed to origin claude/pc-path-compare-progress (every 15 min)
21:26:54 progress leaders: 0 battles, 0 failed
21:28:37 leaders exit=0 in 163 s
21:28:37 start sixref
21:28:37 watching sixref: 1 stop rule(s)
21:31:03 sixref exit=0 in 146 s
21:31:03 start plan
21:31:03 watching plan: 1 stop rule(s)
21:31:24 plan exit=0 in 20 s
21:31:24 start pr
21:31:31 pr exit=0 in 7 s
21:31:31 ALLDONE
```
