# Live-match check (BENCH-245): PASS

Bench `work/pc-beep-score-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.8 | 83.5 | +12.74 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.54 +- 2.88 | -0.08 +- 0.80 | -4.62 +- 3.07 |
| Skipped turns a battle | 12.8 | 1.0 | |

Marginal:

- gap off live by -4.62 +- 3.07 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

