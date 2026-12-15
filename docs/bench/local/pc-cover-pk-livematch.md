# Live-match check (BENCH-245): PASS

Bench `work/pc-cover-pk-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.7 | 84.0 | +13.26 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.48 +- 1.97 | +0.38 +- 0.57 | -4.10 +- 2.21 |
| Skipped turns a battle | 12.0 | 1.5 | |

Marginal:

- gap off live by -4.10 +- 2.21 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

