# Queue pc-lines-h: progress

Updated 2026-12-21 08:58:06 PC time (08:58 UTC), runner pid 196628.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1121 battles/h, about 0 min left (ends ~08:58 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.1, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.14 | - | - | - | 12.1 |
| bb | 123 | 0 | 84.09 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.45 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 855 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 842 h before this step started: check it is not stale

### Queue log (last lines)

```
08:42:58 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:42:58 start prep
08:43:01 progress pushed to origin claude/pc-lines-h-progress (every 15 min)
08:44:59 prep exit=0 in 120 s
08:44:59 start livematch
08:44:59 watching livematch: 3 stop rule(s)
08:45:59 progress livematch: 37/248 (15%) battles, 2205/h, ETA 6 min, 0 failed, skips 7.4/battle (last 100), bb +0.34
```
