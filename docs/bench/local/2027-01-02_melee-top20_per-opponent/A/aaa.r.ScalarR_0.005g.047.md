# aaa.r.ScalarR 0.005g.047 in melee (A): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | aaa.r.ScalarR 0.005g.047 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12658 | 15665 | 44.7% | 24 | 6 | 1 | 46.6% | -1.9 |
| 2 | 3 | 12020 | 15485 | 43.7% | 36 | 2 | 2 | 46.0% | -2.3 |
| 3 | 3 | 11658 | 13645 | 46.1% | 37 | 1 | 0 | 49.1% | -3.0 |
| 4 | 3 | 13474 | 14285 | 48.5% | 53 | 4 | 2 | 40.8% | +7.7 |

Battles used against aaa.r.ScalarR 0.005g.047: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 45.8% ± 3.3, baseline 45.6% ± 5.6, paired diff +0.1 ± 8.1.

Skipped turns: 150 over 4 battles (37.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

