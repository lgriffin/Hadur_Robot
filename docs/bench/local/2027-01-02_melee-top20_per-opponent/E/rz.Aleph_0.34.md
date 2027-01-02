# rz.Aleph 0.34 in melee (E): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx1500M.

## Battles

| Seed | Hadur place | Hadur score | rz.Aleph 0.34 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 9185 | 9438 | 49.3% | 68 | 1 | 0 | 56.5% | -7.2 |
| 2 | 2 | 10483 | 10006 | 51.2% | 67 | 0 | 0 | 54.2% | -3.0 |
| 3 | 3 | 11314 | 8957 | 55.8% | 86 | 0 | 0 | 58.7% | -2.9 |
| 4 | 3 | 10786 | 8351 | 56.4% | 93 | 0 | 0 | 43.4% | +13.0 |

Battles used against rz.Aleph 0.34: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 53.2% ± 5.5, baseline 53.2% ± 10.8, paired diff -0.0 ± 14.2.

Skipped turns: 314 over 4 battles (78.5 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

