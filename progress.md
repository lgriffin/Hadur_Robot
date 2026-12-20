# Queue pc-locks91: progress

Updated 2026-12-20 08:17:24 PC time (08:17 UTC), runner pid 174180.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-pw` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 881 battles/h, about 0 min left (ends ~07:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.7, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.47 | - | - | - | 10.7 |
| bb | 62 | 0 | 83.72 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 830 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 817 h before this step started: check it is not stale

### lock

**965 of 1248 battles** (77%), 0 failed. Running 35 min, 1654 battles/h, about 10 min left (ends ~08:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.5 overall, first 100 22.2, last 100 21.4; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 481 | 0 | 82.90 | - | - | - | 21.5 |
| aa | 484 | 0 | 83.09 | +0.00 (13 robots) | ±0.00 | -0.00 .. +0.01 | 21.5 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.20 pts over 13 robots; 1% band ±0.53 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 965 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 21.4 a battle over the last 24 (first 24: 22.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 283 battles unrun (about 10 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:31:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:31:57 start prep
07:32:00 progress pushed to origin claude/pc-locks91-progress (every 15 min)
07:33:45 prep exit=0 in 107 s
07:33:45 start livematch
07:33:45 watching livematch: 3 stop rule(s)
07:33:58 progress livematch: 1/124 (1%) battles, 275/h, ETA 27 min, 0 failed, skips 0.0/battle (last 100)
07:42:12 livematch exit=0 in 506 s
07:42:12 start lock
07:42:12 watching lock: 4 stop rule(s)
08:04:16 progress lock: 612/1248 (49%) battles, 1664/h, ETA 23 min, 0 failed, skips 20.8/battle (last 100), aa +0.00
```
