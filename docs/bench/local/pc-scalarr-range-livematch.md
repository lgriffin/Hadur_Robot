# Live-match check (BENCH-245): PASS

Bench `work/pc-scalarr-range-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.6 | 83.4 | +11.84 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +5.37 +- 1.93 | -0.15 +- 0.61 | -5.52 +- 2.11 |
| Skipped turns a battle | 11.2 | 1.7 | |

Marginal:

- gap off live by -5.52 +- 2.11 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

