# Queue pc-new-form: progress

Updated 2026-12-28 21:48:20 PC time (21:48 UTC), runner pid 41840.

- `prep` done, exit 0 in 4 min
- `livematch` running
- `scan` pending
- `read` pending
- `scancs` pending
- `readcs` pending
- `scanx` pending
- `readx` pending
- `pr` pending

### livematch

**240 of 248 battles** (97%), 0 failed. Running 12 min, 1251 battles/h, about 0 min left (ends ~21:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.8, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 118 | 0 | 70.44 | - | - | - | 12.2 |
| bb | 122 | 0 | 83.95 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 240 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1036 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1023 h before this step started: check it is not stale

### Queue log (last lines)

```
21:33:13 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:33:13 start prep
21:33:16 progress pushed to origin claude/pc-new-form-progress (every 15 min)
21:36:49 prep exit=0 in 216 s
21:36:49 start livematch
21:36:49 watching livematch: 3 stop rule(s)
21:37:14 progress livematch: 7/248 (3%) battles, 1001/h, ETA 14 min, 0 failed, skips 2.7/battle (last 100), bb +0.22
```
