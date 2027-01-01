# Queue pc-older-surf: progress

Updated 2027-01-01 06:43:30 PC time (06:43 UTC), runner pid 38768.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1139 battles/h, about 0 min left (ends ~06:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 8.0, last 100 8.2; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.66 | - | - | - | 13.3 |
| bb | 124 | 0 | 83.57 | +0.33 (31 robots) | ±0.06 | +0.23 .. +0.43 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1117 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1104 h before this step started: check it is not stale

### Queue log (last lines)

```
06:28:23 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
06:28:23 start prep
06:28:26 progress pushed to origin claude/pc-older-surf-progress (every 15 min)
06:30:26 prep exit=0 in 123 s
06:30:26 start livematch
06:30:26 watching livematch: 3 stop rule(s)
06:31:24 progress livematch: 25/248 (10%) battles, 1541/h, ETA 9 min, 0 failed, skips 7.3/battle (last 100), bb +0.40
06:43:30 livematch exit=0 in 783 s
```
