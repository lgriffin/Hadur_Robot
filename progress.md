# Queue pc-late-exit-cg: progress

Updated 2026-12-28 23:42:48 PC time (23:42 UTC), runner pid 25036.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `half` pending
- `live` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1106 battles/h, about 0 min left (ends ~23:42 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.5, last 100 7.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.46 | - | - | - | 12.9 |
| bb | 123 | 0 | 83.95 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1038 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1025 h before this step started: check it is not stale

### Queue log (last lines)

```
23:27:41 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
23:27:41 start prep
23:27:45 progress pushed to origin claude/pc-late-exit-cg-progress (every 15 min)
23:29:31 prep exit=0 in 109 s
23:29:31 start livematch
23:29:31 watching livematch: 3 stop rule(s)
23:29:42 progress livematch: 0/248 (0%) battles, 0 failed
```
