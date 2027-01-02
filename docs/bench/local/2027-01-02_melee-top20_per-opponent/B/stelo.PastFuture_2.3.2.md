# stelo.PastFuture 2.3.2 in melee (B): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | stelo.PastFuture 2.3.2 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 13672 | 7115 | 65.8% | 46 | 1 | 0 | 63.8% | +2.0 |
| 2 | 1 | 14986 | 7708 | 66.0% | 38 | 0 | 0 | 63.2% | +2.8 |
| 3 | 1 | 16349 | 5284 | 75.6% | 27 | 0 | 0 | 64.0% | +11.5 |
| 4 | 2 | 14602 | 6431 | 69.4% | 29 | 0 | 0 | 67.4% | +2.0 |

Battles used against stelo.PastFuture 2.3.2: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 69.2% ± 7.3, baseline 64.6% ± 3.0, paired diff +4.6 ± 7.4.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

