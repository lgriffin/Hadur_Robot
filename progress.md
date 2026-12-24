# Queue pc-team-slowclock: progress

Updated 2026-12-24 20:22:50 PC time (20:22 UTC), runner pid 181944.

- `tsprep` done, exit 0 in 2 min
- `tslive` done, exit 0 in 16 min
- `tsslow` done, exit 0 in 13 min
- `tsbb` done, exit 0 in 16 min
- `tsread` done, exit 0 in 0 min
- `tspr` done, exit 0 in 0 min

### tslive

**144 of 144 battles** (100%), 0 failed. Running 16 min, 554 battles/h, about 0 min left (ends ~19:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.7 overall, first 100 2.0, last 100 1.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 144 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tsslow

**144 of 144 battles** (100%), 0 failed. Running 13 min, 653 battles/h, about 0 min left (ends ~20:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 3593.9 overall, first 100 3634.0, last 100 3564.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 144 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tsbb

**144 of 144 battles** (100%), 0 failed. Running 16 min, 543 battles/h, about 0 min left (ends ~20:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.7 overall, first 100 2.1, last 100 1.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 144 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:37:57 watching tslive: 2 stop rule(s)
19:38:17 progress tslive: 0/144 (0%) battles, 0 failed
19:53:32 tslive exit=0 in 935 s
19:53:32 start tsslow
19:53:32 watching tsslow: 2 stop rule(s)
20:06:46 tsslow exit=0 in 794 s
20:06:46 start tsbb
20:06:46 watching tsbb: 2 stop rule(s)
20:08:36 progress tsbb: 5/144 (3%) battles, 163/h, ETA 51 min, 0 failed, skips 3.2/battle (last 100)
20:22:40 tsbb exit=0 in 953 s
20:22:40 start tsread
20:22:42 tsread exit=0 in 1 s
20:22:42 start tspr
20:22:50 tspr exit=0 in 8 s
20:22:50 ALLDONE
```
