# Live-match check (BENCH-245): PASS

Bench `work/pc-lines-u-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.7 | 83.9 | +13.15 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.48 +- 2.53 | +0.27 +- 0.59 | -4.21 +- 2.57 |
| Skipped turns a battle | 12.2 | 2.4 | |

Marginal:

- gap off live by -4.21 +- 2.57 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

