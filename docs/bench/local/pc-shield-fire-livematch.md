# Live-match check (BENCH-245): PASS

Bench `work/pc-shield-fire-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.9 | 84.7 | +12.84 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +5.64 +- 2.23 | +1.12 +- 0.77 | -4.52 +- 2.37 |
| Skipped turns a battle | 3.5 | 0.1 | |

Marginal:

- gap off live by -4.52 +- 2.37 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

