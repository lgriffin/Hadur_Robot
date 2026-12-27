# Queue pc-gauntlet: progress

Updated 2026-12-27 22:41:45 PC time (22:41 UTC), runner pid 49804.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `c` running
- `aa` pending
- `ct` pending
- `rc` pending
- `hb` pending
- `gate` pending
- `host` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 878 battles/h, about 0 min left (ends ~22:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.5, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.59 | - | - | - | 11.3 |
| bb | 62 | 0 | 83.70 | +0.33 (31 robots) | ±0.08 | +0.22 .. +0.45 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1013 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1000 h before this step started: check it is not stale

### c

**18 battles**, 0 failed. Running 3 min, 346 battles/h. Last battle 0 min ago.
Skipped turns a battle: 15.3 overall, first 18 15.3, last 18 15.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 18 |
| `skips 150 over 24` | halt | waiting | 18 of 24 battles to read |
| `stall 60m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
22:26:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:26:38 start prep
22:26:41 progress pushed to origin claude/pc-gauntlet-progress (every 15 min)
22:30:09 prep exit=0 in 211 s
22:30:10 start livematch
22:30:10 watching livematch: 3 stop rule(s)
22:30:40 progress livematch: 7/124 (6%) battles, 834/h, ETA 8 min, 0 failed, skips 9.1/battle (last 100), bb +0.16
22:38:38 livematch exit=0 in 508 s
22:38:38 start c
22:38:38 watching c: 3 stop rule(s)
```
