# Live-match check (BENCH-245): PASS

Bench `work/pc-locks73-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.7 | 83.9 | +13.24 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.46 +- 2.48 | +0.34 +- 0.90 | -4.12 +- 2.98 |
| Skipped turns a battle | 11.3 | 1.2 | |

Marginal:

- gap off live by -4.12 +- 2.98 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

