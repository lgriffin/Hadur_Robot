# Queue pc-holders: progress

Updated 2027-01-01 02:41:51 PC time (02:41 UTC), runner pid 1832.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1014 battles/h, about 0 min left (ends ~02:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.2, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.78 | - | - | - | 12.4 |
| bb | 124 | 0 | 83.64 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.45 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1113 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1100 h before this step started: check it is not stale

### scan

**105 of 288 battles** (36%), 0 failed. Running 13 min, 467 battles/h, about 23 min left (ends ~03:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.6 overall, first 100 10.8, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 36 | 0 | 50.11 | - | - | - | 10.2 |
| aa | 33 | 0 | 50.76 | +0.64 (4 robots) | ±1.76 | -2.05 .. +3.34 | 10.3 |
| hl | 36 | 0 | 58.04 | +7.63 (4 robots) | ±3.40 | +2.42 .. +12.83 | 11.3 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c +0.64 pts over 4 robots; 1% band ±1.99 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 105 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms hl` | halt | ok | 10.4 a battle over the last 24 (first 24: 12.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 183 battles unrun (about 23 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:11:37 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
02:11:37 start prep
02:11:39 progress pushed to origin claude/pc-holders-progress (every 15 min)
02:13:42 prep exit=0 in 125 s
02:13:42 start livematch
02:13:42 watching livematch: 3 stop rule(s)
02:14:38 progress livematch: 20/248 (8%) battles, 1277/h, ETA 11 min, 0 failed, skips 7.0/battle (last 100), bb +0.38
02:28:22 livematch exit=0 in 880 s
02:28:22 start scan
02:28:22 watching scan: 4 stop rule(s)
```
