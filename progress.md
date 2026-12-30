# Queue pc-removal-sweep: progress

Updated 2026-12-30 13:49:27 PC time (13:49 UTC), runner pid 4264.

- `prep` done, exit 0 in 8 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan-vl` pending
- `scan-wv` pending
- `scan-wa` pending
- `scan-wb` pending
- `scan-sh` pending
- `scan-cc` pending
- `scan-em` pending
- `scan-ra` pending
- `read` pending
- `pr` pending

### livematch

**170 of 248 battles** (69%), 0 failed. Running 7 min, 1422 battles/h, about 3 min left (ends ~13:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 7.3, last 100 7.7; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 84 | 0 | 70.79 | - | - | - | 13.8 |
| bb | 86 | 0 | 83.25 | +0.31 (30 robots) | ±0.08 | +0.19 .. +0.43 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 170 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 78 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1076 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1063 h before this step started: check it is not stale

### Queue log (last lines)

```
13:34:19 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
13:34:19 start prep
13:34:22 progress pushed to origin claude/pc-removal-sweep-progress (every 15 min)
13:42:16 prep exit=0 in 476 s
13:42:16 start livematch
13:42:16 watching livematch: 3 stop rule(s)
13:42:23 progress livematch: 0/248 (0%) battles, 0 failed
```
