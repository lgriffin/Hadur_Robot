# Queue pc-team-family: progress

Updated 2026-11-29 07:11:22 PC time (07:11 UTC), runner pid 84900.

- `tfprep` done, exit 0 in 3 min
- `tfpfn` done, exit 0 in 16 min
- `tfpfd` done, exit 0 in 16 min
- `tfpilot` done, exit 0 in 0 min
- `tfbb` running
- `tffn` pending
- `tffd` pending
- `tfgate` pending
- `tfpr` pending

### tfpfn

**128 of 128 battles** (100%), 0 failed. Running 16 min, 477 battles/h, about 0 min left (ends ~06:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 28.0 overall, first 100 31.2, last 100 25.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tfpfd

**128 of 128 battles** (100%), 0 failed. Running 16 min, 479 battles/h, about 0 min left (ends ~06:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.7 overall, first 100 24.8, last 100 20.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tfbb

**145 of 1080 battles** (13%), 0 failed. Running 25 min, 342 battles/h, about 2.7 h left (ends ~09:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.2 overall, first 100 36.2, last 100 29.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 145 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 145 of 200 battles to read |

Stopping now would leave 935 battles unrun (about 2.7 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:10:57 start tfprep
06:11:00 progress pushed to origin claude/pc-team-family-progress (every 15 min)
06:13:48 tfprep exit=0 in 170 s
06:13:48 start tfpfn
06:13:48 watching tfpfn: 3 stop rule(s)
06:13:59 progress tfpfn: 0/128 (0%) battles, 0 failed
06:29:53 tfpfn exit=0 in 965 s
06:29:53 start tfpfd
06:29:53 watching tfpfd: 3 stop rule(s)
06:44:11 progress tfpfd: 116/128 (91%) battles, 487/h, ETA 1 min, 0 failed, skips 21.9/battle (last 100)
06:45:56 tfpfd exit=0 in 962 s
06:45:56 start tfpilot
06:45:57 tfpilot exit=0 in 0 s
06:45:57 start tfbb
06:45:57 watching tfbb: 3 stop rule(s)
```
