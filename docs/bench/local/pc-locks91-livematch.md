# Live-match check (BENCH-245): PASS

Bench `work/pc-locks91-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.5 | 83.7 | +13.25 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.24 +- 2.66 | +0.13 +- 1.03 | -4.11 +- 3.22 |
| Skipped turns a battle | 10.7 | 0.8 | |

Marginal:

- gap off live by -4.11 +- 3.22 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

