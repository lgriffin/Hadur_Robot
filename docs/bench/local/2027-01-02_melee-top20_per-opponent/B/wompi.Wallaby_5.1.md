# wompi.Wallaby 5.1 in melee (B): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | wompi.Wallaby 5.1 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 13672 | 10776 | 55.9% | 46 | 1 | 0 | 61.8% | -5.9 |
| 2 | 1 | 14986 | 8524 | 63.7% | 38 | 2 | 1 | 64.3% | -0.6 |
| 3 | 1 | 16349 | 9149 | 64.1% | 27 | 0 | 0 | 59.2% | +5.0 |
| 4 | 2 | 14602 | 7801 | 65.2% | 29 | 1 | 1 | 63.7% | +1.5 |

Battles used against wompi.Wallaby 5.1: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 62.2% ± 6.8, baseline 62.2% ± 3.7, paired diff +0.0 ± 7.2.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

