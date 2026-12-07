# Transplant read: 40 opponents, 79 battles paired across arms (1 finished battles left out), arms c, aa, hp, bm, mb, bb

Damage is bullet damage (ram damage is not in arms.tsv); opponents that ram read low on both sides.

| arm | score share | damage taken/rd | damage dealt/rd | survival share | skipped turns/battle |
|---|---:|---:|---:|---:|---:|
| c | 72.07 | 26.8 | 31.5 | 86.9 | 13.3 |
| aa | 72.44 | 27.1 | 31.5 | 87.9 | 13.7 |
| hp | 71.77 | 27.5 | 31.6 | 87.2 | 15.1 |
| bm | 66.31 | 24.3 | 26.3 | 77.8 | 23.6 |
| mb | 62.35 | 18.6 | 37.7 | 56.0 | 12.8 |
| bb | 79.66 | 21.2 | 33.2 | 94.2 | 4.8 |

## Validation

paired battles 79 against 72 required (40 opponents x 2 seeds x 90%)

hp minus c score share: -0.30 (tolerance +-2.5)
bm score share 66.31 against floor 54.05 (75% of c)
mb score share 62.35 against floor 54.05 (75% of c)
PASS
