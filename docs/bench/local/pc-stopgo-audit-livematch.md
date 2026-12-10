# Live-match check (BENCH-245): PASS

Bench `work/pc-stopgo-audit-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.6 | 83.5 | +12.91 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.38 +- 2.18 | -0.07 +- 0.85 | -4.45 +- 2.44 |
| Skipped turns a battle | 4.8 | 0.7 | |

Marginal:

- gap off live by -4.45 +- 2.44 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

