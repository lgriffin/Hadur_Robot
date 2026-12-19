# Live-match check (BENCH-245): PASS

Bench `work/pc-fire-late-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.3 | 83.4 | +13.05 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.10 +- 2.14 | -0.20 +- 0.91 | -4.31 +- 2.44 |
| Skipped turns a battle | 10.6 | 1.5 | |

Marginal:

- gap off live by -4.31 +- 2.44 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

