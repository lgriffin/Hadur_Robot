# wompi.Numbat 2.1 in melee (C): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | wompi.Numbat 2.1 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12560 | 10897 | 53.5% | 26 | 1 | 1 | 59.1% | -5.5 |
| 2 | 1 | 14258 | 10764 | 57.0% | 40 | 2 | 2 | 62.8% | -5.9 |
| 3 | 5 | 10896 | 7778 | 58.3% | 22 | 1 | 1 | 54.8% | +3.5 |
| 4 | 4 | 11926 | 8452 | 58.5% | 17 | 1 | 1 | 53.7% | +4.8 |

Battles used against wompi.Numbat 2.1: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 56.8% ± 3.7, baseline 57.6% ± 6.6, paired diff -0.8 ± 9.1.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

