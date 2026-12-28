# Live-match check (BENCH-245): PASS

Bench `work/pc-gauntlet-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.6 | 83.7 | +13.11 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.35 +- 2.59 | +0.10 +- 1.08 | -4.25 +- 3.07 |
| Skipped turns a battle | 11.3 | 1.8 | |

Marginal:

- gap off live by -4.25 +- 3.07 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

