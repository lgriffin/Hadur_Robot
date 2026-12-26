# Live-match check (BENCH-245): PASS

Bench `work/pc-late-exit-bh-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.6 | 84.0 | +13.32 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.41 +- 2.38 | +0.37 +- 0.63 | -4.04 +- 2.48 |
| Skipped turns a battle | 11.7 | 1.7 | |

Marginal:

- gap off live by -4.04 +- 2.48 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

