# Queue pc-pairmap: progress

Updated 2026-12-28 03:32:29 PC time (03:32 UTC), runner pid 50920.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 9 min
- `map` running
- `rank` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 844 battles/h, about 0 min left (ends ~02:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.2 overall, first 100 6.2, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.58 | - | - | - | 11.1 |
| bb | 62 | 0 | 84.11 | +0.34 (31 robots) | ±0.08 | +0.23 .. +0.46 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1017 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1004 h before this step started: check it is not stale

### map

**1165 battles**, 0 failed. Running 56 min, 1251 battles/h. Last battle 0 min ago.
Skipped turns a battle: 24.0 overall, first 100 20.9, last 100 24.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 60` | halt | ok | 0 failed of 1165 |
| `skips 60 over 24` | halt | ok | 14.5 a battle over the last 24 (first 24: 21.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
02:27:03 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
02:27:03 start prep
02:27:06 progress pushed to origin claude/pc-pairmap-progress (every 15 min)
02:27:48 prep exit=0 in 45 s
02:27:48 start livematch
02:27:48 watching livematch: 3 stop rule(s)
02:28:03 progress livematch: 1/124 (1%) battles, 238/h, ETA 31 min, 0 failed, skips 0.0/battle (last 100)
02:36:37 livematch exit=0 in 528 s
02:36:37 start map
02:36:37 watching map: 3 stop rule(s)
02:58:15 progress map: 467 battles, 1295/h, 0 failed, skips 27.7/battle (last 100)
03:28:27 progress map: 1071 battles, 1240/h, 0 failed, skips 23.0/battle (last 100)
```
