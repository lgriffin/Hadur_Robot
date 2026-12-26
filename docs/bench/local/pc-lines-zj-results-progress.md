# Queue pc-lines-zj: progress

Updated 2026-12-26 14:53:29 PC time (14:53 UTC), runner pid 860.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1095 battles/h, about 0 min left (ends ~14:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.9, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.83 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.94 | +0.33 (31 robots) | ±0.05 | +0.25 .. +0.42 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 981 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 968 h before this step started: check it is not stale

### scan

**71 of 72 battles** (99%), 0 failed. Running 27 min, 160 battles/h, about 0 min left (ends ~14:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.5 overall, first 71 12.5, last 71 12.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 58.75 | - | - | - | 12.4 |
| aa | 23 | 0 | 61.77 | +3.02 (1 robots) | - | - | 12.2 |
| ln | 24 | 0 | 66.26 | +6.03 (1 robots) | - | - | 13.0 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +3.02 pts over 1 robots; 1% band ±2.41 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 71 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 13.0 a battle over the last 24 (first 24: 13.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:59:29 skip scan (after livematch, which has not finished exit=0)
10:59:29 skip read (after scan, which has not finished exit=0)
10:59:29 skip pr (after read, which has not finished exit=0)
10:59:29 ALLDONE
14:11:09 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:11:09 start prep
14:11:12 progress pushed to origin claude/pc-lines-zj-progress (every 15 min)
14:13:18 prep exit=0 in 129 s
14:13:18 start livematch
14:13:18 watching livematch: 3 stop rule(s)
14:14:11 progress livematch: 32/248 (13%) battles, 2203/h, ETA 6 min, 0 failed, skips 6.8/battle (last 100), bb +0.34
14:26:53 livematch exit=0 in 815 s
14:26:53 start scan
14:26:53 watching scan: 4 stop rule(s)
14:44:25 progress scan: 49/72 (68%) battles, 168/h, ETA 8 min, 0 failed, skips 13.4/battle (last 100), aa +4.31, ln +7.86
```
