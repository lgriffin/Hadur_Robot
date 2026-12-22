# Queue pc-skips-pack: progress

Updated 2026-12-22 08:11:58 PC time (08:11 UTC), runner pid 198684.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1118 battles/h, about 0 min left (ends ~08:12 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.2, last 100 7.0; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.73 | - | - | - | 12.3 |
| bb | 123 | 0 | 83.92 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 878 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 865 h before this step started: check it is not stale

### Queue log (last lines)

```
07:56:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:56:51 start prep
07:56:54 progress pushed to origin claude/pc-skips-pack-progress (every 15 min)
07:58:49 prep exit=0 in 118 s
07:58:49 start livematch
07:58:49 watching livematch: 3 stop rule(s)
07:58:51 progress livematch: 0/248 (0%) battles, 0 failed
```
