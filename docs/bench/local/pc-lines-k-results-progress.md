# Queue pc-lines-k: progress

Updated 2026-12-21 13:35:47 PC time (13:35 UTC), runner pid 138648.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1065 battles/h, about 0 min left (ends ~13:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.1, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.33 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.05 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 860 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 847 h before this step started: check it is not stale

### scan

**64 of 72 battles** (89%), 0 failed. Running 2 min, 1596 battles/h, about 0 min left (ends ~13:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.9 overall, first 64 18.9, last 64 18.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 20 | 0 | 74.42 | - | - | - | 15.0 |
| aa | 22 | 0 | 72.63 | -1.78 (1 robots) | - | - | 15.0 |
| ln | 22 | 0 | 79.49 | +6.00 (1 robots) | - | - | 26.3 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -1.78 pts over 1 robots; 1% band ±2.55 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | waiting | 22 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:17:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:17:38 start prep
13:17:40 progress pushed to origin claude/pc-lines-k-progress (every 15 min)
13:19:24 prep exit=0 in 106 s
13:19:24 start livematch
13:19:24 watching livematch: 3 stop rule(s)
13:19:39 progress livematch: 3/248 (1%) battles, 766/h, ETA 19 min, 0 failed, skips 0.3/battle (last 100)
13:33:22 livematch exit=0 in 837 s
13:33:22 start scan
13:33:22 watching scan: 4 stop rule(s)
```
