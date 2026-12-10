# Queue pc-melee-cpu: progress

Updated 2026-12-10 06:20:04 PC time (06:20 UTC), runner pid 130212.

- `mcprep` done, exit 0 in 2 min
- `mcaa` done, exit 0 in 17 min
- `mcbb` running
- `mcla` pending
- `mcha` pending
- `mcread` pending
- `mcpr` pending

### mcaa

**184 of 184 battles** (100%), 0 failed. Running 17 min, 639 battles/h, about 0 min left (ends ~06:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.2 overall, first 100 33.2, last 100 30.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 184 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### mcbb

**108 of 184 battles** (59%), 0 failed. Running 11 min, 574 battles/h, about 8 min left (ends ~06:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.9 overall, first 100 33.9, last 100 33.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 108 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 76 battles unrun (about 8 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:49:49 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:49:49 start mcprep
05:49:51 progress pushed to origin claude/pc-melee-cpu-progress (every 15 min)
05:51:31 mcprep exit=0 in 102 s
05:51:31 start mcaa
05:51:31 watching mcaa: 2 stop rule(s)
05:51:50 progress mcaa: 0/184 (0%) battles, 0 failed
06:08:47 mcaa exit=0 in 1036 s
06:08:47 start mcbb
06:08:47 watching mcbb: 2 stop rule(s)
```
