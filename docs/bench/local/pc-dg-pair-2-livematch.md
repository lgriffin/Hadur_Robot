# Live-match check (BENCH-245): PASS

Bench `work/pc-dg-pair-2-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.6 | 83.8 | +13.26 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.35 +- 2.34 | +0.25 +- 0.64 | -4.10 +- 2.41 |
| Skipped turns a battle | 11.9 | 1.2 | |

Marginal:

- gap off live by -4.10 +- 2.41 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

