# Queue pc-mahrgf: progress

Updated 2026-12-15 13:17:36 PC time (13:17 UTC), runner pid 162068.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-gfm` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 864 battles/h, about 0 min left (ends ~12:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.4 overall, first 100 2.6, last 100 2.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.48 | - | - | - | 4.6 |
| bb | 62 | 0 | 84.14 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.46 | 0.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 715 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 702 h before this step started: check it is not stale

### lock

**856 of 1248 battles** (69%), 0 failed. Running 20 min, 2608 battles/h, about 9 min left (ends ~13:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 4.8, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 426 | 0 | 80.03 | - | - | - | 7.4 |
| aa | 430 | 0 | 80.22 | +0.00 (13 robots) | ±0.00 | -0.00 .. +0.01 | 7.3 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.19 pts over 13 robots; 1% band ±0.56 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 856 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 3.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 392 battles unrun (about 9 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:47:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:47:15 start prep
12:47:18 progress pushed to origin claude/pc-mahrgf-progress (every 15 min)
12:49:17 prep exit=0 in 121 s
12:49:17 start livematch
12:49:17 watching livematch: 3 stop rule(s)
12:50:18 progress livematch: 24/124 (19%) battles, 1430/h, ETA 4 min, 0 failed, skips 0.8/battle (last 100), bb +0.41
12:57:54 livematch exit=0 in 516 s
12:57:54 start lock
12:57:54 watching lock: 4 stop rule(s)
```
