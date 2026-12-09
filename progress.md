# Queue pc-team-cpu: progress

Updated 2026-12-09 23:56:16 PC time (23:56 UTC), runner pid 105184.

- `tcprep` done, exit 0 in 2 min
- `tcpc` done, exit 0 in 15 min
- `tcbb` done, exit 0 in 15 min
- `tclive` done, exit 0 in 15 min
- `tcclient` done, exit 0 in 15 min
- `tcogipc` running
- `tcogilive` pending
- `tcread` pending
- `tcpr` pending

### tcpc

**144 of 144 battles** (100%), 0 failed. Running 15 min, 587 battles/h, about 0 min left (ends ~23:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 100 20.3, last 100 14.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 144 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tcbb

**144 of 144 battles** (100%), 0 failed. Running 15 min, 594 battles/h, about 0 min left (ends ~23:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 100 20.5, last 100 14.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 144 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tclive

**144 of 144 battles** (100%), 0 failed. Running 15 min, 581 battles/h, about 0 min left (ends ~23:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.5 overall, first 100 2.0, last 100 1.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 144 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tcclient

**144 of 144 battles** (100%), 0 failed. Running 15 min, 585 battles/h, about 0 min left (ends ~23:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.6 overall, first 100 3.3, last 100 1.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 144 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tcogipc

**0 of 132 battles** (0%), 0 failed. Running 0 min. Last battle 0 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 0 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 132 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:57:12 watching tcpc: 2 stop rule(s)
22:57:43 progress tcpc: 0/144 (0%) battles, 0 failed
23:11:56 tcpc exit=0 in 883 s
23:11:56 start tcbb
23:11:56 watching tcbb: 2 stop rule(s)
23:26:29 tcbb exit=0 in 873 s
23:26:29 start tclive
23:26:29 watching tclive: 2 stop rule(s)
23:28:00 progress tclive: 0/144 (0%) battles, 0 failed
23:41:21 tclive exit=0 in 892 s
23:41:21 start tcclient
23:41:21 watching tcclient: 2 stop rule(s)
23:56:08 tcclient exit=0 in 886 s
23:56:08 start tcogipc
23:56:08 watching tcogipc: 2 stop rule(s)
```
