# Queue pc-holders: progress

Updated 2027-01-01 03:20:07 PC time (03:20 UTC), runner pid 1832.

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

**286 of 288 battles** (99%), 0 failed. Running 52 min, 252 battles/h, about 0 min left (ends ~03:20 PC time). Last battle 2 min ago.
Skipped turns a battle: 10.3 overall, first 100 10.8, last 100 8.9; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 50.63 | - | - | - | 9.7 |
| aa | 96 | 0 | 51.04 | +0.40 (4 robots) | ±0.81 | -0.83 .. +1.64 | 10.0 |
| hl | 94 | 0 | 57.59 | +6.75 (4 robots) | ±3.50 | +1.40 .. +12.11 | 11.1 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c +0.40 pts over 4 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 286 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms hl` | halt | ok | 9.2 a battle over the last 24 (first 24: 12.0) |
| `stall 30m` | halt | ok | last battle 2 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
02:44:52 progress scan: 116/288 (40%) battles, 422/h, ETA 24 min, 0 failed, skips 10.2/battle (last 100), aa +0.82, hl +7.66
03:15:05 progress scan: 280/288 (97%) battles, 328/h, ETA 1 min, 0 failed, skips 9.2/battle (last 100), aa +0.42, hl +6.72
```
