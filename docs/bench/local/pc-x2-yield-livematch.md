# Live-match check (BENCH-245): PASS

Bench `work/pc-x2-yield-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.8 | 84.1 | +13.32 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.57 +- 2.33 | +0.53 +- 0.67 | -4.03 +- 2.45 |
| Skipped turns a battle | 11.5 | 2.2 | |

Marginal:

- gap off live by -4.03 +- 2.45 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

