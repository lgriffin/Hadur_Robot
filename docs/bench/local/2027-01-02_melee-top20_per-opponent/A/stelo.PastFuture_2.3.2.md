# stelo.PastFuture 2.3.2 in melee (A): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | stelo.PastFuture 2.3.2 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12658 | 6324 | 66.7% | 24 | 0 | 0 | 75.5% | -8.8 |
| 2 | 3 | 12020 | 4757 | 71.6% | 36 | 0 | 0 | 72.7% | -1.0 |
| 3 | 3 | 11658 | 4052 | 74.2% | 37 | 0 | 0 | 70.0% | +4.2 |
| 4 | 3 | 13474 | 6040 | 69.0% | 53 | 1 | 1 | 63.3% | +5.7 |

Battles used against stelo.PastFuture 2.3.2: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 70.4% ± 5.2, baseline 70.4% ± 8.3, paired diff +0.0 ± 10.4.

Skipped turns: 150 over 4 battles (37.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

