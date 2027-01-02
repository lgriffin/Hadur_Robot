# wompi.Numbat 2.1 in melee (E): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx1500M.

## Battles

| Seed | Hadur place | Hadur score | wompi.Numbat 2.1 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 9185 | 8641 | 51.5% | 68 | 0 | 0 | 61.9% | -10.4 |
| 2 | 2 | 10483 | 5801 | 64.4% | 67 | 0 | 0 | 64.2% | +0.1 |
| 3 | 3 | 11314 | 6222 | 64.5% | 86 | 0 | 0 | 60.2% | +4.3 |
| 4 | 3 | 10786 | 8613 | 55.6% | 93 | 2 | 2 | 42.6% | +13.0 |

Battles used against wompi.Numbat 2.1: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 59.0% ± 10.3, baseline 57.2% ± 15.8, paired diff +1.8 ± 15.5.

Skipped turns: 314 over 4 battles (78.5 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

