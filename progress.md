# Queue pc-team-cpu: progress

Updated 2026-12-10 00:15:38 PC time (00:15 UTC), runner pid 105184.

- `tcprep` done, exit 0 in 2 min
- `tcpc` done, exit 0 in 15 min
- `tcbb` done, exit 0 in 15 min
- `tclive` done, exit 0 in 15 min
- `tcclient` done, exit 0 in 15 min
- `tcogipc` done, exit 0 in 10 min
- `tcogilive` done, exit 0 in 10 min
- `tcread` done, exit 0 in 0 min
- `tcpr` done, exit 0 in 0 min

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

**132 of 132 battles** (100%), 0 failed. Running 10 min, 813 battles/h, about 0 min left (ends ~00:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.1 overall, first 100 1.1, last 100 1.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 132 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tcogilive

**132 of 132 battles** (100%), 0 failed. Running 10 min, 825 battles/h, about 0 min left (ends ~00:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 0.0 overall, first 100 0.1, last 100 0.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 132 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:41:21 watching tcclient: 2 stop rule(s)
23:56:08 tcclient exit=0 in 886 s
23:56:08 start tcogipc
23:56:08 watching tcogipc: 2 stop rule(s)
23:58:17 progress tcogipc: 1/132 (1%) battles, 28/h, ETA 4.7 h, 0 failed, skips 1.0/battle (last 100)
00:05:53 tcogipc exit=0 in 584 s
00:05:53 start tcogilive
00:05:53 watching tcogilive: 2 stop rule(s)
00:11:36 progress push failed (the run is unaffected; later failures not logged): git push: fatal: unable to access 'https://github.com/lgriffin/Hadur_Robot.git/': Could not resolve host: github.com
00:15:28 tcogilive exit=0 in 575 s
00:15:28 start tcread
00:15:30 tcread exit=0 in 1 s
00:15:30 start tcpr
00:15:38 tcpr exit=0 in 7 s
00:15:38 ALLDONE
```
