# Queue pc-melee-silence: progress

Updated 2026-12-10 08:00:03 PC time (08:00 UTC), runner pid 27052.

- `slprep` done, exit 0 in 3 min
- `slaa` done, exit 0 in 12 min
- `slbb` done, exit 0 in 11 min
- `slqh` done, exit 0 in 10 min
- `slqr` running
- `slread` pending
- `slpr` pending

### slaa

**96 of 96 battles** (100%), 0 failed. Running 12 min, 500 battles/h, about 0 min left (ends ~07:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.4 overall, first 96 32.4, last 96 32.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 96 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### slbb

**96 of 96 battles** (100%), 0 failed. Running 11 min, 501 battles/h, about 0 min left (ends ~07:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 31.7 overall, first 96 31.7, last 96 31.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 96 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### slqh

**96 of 96 battles** (100%), 0 failed. Running 10 min, 551 battles/h, about 0 min left (ends ~07:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.6 overall, first 96 32.6, last 96 32.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 96 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### slqr

**78 of 96 battles** (81%), 0 failed. Running 9 min, 519 battles/h, about 2 min left (ends ~08:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.1 overall, first 78 33.1, last 78 33.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 78 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 18 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:14:40 progress pushed to origin claude/pc-melee-silence-progress (every 15 min)
07:17:34 slprep exit=0 in 176 s
07:17:34 start slaa
07:17:34 watching slaa: 2 stop rule(s)
07:17:39 progress slaa: 0/96 (0%) battles, 0 failed
07:29:05 slaa exit=0 in 690 s
07:29:05 start slbb
07:29:05 watching slbb: 2 stop rule(s)
07:40:35 slbb exit=0 in 689 s
07:40:35 start slqh
07:40:35 watching slqh: 2 stop rule(s)
07:47:56 progress slqh: 60/96 (62%) battles, 490/h, ETA 4 min, 0 failed, skips 32.9/battle (last 100)
07:51:01 slqh exit=0 in 626 s
07:51:01 start slqr
07:51:01 watching slqr: 2 stop rule(s)
```
