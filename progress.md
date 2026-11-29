# Queue pc-locks41: progress

Updated 2026-11-29 03:05:43 PC time (03:05 UTC), runner pid 15140.

- `prep` done, exit 0 in 7 min
- `livematch` running
- `lock` pending
- `stage` pending
- `lock-fgp` pending
- `lock-rbx4` pending
- `lock-dn` pending
- `lock-pm` pending
- `lock-pmx` pending
- `lock-x0` pending
- `lock-cpl` pending
- `lock-pb` pending
- `lock-mt` pending
- `gate` pending
- `pr` pending

### livematch

**123 of 124 battles** (99%), 0 failed. Running 8 min, 951 battles/h, about 0 min left (ends ~03:05 PC time). Last battle 1 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.2, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 61 | 0 | 69.84 | - | - | - | 10.3 |
| bb | 62 | 0 | 84.22 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.45 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 123 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 321 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 308 h before this step started: check it is not stale

### Queue log (last lines)

```
02:50:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
02:50:36 start prep
02:50:39 progress pushed to origin claude/pc-locks41-progress (every 15 min)
02:57:57 prep exit=0 in 440 s
02:57:57 start livematch
02:57:57 watching livematch: 3 stop rule(s)
02:58:39 progress livematch: 19/124 (15%) battles, 1618/h, ETA 4 min, 0 failed, skips 4.9/battle (last 100), bb +0.25
```
