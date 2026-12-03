# Queue pc-simplelock: progress

Updated 2026-12-03 01:40:01 PC time (01:40 UTC), runner pid 56952.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 896 battles/h, about 0 min left (ends ~22:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.2, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.65 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.06 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 413 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 400 h before this step started: check it is not stale

### census

**3229 of 7272 battles** (44%), 0 failed. Running 2.9 h, 978 battles/h, about 4.1 h left (ends ~05:47 PC time). Last battle -0 min ago.
Skipped turns a battle: 36.3 overall, first 100 36.1, last 100 38.9; engine disables 1167.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1078 | 0 | 93.85 | - | - | - | 37.1 |
| aa | 1078 | 0 | 93.86 | +0.05 (837 robots) | ±0.22 | -0.29 .. +0.38 | 35.6 |
| sk | 1073 | 0 | 93.64 | -0.23 (835 robots) | ±0.21 | -0.55 .. +0.09 | 36.2 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.05 pts over 837 robots; 1% band ±0.36 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3229 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 39.2 a battle over the last 200 (first 200: 35.7) |
| `stall 30m` | halt | ok | last battle -0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.05 pts over 837 robots, stop band ±0.41 |
| `futility sk below 0.02 after 30%` | finish | ok | sk -0.23, best case +0.09 APS vs bar +0.02 |

Stopping now would leave 4043 battles unrun (about 4.1 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:37:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:37:48 start prep
22:37:50 progress pushed to origin claude/pc-simplelock-progress (every 15 min)
22:39:54 prep exit=0 in 126 s
22:39:54 start livematch
22:39:54 watching livematch: 3 stop rule(s)
22:40:49 progress livematch: 27/124 (22%) battles, 1789/h, ETA 3 min, 0 failed, skips 5.0/battle (last 100), bb +0.17
22:48:12 livematch exit=0 in 498 s
22:48:12 start census
22:48:12 watching census: 6 stop rule(s)
23:11:07 progress census: 482/7272 (7%) battles, 1263/h, ETA 5.4 h, 0 failed, skips 39.0/battle (last 100), aa +0.22, sk -0.27
23:41:26 progress census: 1102/7272 (15%) battles, 1216/h, ETA 5.1 h, 0 failed, skips 27.1/battle (last 100), aa +0.14, sk -0.27
00:11:44 progress census: 1702/7272 (23%) battles, 1174/h, ETA 4.7 h, 0 failed, skips 31.2/battle (last 100), aa -0.00, sk -0.22
00:42:06 progress census: 2262/7272 (31%) battles, 1108/h, ETA 4.5 h, 0 failed, skips 34.4/battle (last 100), aa +0.00, sk -0.24
01:12:28 progress census: 2787/7272 (38%) battles, 1040/h, ETA 4.3 h, 0 failed, skips 42.5/battle (last 100), aa +0.04, sk -0.25
```
