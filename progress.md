# Queue pc-team-formula: progress

Updated 2026-12-25 23:38:48 PC time (23:38 UTC), runner pid 201408.

- `tfprep` done, exit 0 in 2 min
- `tffm` done, exit 0 in 18 min
- `tfaa` done, exit 0 in 18 min
- `tfgate` done, exit 0 in 0 min
- `tfpr` done, exit 0 in 0 min

### tffm

**384 of 384 battles** (100%), 0 failed. Running 18 min, 1255 battles/h, about 0 min left (ends ~23:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.5 overall, first 100 2.1, last 100 1.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 384 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 1.3 a battle over the last 200 (first 200: 1.6) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tfaa

**384 of 384 battles** (100%), 0 failed. Running 18 min, 1287 battles/h, about 0 min left (ends ~23:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.4 overall, first 100 2.1, last 100 1.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 384 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 1.2 a battle over the last 200 (first 200: 1.6) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:00:00 progress pushed to origin claude/pc-team-formula-progress (every 15 min)
23:02:23 tfprep exit=0 in 146 s
23:02:23 start tffm
23:02:23 watching tffm: 3 stop rule(s)
23:02:57 progress tffm: 0/384 (0%) battles, 0 failed
23:20:44 tffm exit=0 in 1101 s
23:20:44 start tfaa
23:20:44 watching tfaa: 3 stop rule(s)
23:33:15 progress tfaa: 266/384 (69%) battles, 1276/h, ETA 6 min, 0 failed, skips 1.1/battle (last 100)
23:38:38 tfaa exit=0 in 1074 s
23:38:38 start tfgate
23:38:40 tfgate exit=0 in 1 s
23:38:40 start tfpr
23:38:48 tfpr exit=0 in 7 s
23:38:48 ALLDONE
```
