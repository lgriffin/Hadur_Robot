# Queue pc-room: progress

Updated 2026-12-28 14:49:28 PC time (14:49 UTC), runner pid 52080.

- `prep` done, exit 0 in 11 min
- `livematch` running
- `s1geomancy` pending
- `s1oldmanxp` pending
- `s1festis` pending
- `s1cinnamon` pending
- `s1nan` pending
- `s1mirror` pending
- `s1mimic` pending
- `s1swim` pending
- `s1samekh` pending
- `s1wavesurferpg` pending
- `pickgeomancy` pending
- `pickoldmanxp` pending
- `pickfestis` pending
- `pickcinnamon` pending
- `picknan` pending
- `pickmirror` pending
- `pickmimic` pending
- `pickswim` pending
- `picksamekh` pending
- `pickwavesurferpg` pending
- `s2geomancy` pending
- `s2oldmanxp` pending
- `s2festis` pending
- `s2cinnamon` pending
- `s2nan` pending
- `s2mirror` pending
- `s2mimic` pending
- `s2swim` pending
- `s2samekh` pending
- `s2wavesurferpg` pending
- `read` pending
- `pr` pending

### livematch

**109 of 248 battles** (44%), 0 failed. Running 4 min, 1642 battles/h, about 5 min left (ends ~14:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.1, last 100 7.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 55 | 0 | 69.37 | - | - | - | 12.4 |
| bb | 54 | 0 | 83.02 | +0.36 (24 robots) | ±0.08 | +0.24 .. +0.48 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 109 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 139 battles unrun (about 5 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1029 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1016 h before this step started: check it is not stale

### Queue log (last lines)

```
14:34:21 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:34:21 start prep
14:34:24 progress pushed to origin claude/pc-room-progress (every 15 min)
14:45:29 prep exit=0 in 667 s
14:45:29 start livematch
14:45:29 watching livematch: 3 stop rule(s)
14:46:26 progress livematch: 27/248 (11%) battles, 1695/h, ETA 8 min, 0 failed, skips 8.5/battle (last 100), bb +0.23
```
