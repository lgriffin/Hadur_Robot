# Queue pc-locks58: progress

Updated 2026-12-09 00:39:31 PC time (00:39 UTC), runner pid 88680.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-pg` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 899 battles/h, about 0 min left (ends ~00:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.3 overall, first 100 5.0, last 100 5.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.59 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.53 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.49 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 559 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 546 h before this step started: check it is not stale

### lock

**223 of 1248 battles** (18%), 0 failed. Running 5 min, 2657 battles/h, about 23 min left (ends ~01:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 11.7, last 100 10.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 114 | 0 | 78.62 | - | - | - | 11.1 |
| aa | 109 | 0 | 79.18 | +0.01 (13 robots) | ±0.01 | -0.01 .. +0.02 | 11.2 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.55 pts over 13 robots; 1% band ±1.11 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 223 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.5 a battle over the last 24 (first 24: 13.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1025 battles unrun (about 23 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:24:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:24:24 start prep
00:24:26 progress pushed to origin claude/pc-locks58-progress (every 15 min)
00:26:12 prep exit=0 in 108 s
00:26:12 start livematch
00:26:12 watching livematch: 3 stop rule(s)
00:26:24 progress livematch: 0/124 (0%) battles, 0 failed
00:34:29 livematch exit=0 in 496 s
00:34:29 start lock
00:34:29 watching lock: 4 stop rule(s)
```
