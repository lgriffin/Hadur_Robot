# wompi.Wallaby 5.1 in melee (A): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | wompi.Wallaby 5.1 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12658 | 6939 | 64.6% | 24 | 0 | 0 | 62.6% | +2.0 |
| 2 | 3 | 12020 | 5448 | 68.8% | 36 | 1 | 0 | 61.7% | +7.1 |
| 3 | 3 | 11658 | 7186 | 61.9% | 37 | 0 | 0 | 68.5% | -6.6 |
| 4 | 3 | 13474 | 7183 | 65.2% | 53 | 2 | 0 | 59.5% | +5.7 |

Battles used against wompi.Wallaby 5.1: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 65.1% ± 4.5, baseline 63.1% ± 6.1, paired diff +2.1 ± 9.8.

Skipped turns: 150 over 4 battles (37.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

