# rz.Aleph 0.34 in melee (B): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | rz.Aleph 0.34 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 13672 | 10778 | 55.9% | 46 | 0 | 0 | 53.7% | +2.2 |
| 2 | 1 | 14986 | 12611 | 54.3% | 38 | 2 | 2 | 57.8% | -3.5 |
| 3 | 1 | 16349 | 12676 | 56.3% | 27 | 1 | 1 | 54.0% | +2.3 |
| 4 | 2 | 14602 | 12757 | 53.4% | 29 | 1 | 1 | 53.2% | +0.2 |

Battles used against rz.Aleph 0.34: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 55.0% ± 2.2, baseline 54.7% ± 3.4, paired diff +0.3 ± 4.3.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

