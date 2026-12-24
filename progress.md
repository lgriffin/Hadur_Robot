# Queue pc-lines3-b: progress

Updated 2026-12-24 13:22:42 PC time (13:22 UTC), runner pid 187436.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1105 battles/h, about 0 min left (ends ~13:22 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.0, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.69 | - | - | - | 11.8 |
| bb | 123 | 0 | 84.12 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.42 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 931 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 918 h before this step started: check it is not stale

### Queue log (last lines)

```
13:07:34 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
13:07:34 start prep
13:07:37 progress pushed to origin claude/pc-lines3-b-progress (every 15 min)
13:09:23 prep exit=0 in 109 s
13:09:23 start livematch
13:09:23 watching livematch: 3 stop rule(s)
13:09:34 progress livematch: 0/248 (0%) battles, 0 failed
```
