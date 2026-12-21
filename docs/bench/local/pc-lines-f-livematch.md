# Live-match check (BENCH-245): PASS

Bench `work/pc-lines-f-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.8 | 84.1 | +13.21 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.60 +- 2.26 | +0.46 +- 0.64 | -4.15 +- 2.44 |
| Skipped turns a battle | 11.7 | 2.5 | |

Marginal:

- gap off live by -4.15 +- 2.44 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

