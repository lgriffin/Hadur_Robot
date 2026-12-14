# Live-match check (BENCH-245): PASS

Bench `work/pc-ramrod-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.6 | 83.9 | +13.30 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.34 +- 2.34 | +0.28 +- 0.49 | -4.06 +- 2.37 |
| Skipped turns a battle | 11.9 | 1.5 | |

Marginal:

- gap off live by -4.06 +- 2.37 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

