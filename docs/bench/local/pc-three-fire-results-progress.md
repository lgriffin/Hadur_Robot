# Queue pc-three-fire: progress

Updated 2026-12-28 22:58:24 PC time (22:58 UTC), runner pid 42060.

- `prep` done, exit 0 in 2 min
- `live` done, exit 0 in 7 min
- `half` running
- `read` pending
- `pr` pending

### live

**144 of 144 battles** (100%), 0 failed. Running 7 min, 1218 battles/h, about 0 min left (ends ~22:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.6 overall, first 100 13.0, last 100 12.3; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.73 | - | - | - | 12.5 |
| aa | 48 | 0 | 93.79 | +0.05 (2 robots) | ±0.19 | -0.23 .. +0.34 | 12.9 |
| cr | 48 | 0 | 95.12 | +1.36 (2 robots) | ±1.57 | -1.04 .. +3.75 | 12.5 |
A/A: aa - c +0.05 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### half

**135 of 144 battles** (94%), 0 failed. Running 4 min, 1927 battles/h, about 0 min left (ends ~22:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 37.1 overall, first 100 37.9, last 100 36.2; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 47 | 0 | 78.04 | - | - | - | 37.4 |
| aa | 42 | 0 | 76.40 | -1.64 (2 robots) | ±2.57 | -5.57 .. +2.30 | 38.1 |
| cr | 46 | 0 | 82.10 | +4.84 (2 robots) | ±3.45 | -0.44 .. +10.12 | 35.8 |
A/A: aa - c -1.64 pts over 2 robots; 1% band ±1.75 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 135 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 9 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:45:17 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:45:17 start prep
22:45:20 progress pushed to origin claude/pc-three-fire-progress (every 15 min)
22:47:06 prep exit=0 in 108 s
22:47:06 start live
22:47:06 watching live: 3 stop rule(s)
22:47:19 progress live: 0/144 (0%) battles, 0 failed
22:54:11 live exit=0 in 425 s
22:54:11 start half
22:54:11 watching half: 3 stop rule(s)
```
