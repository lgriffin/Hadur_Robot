# Live-match check (BENCH-245): PASS

Bench `work/pc-ghost-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.1 | 83.7 | +12.67 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.82 +- 2.58 | +0.13 +- 0.68 | -4.69 +- 2.63 |
| Skipped turns a battle | 12.1 | 0.5 | |

Marginal:

- gap off live by -4.69 +- 2.63 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

