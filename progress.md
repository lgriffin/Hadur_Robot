# Queue pc-lines-zr: progress

Updated 2026-12-28 00:47:46 PC time (00:47 UTC), runner pid 53648.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1107 battles/h, about 0 min left (ends ~00:47 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.3 overall, first 100 7.2, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.85 | - | - | - | 12.9 |
| bb | 123 | 0 | 83.86 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.44 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1015 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1002 h before this step started: check it is not stale

### Queue log (last lines)

```
00:32:39 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
00:32:39 start prep
00:32:42 progress pushed to origin claude/pc-lines-zr-progress (every 15 min)
00:34:30 prep exit=0 in 110 s
00:34:30 start livematch
00:34:30 watching livematch: 3 stop rule(s)
00:34:40 progress livematch: 0/248 (0%) battles, 0 failed
```
