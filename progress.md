# Queue pc-team-slowclock: progress

Updated 2026-12-24 19:51:26 PC time (19:51 UTC), runner pid 181944.

- `tsprep` done, exit 0 in 2 min
- `tslive` running
- `tsslow` pending
- `tsbb` pending
- `tsread` pending
- `tspr` pending

### tslive

**113 of 144 battles** (78%), 0 failed. Running 13 min, 503 battles/h, about 4 min left (ends ~19:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.9 overall, first 100 2.0, last 100 1.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 113 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 31 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:36:16 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:36:16 start tsprep
19:36:19 progress pushed to origin claude/pc-team-slowclock-progress (every 15 min)
19:37:57 tsprep exit=0 in 100 s
19:37:57 start tslive
19:37:57 watching tslive: 2 stop rule(s)
19:38:17 progress tslive: 0/144 (0%) battles, 0 failed
```
