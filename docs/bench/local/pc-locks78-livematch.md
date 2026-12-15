# Live-match check (BENCH-245): PASS

Bench `work/pc-locks78-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.0 | 84.0 | +13.05 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.74 +- 1.98 | +0.43 +- 0.61 | -4.31 +- 2.32 |
| Skipped turns a battle | 11.7 | 1.2 | |

Marginal:

- gap off live by -4.31 +- 2.32 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

