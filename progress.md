# Queue pc-hadak: progress

Updated 2027-01-01 19:38:22 PC time (19:38 UTC), runner pid 50684.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**243 of 248 battles** (98%), 0 failed. Running 12 min, 1224 battles/h, about 0 min left (ends ~19:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.2 overall, first 100 7.3, last 100 10.2; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 120 | 0 | 69.98 | - | - | - | 15.7 |
| bb | 123 | 0 | 84.07 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 243 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1130 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1117 h before this step started: check it is not stale

### Queue log (last lines)

```
19:23:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:23:15 start prep
19:23:17 progress pushed to origin claude/pc-hadak-progress (every 15 min)
19:26:27 prep exit=0 in 192 s
19:26:27 start livematch
19:26:27 watching livematch: 3 stop rule(s)
19:27:16 progress livematch: 26/248 (10%) battles, 1898/h, ETA 7 min, 0 failed, skips 8.1/battle (last 100), bb +0.21
```
