# Queue pc-locks67: progress

Updated 2026-12-11 04:44:20 PC time (04:44 UTC), runner pid 146792.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-cx` pending
- `lock-cp` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 877 battles/h, about 0 min left (ends ~04:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.9, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.48 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.40 | +0.35 (31 robots) | ±0.08 | +0.24 .. +0.47 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 611 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 598 h before this step started: check it is not stale

### lock

**161 of 1344 battles** (12%), 0 failed. Running 4 min, 2354 battles/h, about 30 min left (ends ~05:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 100 14.9, last 100 13.3; engine disables 5.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 80 | 0 | 78.20 | - | - | - | 14.7 |
| aa | 81 | 0 | 78.05 | -0.00 (14 robots) | ±0.02 | -0.03 .. +0.02 | 13.2 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c -0.15 pts over 14 robots; 1% band ±1.30 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 161 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.0 a battle over the last 24 (first 24: 19.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1183 battles unrun (about 30 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
04:29:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
04:29:11 start prep
04:29:14 progress pushed to origin claude/pc-locks67-progress (every 15 min)
04:31:44 prep exit=0 in 153 s
04:31:44 start livematch
04:31:44 watching livematch: 3 stop rule(s)
04:32:12 progress livematch: 5/124 (4%) battles, 641/h, ETA 11 min, 0 failed, skips 5.0/battle (last 100)
04:40:13 livematch exit=0 in 508 s
04:40:13 start lock
04:40:13 watching lock: 4 stop rule(s)
```
