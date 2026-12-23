# Queue dry-dd16: progress

Updated 2026-12-23 00:19:21 PC time (00:19 UTC), runner pid 384.

- `prep` done, exit 0 in 2 min
- `livematch` failed, exit 3 in 6 min
- `lock` skipped
- `gate` skipped
- `pr` skipped

### Queue log (last lines)

```
00:17:52   livematch: | Bench | 60.8 | 81.0 | +20.14 |
00:17:52   livematch: | Live | 56.1 | 78.5 | +22.35 |
00:17:52   livematch: | Bench minus live, paired | +4.69 +- 13.27 | +2.48 +- 7.36 | -2.21 +- 5.91 |
00:17:52   livematch: | Skipped turns a battle | 8.0 | 267.5 | |
00:17:52   livematch: 
00:17:52   livematch: Why it fails:
00:17:52   livematch: 
00:17:52   livematch: - 29 panel robots have no seed both arms finished, or no live score: abc.Shadow, aw.Gilgalad, cb.fire.Firestarter, sheldor.mini.Foilist, mue.Ascendant, axeBots.Musashi, nat.Samekh, kc.serpent.WaveSerpent ...
00:17:52   livematch: - BeepBoop skips 268 turns a battle (at most 100.0)
00:17:52   livematch: 
00:17:52 skip lock (after livematch, which has not finished exit=0)
00:17:52 skip gate (after lock, which has not finished exit=0)
00:17:52 skip pr (after gate, which has not finished exit=0)
00:17:52 ALLDONE
00:19:21 host vm: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 cores / 4 threads, 15.7 GB RAM; workers duel 1 team 1 melee 1 (auto); cpu constant calibrated; work /home/user/Hadur_Robot/hadur-bench/work
```
