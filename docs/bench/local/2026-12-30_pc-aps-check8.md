# pc-aps-check8: stopped on its skip limit at 6,865 of 7,272 census battles

The census halted at 09:56 UTC on 30 Dec on the rule 'skips 60 over 200 arms c aa' (60.7 a battle over the last 200 of c and aa). The queue did not write arms.tsv, so it was rebuilt from the kept per-battle rows (arm-row.tsv) with no battle run again and the stop rule unchanged. Read: multiarm.py on all 6,865 battles; the trimmed read leaves out the last 200 battles of c and aa (m -0.87 ± 0.19, aa -0.07 ± 0.13).


Files: `C:/Users/leigh/AppData/Local/Temp/claude/s/191022859279/scratchpad/arms-full.tsv`

## All files pooled

A/A: aa - c = -0.04 ± 0.12 points over 1208 opponents; 1% band ± 0.24, inside: the run stands.

| Arm | Opponents | Level | vs ref | Field (census-weighted) | Skips a battle | Skips a round | Trusted | Disables /100 | Battles |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| aa | 1208 | 95.72 | -0.04 ± 0.12 | - | 49.3 | 1.41 | 71% | 55.5 | 2286 of 2286 |
| c | 1209 | 95.77 | ref | - | 49.8 | 1.42 | 70% | 54.5 | 2288 of 2288 |
| m | 1209 | 94.88 | -0.86 ± 0.19 | - | 49.1 | 1.40 | 71% | 54.9 | 2291 of 2291 |

Difference against the reference by band (points, opponents):

| Arm | Band 1 | Band 2 | Band 3 | Band 4 | Band 5 | Band 6 |
|---|---:|---:|---:|---:|---:|---:|
| aa | -0.17 ± 2.83 (9) | -1.05 ± 1.54 (40) | -0.18 ± 0.50 (150) | +0.31 ± 0.38 (200) | -0.13 ± 0.22 (299) | -0.01 ± 0.08 (510) |
| m | -12.28 ± 7.12 (9) | -4.92 ± 2.12 (40) | -1.32 ± 0.79 (150) | -0.95 ± 0.50 (200) | -0.80 ± 0.29 (299) | -0.22 ± 0.09 (510) |
