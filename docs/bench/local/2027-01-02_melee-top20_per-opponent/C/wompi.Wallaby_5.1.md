# wompi.Wallaby 5.1 in melee (C): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | wompi.Wallaby 5.1 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12560 | 6017 | 67.6% | 26 | 0 | 0 | 64.6% | +3.0 |
| 2 | 1 | 14258 | 6985 | 67.1% | 40 | 0 | 0 | 62.8% | +4.3 |
| 3 | 5 | 10896 | 7803 | 58.3% | 22 | 1 | 1 | 62.6% | -4.3 |
| 4 | 4 | 11926 | 7488 | 61.4% | 17 | 1 | 1 | 60.1% | +1.4 |

Battles used against wompi.Wallaby 5.1: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 63.6% ± 7.2, baseline 62.5% ± 3.0, paired diff +1.1 ± 6.1.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

