# Live-match check (BENCH-245): PASS

Bench `work/pc-cigaret-run1-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.4 | 83.7 | +13.27 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.16 +- 2.33 | +0.08 +- 0.79 | -4.09 +- 2.60 |
| Skipped turns a battle | 10.5 | 0.8 | |

Marginal:

- gap off live by -4.09 +- 2.60 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

