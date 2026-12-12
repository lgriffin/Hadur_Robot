# Queue pc-peak-k: progress

Updated 2026-12-12 23:37:28 PC time (23:37 UTC), runner pid 109208.

- `prep` done, exit 0 in 6 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1011 battles/h, about 0 min left (ends ~23:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.8 overall, first 100 12.5, last 100 15.4; engine disables 25.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.89 | - | - | - | 24.7 |
| bb | 124 | 0 | 83.76 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.45 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 654 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 641 h before this step started: check it is not stale

### scan

**65 of 240 battles** (27%), 0 failed. Running 9 min, 416 battles/h, about 25 min left (ends ~00:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 65 10.7, last 65 10.7; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 11 | 0 | 43.47 | - | - | - | 8.5 |
| aa | 14 | 0 | 43.42 | -0.05 (2 robots) | ±4.04 | -6.23 .. +6.13 | 10.1 |
| k2 | 13 | 0 | 37.98 | -5.68 (2 robots) | ±1.26 | -7.61 .. -3.74 | 12.4 |
| k3 | 13 | 0 | 43.24 | -0.42 (2 robots) | ±0.82 | -1.67 .. +0.83 | 10.4 |
| k5 | 14 | 0 | 43.93 | +0.28 (2 robots) | ±0.62 | -0.68 .. +1.23 | 11.9 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c -0.05 pts over 2 robots; 1% band ±3.33 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 65 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.9 a battle over the last 24 (first 24: 9.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 175 battles unrun (about 25 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:22:11 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1540
22:22:11 skip scan (after livematch, which has not finished exit=0)
22:22:11 skip read (after scan, which has not finished exit=0)
22:22:11 skip pr (after read, which has not finished exit=0)
22:22:11 ALLDONE
23:07:13 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:07:13 start prep
23:07:18 progress pushed to origin claude/pc-peak-k-progress (every 15 min)
23:13:23 prep exit=0 in 370 s
23:13:23 start livematch
23:13:23 watching livematch: 3 stop rule(s)
23:14:16 progress livematch: 26/248 (10%) battles, 1752/h, ETA 8 min, 0 failed, skips 12.7/battle (last 100), bb +0.31
23:28:06 livematch exit=0 in 882 s
23:28:06 start scan
23:28:06 watching scan: 4 stop rule(s)
```
