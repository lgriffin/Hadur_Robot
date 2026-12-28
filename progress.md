# Queue pc-idle-aim: progress

Updated 2026-12-28 10:00:11 PC time (10:00 UTC), runner pid 56980.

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

**539 of 3792 battles** (14%), 0 failed. Running 13 min, 2545 battles/h, about 1.3 h left (ends ~11:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 30.8 overall, first 100 27.6, last 100 34.9; engine disables 133.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 179 | 0 | 98.03 | - | - | - | 31.2 |
| aa | 179 | 0 | 97.56 | -0.49 (143 robots) | ±0.37 | -1.05 .. +0.07 | 30.0 |
| si | 181 | 0 | 97.43 | -0.39 (143 robots) | ±0.51 | -1.17 .. +0.39 | 31.0 |

APS = mean difference over the robots read x 316 panel robots / 316 pairings.
A/A: aa - c -0.49 pts over 143 robots; 1% band ±0.88 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 539 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3253 battles unrun (about 1.3 h); every battle already fought is kept and a rerun resumes from it.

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
```
