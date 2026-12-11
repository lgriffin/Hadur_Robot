# Queue pc-locks70: progress

Updated 2026-12-11 07:16:32 PC time (07:16 UTC), runner pid 146460.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-cx` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 872 battles/h, about 0 min left (ends ~07:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.5, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.01 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.11 | +0.36 (31 robots) | ±0.08 | +0.24 .. +0.48 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 613 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 600 h before this step started: check it is not stale

### lock

**241 of 1344 battles** (18%), 0 failed. Running 5 min, 2905 battles/h, about 23 min left (ends ~07:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.2 overall, first 100 11.5, last 100 10.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 81.73 | - | - | - | 11.3 |
| aa | 118 | 0 | 81.99 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 11.2 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.26 pts over 14 robots; 1% band ±1.06 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 241 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.0 a battle over the last 24 (first 24: 12.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1103 battles unrun (about 23 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:01:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:01:22 start prep
07:01:24 progress pushed to origin claude/pc-locks70-progress (every 15 min)
07:03:01 prep exit=0 in 98 s
07:03:01 start livematch
07:03:01 watching livematch: 3 stop rule(s)
07:03:23 progress livematch: 4/124 (3%) battles, 650/h, ETA 11 min, 0 failed, skips 7.5/battle (last 100)
07:11:33 livematch exit=0 in 511 s
07:11:33 start lock
07:11:33 watching lock: 4 stop rule(s)
```
