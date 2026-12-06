# Queue pc-locks53: progress

Updated 2026-12-06 17:26:06 PC time (17:26 UTC), runner pid 19952.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-ta` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 955 battles/h, about 0 min left (ends ~17:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 100 4.8, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.95 | - | - | - | 9.5 |
| bb | 62 | 0 | 83.84 | +0.33 (31 robots) | ±0.07 | +0.23 .. +0.43 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 504 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 491 h before this step started: check it is not stale

### lock

**453 of 912 battles** (50%), 0 failed. Running 6 min, 4857 battles/h, about 6 min left (ends ~17:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.2 overall, first 100 14.0, last 100 13.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 229 | 0 | 97.34 | - | - | - | 13.3 |
| aa | 224 | 0 | 97.67 | +0.01 (19 robots) | ±0.01 | -0.01 .. +0.02 | 13.1 |

APS = mean difference over the robots read x 19 panel robots / 1217 pairings.
A/A: aa - c +0.32 pts over 19 robots; 1% band ±0.78 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 453 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.0 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 459 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:10:56 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
17:10:56 start prep
17:10:59 progress pushed to origin claude/pc-locks53-progress (every 15 min)
17:12:42 prep exit=0 in 106 s
17:12:42 start livematch
17:12:43 watching livematch: 3 stop rule(s)
17:12:58 progress livematch: 2/124 (2%) battles, 477/h, ETA 15 min, 0 failed, skips 1.0/battle (last 100)
17:20:30 livematch exit=0 in 467 s
17:20:30 start lock
17:20:30 watching lock: 4 stop rule(s)
```
