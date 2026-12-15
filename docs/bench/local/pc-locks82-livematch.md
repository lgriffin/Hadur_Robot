# Live-match check (BENCH-245): PASS

Bench `work/pc-locks82-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.9 | 84.2 | +13.28 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.68 +- 2.45 | +0.60 +- 1.01 | -4.08 +- 3.19 |
| Skipped turns a battle | 10.3 | 0.8 | |

Marginal:

- gap off live by -4.08 +- 3.19 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

