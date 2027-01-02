# Queue pc-open-lines: progress

Updated 2027-01-02 07:18:21 PC time (07:18 UTC), runner pid 17832.

- `prep` done, exit 0 in 5 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan-k1` pending
- `scan-k2` pending
- `scan-k3` pending
- `scan-k4` pending
- `read` pending
- `pr` pending

### livematch

**230 of 248 battles** (93%), 0 failed. Running 10 min, 1316 battles/h, about 1 min left (ends ~07:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.1, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 115 | 0 | 69.91 | - | - | - | 12.2 |
| bb | 115 | 0 | 83.71 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 230 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 18 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1141 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1128 h before this step started: check it is not stale

### Queue log (last lines)

```
07:03:14 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
07:03:14 start prep
07:03:17 progress pushed to origin claude/pc-open-lines-progress (every 15 min)
07:07:52 prep exit=0 in 277 s
07:07:52 start livematch
07:07:52 watching livematch: 3 stop rule(s)
07:08:16 progress livematch: 6/248 (2%) battles, 893/h, ETA 16 min, 0 failed, skips 9.2/battle (last 100), bb +0.20
```
