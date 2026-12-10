# Queue pc-melee-cpu: progress

Updated 2026-12-10 06:04:57 PC time (06:04 UTC), runner pid 130212.

- `mcprep` done, exit 0 in 2 min
- `mcaa` running
- `mcbb` pending
- `mcla` pending
- `mcha` pending
- `mcread` pending
- `mcpr` pending

### mcaa

**140 of 184 battles** (76%), 0 failed. Running 13 min, 625 battles/h, about 4 min left (ends ~06:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.3 overall, first 100 33.2, last 100 33.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 140 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 44 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:49:49 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:49:49 start mcprep
05:49:51 progress pushed to origin claude/pc-melee-cpu-progress (every 15 min)
05:51:31 mcprep exit=0 in 102 s
05:51:31 start mcaa
05:51:31 watching mcaa: 2 stop rule(s)
05:51:50 progress mcaa: 0/184 (0%) battles, 0 failed
```
