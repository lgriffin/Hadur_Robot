# Live-match check (BENCH-245): PASS

Bench `work/pc-late-exit-cg-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 69.6 | 83.9 | +14.39 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +3.32 +- 2.39 | +0.35 +- 0.68 | -2.96 +- 2.51 |
| Skipped turns a battle | 12.8 | 2.0 | |

The gap between the two robots on the bench is within tolerance of the live gap, so a lead over master on this bench is read as a lead over master live.

Level, not checked by the verdict: our own score on the bench is +3.32 +- 2.39 points off live (the whole Student-t 95% interval is off zero), so the bench reads our absolute level above live; trust differences against master on the same host, not the level. If the opponents were chosen for a low live score (the pc-r31 panel was chosen for a live gap), part of the offset is live noise on a few battles, not a lighter bench.

