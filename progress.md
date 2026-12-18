# Queue pc-pair1: progress

Updated 2026-12-18 09:36:24 PC time (09:36 UTC), runner pid 181780.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 844 battles/h, about 0 min left (ends ~09:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.2 overall, first 100 6.3, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.95 | - | - | - | 11.4 |
| bb | 62 | 0 | 83.82 | +0.35 (31 robots) | ±0.08 | +0.23 .. +0.47 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 783 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 770 h before this step started: check it is not stale

### lock

**559 of 1224 battles** (46%), 0 failed. Running 34 min, 884 battles/h, about 45 min left (ends ~10:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.3 overall, first 100 19.6, last 100 14.2; engine disables 5.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 189 | 0 | 70.68 | - | - | - | 12.8 |
| aa | 186 | 0 | 70.51 | -0.00 (17 robots) | ±0.02 | -0.03 .. +0.03 | 13.0 |
| pa | 184 | 0 | 79.02 | +0.12 (17 robots) | ±0.02 | +0.09 .. +0.15 | 23.1 |

APS = mean difference over the robots read x 17 panel robots / 1217 pairings.
A/A: aa - c -0.17 pts over 17 robots; 1% band ±0.85 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 559 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24` | halt | ok | 13.9 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 665 battles unrun (about 45 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:50:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:50:57 start prep
08:51:01 progress pushed to origin claude/pc-pair1-progress (every 15 min)
08:53:16 prep exit=0 in 138 s
08:53:16 start livematch
08:53:16 watching livematch: 3 stop rule(s)
08:53:58 progress livematch: 16/124 (13%) battles, 1359/h, ETA 5 min, 0 failed, skips 7.1/battle (last 100), bb +0.24
09:02:05 livematch exit=0 in 528 s
09:02:05 start lock
09:02:05 watching lock: 4 stop rule(s)
09:24:17 progress lock: 381/1224 (31%) battles, 1030/h, ETA 49 min, 0 failed, skips 19.6/battle (last 100), aa -0.00, pa +0.12
```
