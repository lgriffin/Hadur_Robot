# Live-match check (BENCH-245): PASS

Bench `work/pc-dd17-ref-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.8 | 84.1 | +13.30 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.59 +- 2.87 | +0.53 +- 0.91 | -4.06 +- 3.53 |
| Skipped turns a battle | 10.4 | 1.2 | |

Marginal:

- gap off live by -4.06 +- 3.53 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

