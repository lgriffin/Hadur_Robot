# stelo.Spread 0.9 in melee (D): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | stelo.Spread 0.9 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 11189 | 6890 | 61.9% | 56 | 0 | 0 | 56.3% | +5.6 |
| 2 | 5 | 10480 | 5322 | 66.3% | 35 | 1 | 1 | 63.1% | +3.3 |
| 3 | 3 | 10411 | 6777 | 60.6% | 25 | 0 | 0 | 60.3% | +0.3 |
| 4 | 3 | 10752 | 5325 | 66.9% | 50 | 0 | 0 | 70.7% | -3.8 |

Battles used against stelo.Spread 0.9: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 63.9% ± 5.0, baseline 62.6% ± 9.7, paired diff +1.3 ± 6.4.

Skipped turns: 166 over 4 battles (41.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

