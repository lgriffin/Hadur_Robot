# kc.micro.Figment 1.0 in melee (D): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 11189 | 4412 | 71.7% | 56 | 1 | 1 | 73.6% | -1.8 |
| 2 | 5 | 10480 | 2991 | 77.8% | 35 | 0 | 0 | 69.3% | +8.5 |
| 3 | 3 | 10411 | 3754 | 73.5% | 25 | 0 | 0 | 73.4% | +0.1 |
| 4 | 3 | 10752 | 3481 | 75.5% | 50 | 0 | 0 | 73.1% | +2.5 |

Battles used against kc.micro.Figment 1.0: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 74.6% ± 4.2, baseline 72.3% ± 3.2, paired diff +2.3 ± 7.1.

Skipped turns: 166 over 4 battles (41.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

