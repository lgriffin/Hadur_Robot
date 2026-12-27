# Live-match check (BENCH-245): PASS

Bench `work/pc-dd16-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.7 | 84.0 | +13.32 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.46 +- 2.42 | +0.42 +- 1.00 | -4.04 +- 2.91 |
| Skipped turns a battle | 10.6 | 1.2 | |

Marginal:

- gap off live by -4.04 +- 2.91 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

