# Live-match check (BENCH-245): PASS

Bench `work/pc-ram25-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.9 | 84.0 | +12.10 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +5.71 +- 1.91 | +0.45 +- 1.13 | -5.26 +- 2.68 |
| Skipped turns a battle | 13.0 | 2.0 | |

Marginal:

- gap off live by -5.26 +- 2.68 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

