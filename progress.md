# Queue pc-lines-m: progress

Updated 2026-12-21 14:29:16 PC time (14:29 UTC), runner pid 177584.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1105 battles/h, about 0 min left (ends ~14:29 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.0, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.80 | - | - | - | 11.7 |
| bb | 123 | 0 | 84.06 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 861 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 848 h before this step started: check it is not stale

### Queue log (last lines)

```
14:14:08 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:14:08 start prep
14:14:11 progress pushed to origin claude/pc-lines-m-progress (every 15 min)
14:15:57 prep exit=0 in 109 s
14:15:57 start livematch
14:15:57 watching livematch: 3 stop rule(s)
14:16:09 progress livematch: 0/248 (0%) battles, 0 failed
```
