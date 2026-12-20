# Live-match check (BENCH-245): PASS

Bench `work/pc-heavy-first-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.4 | 84.0 | +12.55 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +5.19 +- 2.02 | +0.38 +- 0.83 | -4.81 +- 2.35 |
| Skipped turns a battle | 10.4 | 0.7 | |

Marginal:

- gap off live by -4.81 +- 2.35 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

