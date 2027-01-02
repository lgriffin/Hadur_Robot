# Queue pc-hadak-3: progress

Updated 2027-01-02 06:47:47 PC time (06:47 UTC), runner pid 61416.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**242 of 248 battles** (98%), 0 failed. Running 12 min, 1187 battles/h, about 0 min left (ends ~06:48 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.7 overall, first 100 7.2, last 100 6.9; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 119 | 0 | 70.93 | - | - | - | 13.4 |
| bb | 123 | 0 | 84.08 | +0.33 (31 robots) | ±0.06 | +0.25 .. +0.42 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 242 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 6 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1141 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1128 h before this step started: check it is not stale

### Queue log (last lines)

```
06:32:39 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
06:32:39 start prep
06:32:42 progress pushed to origin claude/pc-hadak-3-progress (every 15 min)
06:35:33 prep exit=0 in 173 s
06:35:33 start livematch
06:35:33 watching livematch: 3 stop rule(s)
06:35:41 progress livematch: 0/248 (0%) battles, 0 failed
```
