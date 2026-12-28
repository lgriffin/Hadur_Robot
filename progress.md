# Queue pc-idle-aim: progress

Updated 2026-12-28 11:16:04 PC time (11:16 UTC), runner pid 56980.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `turnlog` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1076 battles/h, about 0 min left (ends ~09:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.3, last 100 8.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.20 | - | - | - | 12.1 |
| bb | 124 | 0 | 83.60 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1024 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1011 h before this step started: check it is not stale

### scan

**3767 of 3792 battles** (99%), 0 failed. Running 1.5 h, 2526 battles/h, about 1 min left (ends ~11:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 31.2 overall, first 100 27.6, last 100 26.4; engine disables 947.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1254 | 0 | 97.40 | - | - | - | 31.7 |
| aa | 1257 | 0 | 97.45 | +0.05 (316 robots) | ±0.20 | -0.26 .. +0.36 | 31.9 |
| si | 1256 | 0 | 97.36 | -0.06 (316 robots) | ±0.21 | -0.37 .. +0.26 | 30.0 |

APS = mean difference over the robots read x 316 panel robots / 316 pairings.
A/A: aa - c +0.05 pts over 316 robots; 1% band ±0.33 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3767 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 25 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:29:56 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
09:29:56 start prep
09:29:59 progress pushed to origin claude/pc-idle-aim-progress (every 15 min)
09:33:39 prep exit=0 in 223 s
09:33:39 start livematch
09:33:39 watching livematch: 3 stop rule(s)
09:33:57 progress livematch: 3/248 (1%) battles, 597/h, ETA 25 min, 0 failed, skips 0.7/battle (last 100)
09:47:29 livematch exit=0 in 829 s
09:47:29 start scan
09:47:29 watching scan: 3 stop rule(s)
10:04:14 progress scan: 712/3792 (19%) battles, 2550/h, ETA 1.2 h, 0 failed, skips 37.4/battle (last 100), aa -0.21, si -0.32
10:34:36 progress scan: 2016/3792 (53%) battles, 2574/h, ETA 41 min, 0 failed, skips 33.6/battle (last 100), aa +0.04, si -0.16
11:04:56 progress scan: 3283/3792 (87%) battles, 2504/h, ETA 12 min, 0 failed, skips 26.1/battle (last 100), aa +0.05, si -0.05
```
