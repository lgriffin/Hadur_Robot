# Queue pc-dd19: progress

Updated 2026-12-27 20:55:31 PC time (20:55 UTC), runner pid 43668.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `c` running
- `aa` pending
- `po` pending
- `pc` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 851 battles/h, about 0 min left (ends ~20:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.2 overall, first 100 6.3, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.71 | - | - | - | 11.0 |
| bb | 62 | 0 | 84.33 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.47 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1011 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 998 h before this step started: check it is not stale

### c

**33 battles**, 0 failed. Running 4 min, 444 battles/h. Last battle 0 min ago.
Skipped turns a battle: 10.2 overall, first 33 10.2, last 33 10.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 33 |
| `skips 60 over 24` | halt | ok | 9.1 a battle over the last 24 (first 24: 11.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
20:40:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:40:24 start prep
20:40:27 progress pushed to origin claude/pc-dd19-progress (every 15 min)
20:42:18 prep exit=0 in 113 s
20:42:18 start livematch
20:42:18 watching livematch: 3 stop rule(s)
20:42:25 progress livematch: 0/124 (0%) battles, 0 failed
20:51:03 livematch exit=0 in 524 s
20:51:03 start c
20:51:03 watching c: 3 stop rule(s)
```
