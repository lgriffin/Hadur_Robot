# Queue pc-cross-fire: progress

Updated 2026-12-28 13:42:13 PC time (13:42 UTC), runner pid 41328.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1119 battles/h, about 0 min left (ends ~13:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 6.7, last 100 7.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.53 | - | - | - | 12.5 |
| bb | 121 | 0 | 83.50 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.42 | 2.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1028 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1015 h before this step started: check it is not stale

### Queue log (last lines)

```
13:27:05 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
13:27:05 start prep
13:27:08 progress pushed to origin claude/pc-cross-fire-progress (every 15 min)
13:29:04 prep exit=0 in 119 s
13:29:04 start livematch
13:29:04 watching livematch: 3 stop rule(s)
13:29:06 progress livematch: 0/248 (0%) battles, 0 failed
```
