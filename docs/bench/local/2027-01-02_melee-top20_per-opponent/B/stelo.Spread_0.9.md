# stelo.Spread 0.9 in melee (B): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | stelo.Spread 0.9 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 13672 | 8695 | 61.1% | 46 | 0 | 0 | 64.2% | -3.1 |
| 2 | 1 | 14986 | 8632 | 63.5% | 38 | 1 | 0 | 64.2% | -0.7 |
| 3 | 1 | 16349 | 7322 | 69.1% | 27 | 0 | 0 | 64.0% | +5.1 |
| 4 | 2 | 14602 | 7663 | 65.6% | 29 | 2 | 1 | 59.4% | +6.2 |

Battles used against stelo.Spread 0.9: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 64.8% ± 5.4, baseline 62.9% ± 3.8, paired diff +1.9 ± 7.2.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

