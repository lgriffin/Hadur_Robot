# Queue pc-dd17-ref: progress

Updated 2026-12-24 14:20:39 PC time (14:20 UTC), runner pid 200244.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 9 min
- `c` done, exit 0 in 3 min
- `aa` pending
- `po` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 862 battles/h, about 0 min left (ends ~14:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.8, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.82 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.12 | +0.34 (31 robots) | ±0.08 | +0.21 .. +0.46 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 932 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 919 h before this step started: check it is not stale

### c

**48 battles**, 0 failed. Running 3 min, 972 battles/h. Last battle 0 min ago.
Skipped turns a battle: 8.1 overall, first 48 8.1, last 48 8.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `skips 60 over 24` | halt | ok | 7.3 a battle over the last 24 (first 24: 8.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
14:05:30 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:05:30 start prep
14:05:33 progress pushed to origin claude/pc-dd17-ref-progress (every 15 min)
14:09:04 prep exit=0 in 213 s
14:09:04 start livematch
14:09:04 watching livematch: 3 stop rule(s)
14:09:32 progress livematch: 9/124 (7%) battles, 1147/h, ETA 6 min, 0 failed, skips 9.3/battle (last 100), bb -0.08
14:17:41 livematch exit=0 in 517 s
14:17:41 start c
14:17:41 watching c: 3 stop rule(s)
14:20:39 c exit=0 in 177 s
```
