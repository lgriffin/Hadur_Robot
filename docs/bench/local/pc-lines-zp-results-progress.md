# Queue pc-lines-zp: progress

Updated 2026-12-27 15:15:58 PC time (15:15 UTC), runner pid 52668.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1050 battles/h, about 0 min left (ends ~15:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.5, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.82 | - | - | - | 12.8 |
| bb | 124 | 0 | 83.75 | +0.33 (31 robots) | ±0.05 | +0.25 .. +0.41 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1005 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 992 h before this step started: check it is not stale

### scan

**122 of 144 battles** (85%), 0 failed. Running 3 min, 2532 battles/h, about 1 min left (ends ~15:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 27.2 overall, first 100 27.3, last 100 27.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 43 | 0 | 86.05 | - | - | - | 27.1 |
| aa | 41 | 0 | 86.05 | +0.00 (2 robots) | ±0.44 | -0.67 .. +0.67 | 26.2 |
| ln | 38 | 0 | 87.85 | +1.80 (2 robots) | ±0.06 | +1.71 .. +1.89 | 28.5 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.00 pts over 2 robots; 1% band ±1.80 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 122 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 28.5 a battle over the last 24 (first 24: 28.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 22 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:56:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:56:48 start prep
14:56:50 progress pushed to origin claude/pc-lines-zp-progress (every 15 min)
14:58:54 prep exit=0 in 126 s
14:58:54 start livematch
14:58:54 watching livematch: 3 stop rule(s)
14:59:50 progress livematch: 32/248 (13%) battles, 2081/h, ETA 6 min, 0 failed, skips 7.1/battle (last 100), bb +0.25
15:13:04 livematch exit=0 in 850 s
15:13:04 start scan
15:13:04 watching scan: 4 stop rule(s)
```
