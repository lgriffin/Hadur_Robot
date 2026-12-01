# Queue pc-team-moves: progress

Updated 2026-12-01 12:04:32 PC time (12:04 UTC), runner pid 102592.

- `tvprep` done, exit 0 in 3 min
- `tvpmv` done, exit 0 in 16 min
- `tvpmr` done, exit 0 in 17 min
- `tvpilot` done, exit 0 in 0 min
- `tvbb` running
- `tvmv` pending
- `tvmr` pending
- `tvgate` pending
- `tvpr` pending

### tvpmv

**128 of 128 battles** (100%), 0 failed. Running 16 min, 481 battles/h, about 0 min left (ends ~11:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 100 19.3, last 100 15.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tvpmr

**128 of 128 battles** (100%), 0 failed. Running 17 min, 451 battles/h, about 0 min left (ends ~11:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.1 overall, first 100 23.9, last 100 20.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tvbb

**36 of 1080 battles** (3%), 0 failed. Running 9 min, 232 battles/h, about 4.5 h left (ends ~16:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 28.3 overall, first 36 28.3, last 36 28.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 36 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 36 of 200 battles to read |

Stopping now would leave 1044 battles unrun (about 4.5 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:19:11 start tvprep
11:19:14 progress pushed to origin claude/pc-team-moves-progress (every 15 min)
11:22:13 tvprep exit=0 in 181 s
11:22:13 start tvpmv
11:22:13 watching tvpmv: 3 stop rule(s)
11:23:13 progress tvpmv: 0/128 (0%) battles, 0 failed
11:38:11 tvpmv exit=0 in 957 s
11:38:11 start tvpmr
11:38:11 watching tvpmr: 3 stop rule(s)
11:53:28 progress tvpmr: 116/128 (91%) battles, 455/h, ETA 2 min, 0 failed, skips 22.0/battle (last 100)
11:55:11 tvpmr exit=0 in 1020 s
11:55:11 start tvpilot
11:55:12 tvpilot exit=0 in 0 s
11:55:12 start tvbb
11:55:12 watching tvbb: 3 stop rule(s)
```
