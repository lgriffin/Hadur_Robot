# Queue pc-ref1: progress

Updated 2026-12-17 23:14:08 PC time (23:14 UTC), runner pid 166056.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 887 battles/h, about 0 min left (ends ~23:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.3 overall, first 100 12.7, last 100 12.3; engine disables 13.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.89 | - | - | - | 24.0 |
| bb | 62 | 0 | 84.27 | +0.37 (31 robots) | ±0.08 | +0.25 .. +0.48 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 773 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 760 h before this step started: check it is not stale

### lock

**299 of 1584 battles** (19%), 0 failed. Running 5 min, 3544 battles/h, about 22 min left (ends ~23:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.4 overall, first 100 37.3, last 100 16.7; engine disables 29.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 100 | 0 | 80.31 | - | - | - | 19.2 |
| aa | 100 | 0 | 80.43 | +0.00 (22 robots) | ±0.02 | -0.03 .. +0.03 | 22.5 |
| rf | 99 | 0 | 82.42 | +0.04 (22 robots) | ±0.02 | -0.00 .. +0.07 | 31.5 |

APS = mean difference over the robots read x 22 panel robots / 1217 pairings.
A/A: aa - c +0.12 pts over 22 robots; 1% band ±1.17 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 299 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.9 a battle over the last 24 (first 24: 45.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1285 battles unrun (about 22 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:58:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:58:57 start prep
22:59:00 progress pushed to origin claude/pc-ref1-progress (every 15 min)
23:00:40 prep exit=0 in 102 s
23:00:40 start livematch
23:00:40 watching livematch: 3 stop rule(s)
23:00:58 progress livematch: 1/124 (1%) battles, 198/h, ETA 37 min, 0 failed, skips 0.0/battle (last 100)
23:09:04 livematch exit=0 in 503 s
23:09:04 start lock
23:09:04 watching lock: 4 stop rule(s)
```
