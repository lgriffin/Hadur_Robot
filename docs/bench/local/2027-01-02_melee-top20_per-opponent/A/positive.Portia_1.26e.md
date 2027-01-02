# positive.Portia 1.26e in melee (A): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | positive.Portia 1.26e score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12658 | 9447 | 57.3% | 24 | 1 | 0 | 59.1% | -1.8 |
| 2 | 3 | 12020 | 10078 | 54.4% | 36 | 2 | 1 | 64.8% | -10.4 |
| 3 | 3 | 11658 | 10089 | 53.6% | 37 | 0 | 0 | 57.5% | -3.9 |
| 4 | 3 | 13474 | 8907 | 60.2% | 53 | 1 | 0 | 53.5% | +6.7 |

Battles used against positive.Portia 1.26e: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 56.4% ± 4.8, baseline 58.7% ± 7.4, paired diff -2.4 ± 11.2.

Skipped turns: 150 over 4 battles (37.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

