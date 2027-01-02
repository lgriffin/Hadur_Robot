# aaa.r.ScalarR 0.005g.047 in melee (E): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx1500M.

## Battles

| Seed | Hadur place | Hadur score | aaa.r.ScalarR 0.005g.047 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 9185 | 12568 | 42.2% | 68 | 2 | 0 | 49.8% | -7.6 |
| 2 | 2 | 10483 | 16165 | 39.3% | 67 | 2 | 1 | 47.9% | -8.6 |
| 3 | 3 | 11314 | 13366 | 45.8% | 86 | 0 | 0 | 45.2% | +0.6 |
| 4 | 3 | 10786 | 13148 | 45.1% | 93 | 1 | 0 | 37.3% | +7.8 |

Battles used against aaa.r.ScalarR 0.005g.047: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 43.1% ± 4.7, baseline 45.1% ± 8.8, paired diff -2.0 ± 12.2.

Skipped turns: 314 over 4 battles (78.5 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

