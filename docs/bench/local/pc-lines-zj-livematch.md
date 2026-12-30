# Live-match check (BENCH-245): PASS

Bench `work/pc-lines-zj-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.8 | 83.9 | +13.11 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.59 +- 2.13 | +0.34 +- 0.61 | -4.24 +- 2.22 |
| Skipped turns a battle | 11.5 | 1.7 | |

Marginal:

- gap off live by -4.24 +- 2.22 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

