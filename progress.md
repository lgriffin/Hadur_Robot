# Queue pc-lines-zp: progress

Updated 2026-12-27 15:11:55 PC time (15:11 UTC), runner pid 52668.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1129 battles/h, about 0 min left (ends ~15:12 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.5, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.88 | - | - | - | 12.9 |
| bb | 123 | 0 | 83.74 | +0.33 (31 robots) | ±0.05 | +0.25 .. +0.41 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1005 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 992 h before this step started: check it is not stale

### Queue log (last lines)

```
14:56:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:56:48 start prep
14:56:50 progress pushed to origin claude/pc-lines-zp-progress (every 15 min)
14:58:54 prep exit=0 in 126 s
14:58:54 start livematch
14:58:54 watching livematch: 3 stop rule(s)
14:59:50 progress livematch: 32/248 (13%) battles, 2081/h, ETA 6 min, 0 failed, skips 7.1/battle (last 100), bb +0.25
```
