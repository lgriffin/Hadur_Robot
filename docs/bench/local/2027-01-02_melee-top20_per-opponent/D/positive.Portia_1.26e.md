# positive.Portia 1.26e in melee (D): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | positive.Portia 1.26e score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 11189 | 8453 | 57.0% | 56 | 0 | 0 | 49.5% | +7.5 |
| 2 | 5 | 10480 | 10716 | 49.4% | 35 | 0 | 0 | 48.4% | +1.0 |
| 3 | 3 | 10411 | 8698 | 54.5% | 25 | 0 | 0 | 55.6% | -1.2 |
| 4 | 3 | 10752 | 10144 | 51.5% | 50 | 2 | 1 | 59.7% | -8.3 |

Battles used against positive.Portia 1.26e: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 53.1% ± 5.3, baseline 53.3% ± 8.5, paired diff -0.2 ± 10.3.

Skipped turns: 166 over 4 battles (41.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

