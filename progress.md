# Queue pc-locks44: progress

Updated 2026-11-30 22:37:24 PC time (22:37 UTC), runner pid 107840.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-vj` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 918 battles/h, about 0 min left (ends ~22:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.4, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.09 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.71 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 364 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 351 h before this step started: check it is not stale

### lock

**894 of 1248 battles** (72%), 0 failed. Running 21 min, 2613 battles/h, about 8 min left (ends ~22:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 11.6, last 100 11.2; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 448 | 0 | 80.26 | - | - | - | 11.3 |
| aa | 446 | 0 | 79.87 | -0.00 (13 robots) | ±0.01 | -0.01 .. +0.00 | 11.0 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.39 pts over 13 robots; 1% band ±0.55 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 894 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.2 a battle over the last 24 (first 24: 13.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 354 battles unrun (about 8 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:07:07 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:07:07 start prep
22:07:09 progress pushed to origin claude/pc-locks44-progress (every 15 min)
22:08:46 prep exit=0 in 99 s
22:08:46 start livematch
22:08:46 watching livematch: 3 stop rule(s)
22:09:07 progress livematch: 6/124 (5%) battles, 1020/h, ETA 7 min, 0 failed, skips 6.2/battle (last 100), bb +0.01
22:16:52 livematch exit=0 in 486 s
22:16:52 start lock
22:16:52 watching lock: 4 stop rule(s)
```
