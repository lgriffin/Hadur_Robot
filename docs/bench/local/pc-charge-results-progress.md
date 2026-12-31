# Queue pc-charge: progress

Updated 2026-12-31 14:59:43 PC time (14:59 UTC), runner pid 47128.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 12 min
- `read` done, exit 0 in 0 min
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1069 battles/h, about 0 min left (ends ~14:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 7.6, last 100 8.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.12 | - | - | - | 13.4 |
| bb | 124 | 0 | 84.31 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.43 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1101 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1088 h before this step started: check it is not stale

### scan

**1440 of 1440 battles** (100%), 0 failed. Running 12 min, 7192 battles/h, about 0 min left (ends ~14:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 100 18.2, last 100 16.9; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 480 | 0 | 85.37 | - | - | - | 17.0 |
| aa | 480 | 0 | 85.27 | -0.10 (20 robots) | ±0.24 | -0.47 .. +0.27 | 17.0 |
| nd | 480 | 0 | 87.45 | +2.13 (20 robots) | ±0.68 | +1.10 .. +3.16 | 17.9 |

APS = mean difference over the robots read x 20 panel robots / 20 pairings.
A/A: aa - c -0.10 pts over 20 robots; 1% band ±0.53 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1440 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms nd` | halt | ok | 16.8 a battle over the last 24 (first 24: 19.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:31:34 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:31:34 start prep
14:31:37 progress pushed to origin claude/pc-charge-progress (every 15 min)
14:33:37 prep exit=0 in 123 s
14:33:37 start livematch
14:33:37 watching livematch: 3 stop rule(s)
14:34:35 progress livematch: 30/248 (12%) battles, 1850/h, ETA 7 min, 0 failed, skips 7.2/battle (last 100), bb +0.33
14:47:32 livematch exit=0 in 835 s
14:47:32 start scan
14:47:32 watching scan: 4 stop rule(s)
14:59:33 scan exit=0 in 721 s
14:59:33 start read
14:59:43 read exit=0 in 10 s
```
