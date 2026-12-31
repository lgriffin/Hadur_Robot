# Live-match check (BENCH-245): PASS

Bench `work/pc-counter-moves-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.1 | 83.6 | +13.48 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +3.90 +- 2.74 | +0.03 +- 0.76 | -3.87 +- 3.03 |
| Skipped turns a battle | 13.3 | 3.9 | |

The gap between the two robots on the bench is within tolerance of the live gap, so a lead over master on this bench is read as a lead over master live.

Level, not checked by the verdict: our own score on the bench is +3.90 +- 2.74 points off live (the whole Student-t 95% interval is off zero), so the bench reads our absolute level above live; trust differences against master on the same host, not the level. If the opponents were chosen for a low live score (the pc-r31 panel was chosen for a live gap), part of the offset is live noise on a few battles, not a lighter bench.

