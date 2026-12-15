# Queue pc-cover-tinypk: progress

Updated 2026-12-15 15:03:06 PC time (15:03 UTC), runner pid 162196.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1075 battles/h, about 0 min left (ends ~14:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.9, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.17 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.93 | +0.35 (31 robots) | ±0.06 | +0.25 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 717 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 704 h before this step started: check it is not stale

### scan

**205 of 288 battles** (71%), 0 failed. Running 30 min, 412 battles/h, about 12 min left (ends ~15:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.5, last 100 10.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 68 | 0 | 63.56 | - | - | - | 10.9 |
| aa | 68 | 0 | 62.42 | -1.51 (4 robots) | ±1.26 | -3.45 .. +0.42 | 10.6 |
| tp | 69 | 0 | 65.22 | +2.96 (4 robots) | ±1.16 | +1.19 .. +4.74 | 10.8 |

APS = mean difference over the robots read x 4 panel robots / 3 pairings.
A/A: aa - c -1.14 pts over 4 robots; 1% band ±1.42 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 205 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.2 a battle over the last 24 (first 24: 14.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 83 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:17:40 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:17:40 start prep
14:17:43 progress pushed to origin claude/pc-cover-tinypk-progress (every 15 min)
14:19:26 prep exit=0 in 105 s
14:19:26 start livematch
14:19:26 watching livematch: 3 stop rule(s)
14:19:41 progress livematch: 4/248 (2%) battles, 950/h, ETA 15 min, 0 failed, skips 0.2/battle (last 100)
14:33:17 livematch exit=0 in 830 s
14:33:17 start scan
14:33:17 watching scan: 4 stop rule(s)
14:49:59 progress scan: 124/288 (43%) battles, 445/h, ETA 22 min, 0 failed, skips 10.5/battle (last 100), aa -1.29, tp +2.81
```
