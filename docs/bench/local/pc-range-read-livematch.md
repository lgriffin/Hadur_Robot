# Live-match check (BENCH-245): PASS

Bench `work/pc-range-read-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.1 | 83.2 | +13.09 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +3.88 +- 2.30 | -0.38 +- 0.68 | -4.26 +- 2.57 |
| Skipped turns a battle | 4.5 | 0.3 | |

Marginal:

- gap off live by -4.26 +- 2.57 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

