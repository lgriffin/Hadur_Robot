# Queue pc-ramwide: progress

Updated 2026-12-15 12:01:17 PC time (12:01 UTC), runner pid 125500.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-rwd` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 953 battles/h, about 0 min left (ends ~11:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.2, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.83 | - | - | - | 13.0 |
| bb | 62 | 0 | 84.17 | +0.37 (31 robots) | ±0.09 | +0.23 .. +0.50 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 714 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 701 h before this step started: check it is not stale

### lock

**1153 of 1248 battles** (92%), 0 failed. Running 21 min, 3318 battles/h, about 2 min left (ends ~12:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 12.4, last 100 11.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 579 | 0 | 79.41 | - | - | - | 11.1 |
| aa | 574 | 0 | 79.79 | +0.00 (13 robots) | ±0.01 | -0.00 .. +0.01 | 11.1 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.38 pts over 13 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1153 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.7 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 95 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:30:56 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
11:30:56 start prep
11:30:58 progress pushed to origin claude/pc-ramwide-progress (every 15 min)
11:32:37 prep exit=0 in 101 s
11:32:37 start livematch
11:32:37 watching livematch: 3 stop rule(s)
11:32:56 progress livematch: 1/124 (1%) battles, 188/h, ETA 39 min, 0 failed, skips 17.0/battle (last 100)
11:40:26 livematch exit=0 in 468 s
11:40:26 start lock
11:40:26 watching lock: 4 stop rule(s)
```
