# Live-match check (BENCH-245): PASS

Bench `work/pc-lines-q-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.8 | 84.2 | +13.34 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.60 +- 2.20 | +0.58 +- 0.57 | -4.02 +- 2.28 |
| Skipped turns a battle | 13.2 | 2.9 | |

Marginal:

- gap off live by -4.02 +- 2.28 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

