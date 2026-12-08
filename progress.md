# Queue pc-locks56: progress

Updated 2026-12-08 15:31:01 PC time (15:31 UTC), runner pid 127120.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-cx` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 868 battles/h, about 0 min left (ends ~15:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.5 overall, first 100 1.5, last 100 1.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.60 | - | - | - | 3.0 |
| bb | 62 | 0 | 84.73 | +0.39 (31 robots) | ±0.07 | +0.27 .. +0.50 | 0.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 550 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 537 h before this step started: check it is not stale

### lock

**169 of 1536 battles** (11%), 0 failed. Running 5 min, 2104 battles/h, about 39 min left (ends ~16:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 7.7, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 84 | 0 | 77.09 | - | - | - | 7.2 |
| aa | 85 | 0 | 77.48 | +0.01 (16 robots) | ±0.01 | -0.02 .. +0.03 | 6.3 |

APS = mean difference over the robots read x 16 panel robots / 1217 pairings.
A/A: aa - c +0.39 pts over 16 robots; 1% band ±1.27 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 169 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 5.4 a battle over the last 24 (first 24: 13.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1367 battles unrun (about 39 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:15:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:15:52 start prep
15:15:55 progress pushed to origin claude/pc-locks56-progress (every 15 min)
15:17:37 prep exit=0 in 104 s
15:17:37 start livematch
15:17:37 watching livematch: 3 stop rule(s)
15:17:53 progress livematch: 2/124 (2%) battles, 447/h, ETA 16 min, 0 failed, skips 0.0/battle (last 100)
15:26:11 livematch exit=0 in 514 s
15:26:11 start lock
15:26:11 watching lock: 4 stop rule(s)
```
