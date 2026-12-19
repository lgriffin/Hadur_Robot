# Queue pc-ref3: progress

Updated 2026-12-19 00:55:47 PC time (00:55 UTC), runner pid 180268.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 872 battles/h, about 0 min left (ends ~00:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.0, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.14 | - | - | - | 10.9 |
| bb | 62 | 0 | 84.02 | +0.35 (31 robots) | ±0.08 | +0.24 .. +0.47 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 799 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 786 h before this step started: check it is not stale

### lock

**2538 of 2640 battles** (96%), 0 failed. Running 34 min, 4548 battles/h, about 1 min left (ends ~00:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.3 overall, first 100 22.9, last 100 19.7; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 511 | 0 | 90.74 | - | - | - | 14.9 |
| aa | 509 | 0 | 90.69 | -0.00 (22 robots) | ±0.00 | -0.01 .. +0.00 | 15.1 |
| rf | 506 | 0 | 92.57 | +0.03 (22 robots) | ±0.02 | +0.01 .. +0.06 | 23.6 |
| sm | 505 | 0 | 93.48 | +0.05 (22 robots) | ±0.02 | +0.02 .. +0.08 | 26.5 |
| so | 507 | 0 | 93.50 | +0.05 (22 robots) | ±0.02 | +0.02 .. +0.09 | 26.6 |

APS = mean difference over the robots read x 22 panel robots / 1217 pairings.
A/A: aa - c -0.05 pts over 22 robots; 1% band ±0.52 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2538 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24` | halt | ok | 19.7 a battle over the last 24 (first 24: 25.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 102 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:10:32 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:10:32 start prep
00:10:35 progress pushed to origin claude/pc-ref3-progress (every 15 min)
00:13:42 prep exit=0 in 190 s
00:13:42 start livematch
00:13:42 watching livematch: 3 stop rule(s)
00:14:34 progress livematch: 22/124 (18%) battles, 1542/h, ETA 4 min, 0 failed, skips 5.5/battle (last 100), bb +0.33
00:22:14 livematch exit=0 in 511 s
00:22:14 start lock
00:22:14 watching lock: 4 stop rule(s)
00:44:45 progress lock: 1722/2640 (65%) battles, 4590/h, ETA 12 min, 0 failed, skips 21.8/battle (last 100), aa -0.00, rf +0.04, sm +0.05, so +0.05
```
