# Queue pc-lines-n: progress

Updated 2026-12-21 20:16:21 PC time (20:16 UTC), runner pid 186604.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `fixscan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1079 battles/h, about 0 min left (ends ~19:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.8, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.77 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.95 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 866 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 853 h before this step started: check it is not stale

### scan

**138 of 144 battles** (96%), 0 failed. Running 29 min, 287 battles/h, about 1 min left (ends ~20:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 25.7 overall, first 100 25.9, last 100 25.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 44 | 0 | 69.12 | - | - | - | 19.0 |
| aa | 47 | 0 | 69.65 | +0.54 (2 robots) | ±0.16 | +0.29 .. +0.78 | 19.1 |
| ln | 47 | 0 | 78.43 | +9.03 (2 robots) | ±1.36 | +6.95 .. +11.11 | 38.7 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.54 pts over 2 robots; 1% band ±1.73 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 138 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 100 over 16 arms c aa` | halt | ok | 15.9 a battle over the last 16 (first 16: 26.6) |
| `skips 400 over 8 arms ln` | halt | ok | 38.5 a battle over the last 8 (first 8: 38.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:31:00 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:31:00 start prep
19:31:02 progress pushed to origin claude/pc-lines-n-progress (every 15 min)
19:33:43 prep exit=0 in 163 s
19:33:43 start livematch
19:33:43 watching livematch: 3 stop rule(s)
19:34:01 progress livematch: 4/248 (2%) battles, 794/h, ETA 18 min, 0 failed, skips 0.2/battle (last 100)
19:47:30 livematch exit=0 in 827 s
19:47:30 start scan
19:47:30 watching scan: 5 stop rule(s)
20:04:16 progress scan: 80/144 (56%) battles, 286/h, ETA 13 min, 0 failed, skips 25.3/battle (last 100), aa +1.65, ln +8.82
```
