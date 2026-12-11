# Queue pc-shield-hold: progress

Updated 2026-12-11 01:24:41 PC time (01:24 UTC), runner pid 153480.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `aajar` done, exit 0 in 1 min
- `pin` running
- `mid` skipped
- `tight` skipped
- `read` skipped
- `pr` skipped

### pin

**1704 of 1800 battles** (95%), 0 failed. Running 29 min, 3466 battles/h, about 2 min left (ends ~01:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.8 overall, first 100 23.0, last 100 15.6; engine disables 97.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 852 | 0 | 94.41 | - | - | - | 18.8 |
| aa | 852 | 0 | 94.31 | -0.10 (150 robots) | ±0.26 | -0.51 .. +0.30 | 18.9 |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.
A/A: aa - c -0.10 pts over 150 robots; 1% band ±0.40 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1704 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 96 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:52:10 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1376
10:52:10 skip mid (after pin, which has not finished exit=0)
10:52:10 skip tight (after mid, which has not finished exit=0)
10:52:10 skip read (after tight, which has not finished exit=0)
10:52:10 skip pr (after read, which has not finished exit=0)
10:52:10 ALLDONE
00:54:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:54:15 skip prep (already exit=0)
00:54:15 skip livematch (already exit=0)
00:54:15 start aajar
00:54:18 progress pushed to origin claude/pc-shield-hold-progress (every 15 min)
00:55:11 aajar exit=0 in 55 s
00:55:11 start pin
00:55:11 watching pin: 3 stop rule(s)
00:55:16 progress pin: 0/1800 (0%) battles, 0 failed
```
