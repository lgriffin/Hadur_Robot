# Queue pc-late-aim: progress

Updated 2026-12-25 18:17:35 PC time (18:17 UTC), runner pid 135680.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `half` pending
- `quarter` pending
- `live` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1120 battles/h, about 0 min left (ends ~18:17 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.5, last 100 7.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.23 | - | - | - | 12.5 |
| bb | 123 | 0 | 83.79 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.42 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 960 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 947 h before this step started: check it is not stale

### Queue log (last lines)

```
18:02:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:02:26 start prep
18:02:29 progress pushed to origin claude/pc-late-aim-progress (every 15 min)
18:04:27 prep exit=0 in 120 s
18:04:27 start livematch
18:04:27 watching livematch: 3 stop rule(s)
18:05:28 progress livematch: 33/248 (13%) battles, 1964/h, ETA 7 min, 0 failed, skips 7.2/battle (last 100), bb +0.34
```
