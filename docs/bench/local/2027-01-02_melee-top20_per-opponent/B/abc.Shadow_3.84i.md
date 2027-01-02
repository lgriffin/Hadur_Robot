# abc.Shadow 3.84i in melee (B): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | abc.Shadow 3.84i score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 13672 | 13368 | 50.6% | 46 | 1 | 0 | 52.2% | -1.7 |
| 2 | 1 | 14986 | 12905 | 53.7% | 38 | 1 | 0 | 56.6% | -2.8 |
| 3 | 1 | 16349 | 13364 | 55.0% | 27 | 5 | 2 | 51.4% | +3.6 |
| 4 | 2 | 14602 | 11783 | 55.3% | 29 | 3 | 1 | 51.9% | +3.5 |

Battles used against abc.Shadow 3.84i: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 53.7% ± 3.5, baseline 53.0% ± 3.8, paired diff +0.6 ± 5.4.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

