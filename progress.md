# Queue pc-locks48: progress

Updated 2026-12-03 09:09:03 PC time (09:09 UTC), runner pid 88588.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-gl` pending
- `lock-zl` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 923 battles/h, about 0 min left (ends ~09:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.2 overall, first 100 4.6, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.80 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.42 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.47 | 0.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 423 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 410 h before this step started: check it is not stale

### lock

**195 of 1344 battles** (15%), 0 failed. Running 4 min, 2639 battles/h, about 26 min left (ends ~09:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.2 overall, first 100 11.8, last 100 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 100 | 0 | 80.36 | - | - | - | 11.4 |
| aa | 95 | 0 | 80.23 | -0.00 (14 robots) | ±0.01 | -0.02 .. +0.01 | 11.1 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c -0.14 pts over 14 robots; 1% band ±1.18 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 195 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.9 a battle over the last 24 (first 24: 14.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1149 battles unrun (about 26 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:53:54 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:53:54 start prep
08:53:57 progress pushed to origin claude/pc-locks48-progress (every 15 min)
08:56:33 prep exit=0 in 158 s
08:56:33 start livematch
08:56:33 watching livematch: 3 stop rule(s)
08:56:55 progress livematch: 6/124 (5%) battles, 976/h, ETA 7 min, 0 failed, skips 6.3/battle (last 100), bb +0.05
09:04:36 livematch exit=0 in 483 s
09:04:36 start lock
09:04:37 watching lock: 4 stop rule(s)
```
