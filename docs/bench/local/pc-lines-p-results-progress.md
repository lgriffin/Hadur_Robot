# Queue pc-lines-p: progress

Updated 2026-12-22 19:05:23 PC time (19:05 UTC), runner pid 154160.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 17 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 17 min, 875 battles/h, about 0 min left (ends ~19:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.6 overall, first 100 16.3, last 100 27.1; engine disables 15.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.95 | - | - | - | 32.8 |
| bb | 124 | 0 | 83.83 | +0.35 (31 robots) | ±0.06 | +0.27 .. +0.44 | 14.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 889 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 876 h before this step started: check it is not stale

### scan

**64 of 72 battles** (89%), 0 failed. Running 2 min, 2069 battles/h, about 0 min left (ends ~19:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.5 overall, first 64 19.5, last 64 19.5; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 22 | 0 | 93.72 | - | - | - | 19.7 |
| aa | 21 | 0 | 93.16 | -0.56 (1 robots) | - | - | 16.3 |
| ln | 21 | 0 | 95.78 | +2.33 (1 robots) | - | - | 22.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.56 pts over 1 robots; 1% band ±2.52 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | waiting | 21 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:44:06 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:44:06 start prep
18:44:24 progress pushed to origin claude/pc-lines-p-progress (every 15 min)
18:46:29 prep exit=0 in 142 s
18:46:29 start livematch
18:46:29 watching livematch: 3 stop rule(s)
18:47:08 progress livematch: 8/248 (3%) battles, 749/h, ETA 19 min, 0 failed, skips 5.9/battle (last 100), bb +0.42
19:03:29 livematch exit=0 in 1019 s
19:03:29 start scan
19:03:29 watching scan: 4 stop rule(s)
```
