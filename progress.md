# Queue pc-lines-v: progress

Updated 2026-12-23 14:53:28 PC time (14:53 UTC), runner pid 161608.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1112 battles/h, about 0 min left (ends ~14:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.8, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.33 | - | - | - | 11.5 |
| bb | 123 | 0 | 84.02 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 909 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 896 h before this step started: check it is not stale

### Queue log (last lines)

```
14:38:20 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:38:20 start prep
14:38:22 progress pushed to origin claude/pc-lines-v-progress (every 15 min)
14:40:08 prep exit=0 in 108 s
14:40:08 start livematch
14:40:08 watching livematch: 3 stop rule(s)
14:40:21 progress livematch: 3/248 (1%) battles, 824/h, ETA 18 min, 0 failed, skips 0.0/battle (last 100)
```
