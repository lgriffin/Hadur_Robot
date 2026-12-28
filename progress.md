# Queue pc-shield-live: progress

Updated 2026-12-28 01:05:08 PC time (01:05 UTC), runner pid 16428.

- `prep` done, exit 0 in 1 min
- `livematch` running
- `scanlive` pending
- `scantight` pending
- `read` pending
- `pr` pending

### livematch

**244 of 248 battles** (98%), 0 failed. Running 14 min, 1036 battles/h, about 0 min left (ends ~01:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.5, last 100 6.5; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.16 | - | - | - | 11.8 |
| bb | 122 | 0 | 84.14 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 244 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1015 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1002 h before this step started: check it is not stale

### Queue log (last lines)

```
00:50:01 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
00:50:01 start prep
00:50:04 progress pushed to origin claude/pc-shield-live-progress (every 15 min)
00:51:01 prep exit=0 in 59 s
00:51:01 start livematch
00:51:01 watching livematch: 3 stop rule(s)
00:51:02 progress livematch: 0/248 (0%) battles, 0 failed
```
