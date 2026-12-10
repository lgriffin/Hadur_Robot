# Queue pc-melee-scene-read: progress

Updated 2026-12-10 07:14:31 PC time (07:14 UTC), runner pid 87028.

- `msrprep` done, exit 0 in 1 min
- `msrtrace` done, exit 0 in 9 min
- `msrread` done, exit 0 in 2 min
- `msrpr` done, exit 0 in 0 min

### msrtrace

**92 battles**, 0 failed. Running 9 min, 597 battles/h. Last battle 0 min ago.
Skipped turns a battle: 28.8 overall, first 92 28.8, last 92 28.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 92 |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
07:01:59 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:01:59 start msrprep
07:02:01 progress pushed to origin claude/pc-melee-scene-read-progress (every 15 min)
07:02:58 msrprep exit=0 in 59 s
07:02:58 start msrtrace
07:02:58 watching msrtrace: 2 stop rule(s)
07:02:59 progress msrtrace: 0 battles, 0 failed
07:12:13 msrtrace exit=0 in 554 s
07:12:13 start msrread
07:14:24 msrread exit=0 in 131 s
07:14:24 start msrpr
07:14:31 msrpr exit=0 in 6 s
07:14:31 ALLDONE
```
