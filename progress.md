# Queue pc-ref3: progress

Updated 2026-12-19 00:25:39 PC time (00:25 UTC), runner pid 180268.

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

**255 of 2640 battles** (10%), 0 failed. Running 3 min, 4483 battles/h, about 32 min left (ends ~00:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.7 overall, first 100 22.9, last 100 21.8; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 49 | 0 | 91.04 | - | - | - | 15.4 |
| aa | 52 | 0 | 90.02 | -0.02 (19 robots) | ±0.02 | -0.06 .. +0.02 | 15.9 |
| rf | 50 | 0 | 92.30 | +0.03 (19 robots) | ±0.03 | -0.01 .. +0.07 | 25.9 |
| sm | 53 | 0 | 93.13 | +0.05 (19 robots) | ±0.02 | +0.01 .. +0.09 | 28.2 |
| so | 51 | 0 | 92.90 | +0.04 (19 robots) | ±0.02 | +0.01 .. +0.08 | 28.1 |

APS = mean difference over the robots read x 22 panel robots / 1217 pairings.
A/A: aa - c -1.02 pts over 19 robots; 1% band ±1.64 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 255 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24` | halt | ok | 21.2 a battle over the last 24 (first 24: 25.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2385 battles unrun (about 32 min); every battle already fought is kept and a rerun resumes from it.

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
```
