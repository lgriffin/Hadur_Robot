# Queue pc-aps-recheck: progress

Updated 2026-12-15 09:52:07 PC time (09:52 UTC), runner pid 159752.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1106 battles/h, about 0 min left (ends ~09:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.2, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.65 | - | - | - | 11.3 |
| bb | 124 | 0 | 83.60 | +0.33 (31 robots) | ±0.06 | +0.25 .. +0.41 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 712 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 699 h before this step started: check it is not stale

### scan

**97 of 216 battles** (45%), 0 failed. Running 15 min, 387 battles/h, about 18 min left (ends ~10:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.0 overall, first 97 9.0, last 97 9.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 30 | 0 | 42.03 | - | - | - | 8.3 |
| aa | 33 | 0 | 42.28 | +0.25 (3 robots) | ±5.25 | -7.79 .. +8.30 | 8.5 |
| m | 34 | 0 | 60.89 | +18.60 (3 robots) | ±11.06 | +1.67 .. +35.53 | 10.1 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c +0.25 pts over 3 robots; 1% band ±2.08 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 97 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 119 battles unrun (about 18 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:21:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
09:21:52 start prep
09:21:55 progress pushed to origin claude/pc-aps-recheck-progress (every 15 min)
09:23:38 prep exit=0 in 106 s
09:23:38 start livematch
09:23:38 watching livematch: 3 stop rule(s)
09:23:53 progress livematch: 2/248 (1%) battles, 478/h, ETA 31 min, 0 failed, skips 7.5/battle (last 100)
09:37:06 livematch exit=0 in 807 s
09:37:06 start scan
09:37:06 watching scan: 3 stop rule(s)
```
