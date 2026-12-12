# Queue pc-peak-k: progress

Updated 2026-12-12 23:52:35 PC time (23:52 UTC), runner pid 109208.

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

**186 of 240 battles** (78%), 0 failed. Running 24 min, 456 battles/h, about 7 min left (ends ~23:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.5 overall, first 100 10.3, last 100 8.7; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 37 | 0 | 41.82 | - | - | - | 9.0 |
| aa | 38 | 0 | 42.54 | +0.72 (2 robots) | ±0.98 | -0.78 .. +2.21 | 9.4 |
| k2 | 39 | 0 | 40.96 | -1.21 (2 robots) | ±2.92 | -5.69 .. +3.26 | 9.8 |
| k3 | 37 | 0 | 42.78 | +0.61 (2 robots) | ±1.69 | -1.98 .. +3.20 | 9.5 |
| k5 | 35 | 0 | 44.31 | +2.14 (2 robots) | ±0.61 | +1.21 .. +3.06 | 9.9 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.72 pts over 2 robots; 1% band ±1.91 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 186 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.0 a battle over the last 24 (first 24: 9.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 54 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
23:44:31 progress scan: 123/240 (51%) battles, 449/h, ETA 16 min, 0 failed, skips 10.0/battle (last 100), aa +0.27, k2 -2.57, k3 +0.11, k5 +2.21
```
