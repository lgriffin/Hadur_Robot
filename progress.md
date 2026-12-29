# Queue pc-melee-sweep2: progress

Updated 2026-12-29 18:44:06 PC time (18:44 UTC), runner pid 24360.

- `sxprep` done, exit 0 in 3 min
- `sxaa` done, exit 0 in 46 min
- `sxbb` done, exit 0 in 45 min
- `sxrsw` running
- `sxread` pending
- `sxpr` pending

### sxaa

**368 of 368 battles** (100%), 0 failed. Running 46 min, 483 battles/h, about 0 min left (ends ~17:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.8 overall, first 100 35.1, last 100 33.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 368 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### sxbb

**368 of 368 battles** (100%), 0 failed. Running 45 min, 486 battles/h, about 0 min left (ends ~18:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.5 overall, first 100 33.7, last 100 32.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 368 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### sxrsw

**328 of 368 battles** (89%), 0 failed. Running 41 min, 475 battles/h, about 5 min left (ends ~18:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.9 overall, first 100 35.2, last 100 33.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 328 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 40 battles unrun (about 5 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:28:14 progress pushed to origin claude/pc-melee-sweep2-progress (every 15 min)
16:31:28 sxprep exit=0 in 196 s
16:31:28 start sxaa
16:31:28 watching sxaa: 2 stop rule(s)
16:32:13 progress sxaa: 0/368 (0%) battles, 0 failed
17:02:25 progress sxaa: 216/368 (59%) battles, 419/h, ETA 22 min, 0 failed, skips 34.0/battle (last 100)
17:17:11 sxaa exit=0 in 2743 s
17:17:11 start sxbb
17:17:11 watching sxbb: 2 stop rule(s)
17:32:37 progress sxbb: 128/368 (35%) battles, 498/h, ETA 29 min, 0 failed, skips 34.1/battle (last 100)
18:02:38 sxbb exit=0 in 2727 s
18:02:38 start sxrsw
18:02:38 watching sxrsw: 2 stop rule(s)
18:02:49 progress sxrsw: 0/368 (0%) battles, 0 failed
18:33:01 progress sxrsw: 208/368 (57%) battles, 411/h, ETA 23 min, 0 failed, skips 33.1/battle (last 100)
```
