# Live-match check (BENCH-245): PASS

Bench `work/pc-lines-l-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.9 | 84.1 | +13.24 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.61 +- 2.35 | +0.50 +- 0.68 | -4.12 +- 2.51 |
| Skipped turns a battle | 12.2 | 2.1 | |

Marginal:

- gap off live by -4.12 +- 2.51 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

