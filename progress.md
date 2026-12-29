# Queue pc-ref-mem: progress

Updated 2026-12-29 14:18:01 PC time (14:18 UTC), runner pid 10168.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 903 battles/h, about 0 min left (ends ~13:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.5, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.72 | - | - | - | 11.9 |
| bb | 124 | 0 | 83.82 | +0.33 (31 robots) | ±0.06 | +0.25 .. +0.42 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1052 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1039 h before this step started: check it is not stale

### scan

**49 of 288 battles** (17%), 0 failed. Running 26 min, 113 battles/h, about 2.1 h left (ends ~16:25 PC time). Last battle 1 min ago.
Skipped turns a battle: 21.6 overall, first 49 21.6, last 49 21.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 14 | 0 | 63.98 | - | - | - | 15.9 |
| aa | 17 | 0 | 61.38 | -2.60 (2 robots) | ±0.50 | -3.36 .. -1.84 | 15.1 |
| am | 18 | 0 | 65.76 | +3.21 (2 robots) | ±3.27 | -1.79 .. +8.21 | 32.2 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c -2.60 pts over 2 robots; 1% band ±2.98 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 49 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 23.2 a battle over the last 24 (first 24: 18.9) |
| `stall 60m` | halt | ok | last battle 1 min ago |

Stopping now would leave 239 battles unrun (about 2.1 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:32:41 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
13:32:41 start prep
13:32:44 progress pushed to origin claude/pc-ref-mem-progress (every 15 min)
13:35:28 prep exit=0 in 166 s
13:35:28 start livematch
13:35:28 watching livematch: 3 stop rule(s)
13:35:43 progress livematch: 2/248 (1%) battles, 477/h, ETA 31 min, 0 failed, skips 6.5/battle (last 100), bb +0.14
13:51:57 livematch exit=0 in 989 s
13:51:57 start scan
13:51:57 watching scan: 4 stop rule(s)
14:05:56 progress scan: 23/288 (8%) battles, 99/h, ETA 2.7 h, 0 failed, skips 18.3/battle (last 100), aa -2.96, am +0.32
```
