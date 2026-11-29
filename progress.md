# Queue pc-team-family: progress

Updated 2026-11-29 08:57:05 PC time (08:57 UTC), runner pid 84900.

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

**968 of 1080 battles** (90%), 0 failed. Running 2.2 h, 443 battles/h, about 15 min left (ends ~09:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.3 overall, first 100 36.2, last 100 18.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 968 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 14.7 a battle over the last 200 (first 200: 29.7) |

Stopping now would leave 112 battles unrun (about 15 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
07:14:23 progress tfbb: 158/1080 (15%) battles, 333/h, ETA 2.8 h, 0 failed, skips 29.4/battle (last 100)
07:44:35 progress tfbb: 407/1080 (38%) battles, 416/h, ETA 1.6 h, 0 failed, skips 15.7/battle (last 100)
08:14:48 progress tfbb: 669/1080 (62%) battles, 452/h, ETA 55 min, 0 failed, skips 9.6/battle (last 100)
08:45:00 progress tfbb: 853/1080 (79%) battles, 430/h, ETA 32 min, 0 failed, skips 12.0/battle (last 100)
```
