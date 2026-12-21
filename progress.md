# Queue pc-lines-n: progress

Updated 2026-12-21 19:46:07 PC time (19:46 UTC), runner pid 186604.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `fixscan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 12 min, 1184 battles/h, about 0 min left (ends ~19:46 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.8, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.82 | - | - | - | 11.5 |
| bb | 123 | 0 | 83.94 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 866 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 853 h before this step started: check it is not stale

### Queue log (last lines)

```
19:31:00 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:31:00 start prep
19:31:02 progress pushed to origin claude/pc-lines-n-progress (every 15 min)
19:33:43 prep exit=0 in 163 s
19:33:43 start livematch
19:33:43 watching livematch: 3 stop rule(s)
19:34:01 progress livematch: 4/248 (2%) battles, 794/h, ETA 18 min, 0 failed, skips 0.2/battle (last 100)
```
