# Queue pc-locks51: progress

Updated 2026-12-06 09:33:58 PC time (09:33 UTC), runner pid 127980.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-ty` pending
- `lock-kb` pending
- `lock-ky` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 944 battles/h, about 0 min left (ends ~08:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.1, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.72 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.32 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.47 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 495 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 482 h before this step started: check it is not stale

### lock

**1839 of 1920 battles** (96%), 0 failed. Running 35 min, 3190 battles/h, about 2 min left (ends ~09:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.4 overall, first 100 12.3, last 100 11.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 919 | 0 | 85.73 | - | - | - | 11.3 |
| aa | 920 | 0 | 85.51 | -0.00 (20 robots) | ±0.00 | -0.01 .. +0.00 | 11.5 |

APS = mean difference over the robots read x 20 panel robots / 1217 pairings.
A/A: aa - c -0.21 pts over 20 robots; 1% band ±0.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1839 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.8 a battle over the last 24 (first 24: 15.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 81 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:08:08 skip lock-ty (after stage, which has not finished exit=0)
08:08:08 skip gate (after lock-ty, which has not finished exit=0)
08:08:08 skip pr (after gate, which has not finished exit=0)
08:08:08 ALLDONE
08:48:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:48:24 start prep
08:48:26 progress pushed to origin claude/pc-locks51-progress (every 15 min)
08:51:28 prep exit=0 in 184 s
08:51:28 start livematch
08:51:28 watching livematch: 3 stop rule(s)
08:52:26 progress livematch: 28/124 (23%) battles, 1754/h, ETA 3 min, 0 failed, skips 5.6/battle (last 100), bb +0.26
08:59:21 livematch exit=0 in 472 s
08:59:21 start lock
08:59:21 watching lock: 4 stop rule(s)
09:22:48 progress lock: 1240/1920 (65%) battles, 3174/h, ETA 13 min, 0 failed, skips 11.4/battle (last 100), aa -0.00
```
