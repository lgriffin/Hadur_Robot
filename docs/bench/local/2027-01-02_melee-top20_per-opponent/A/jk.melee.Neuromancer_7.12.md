# jk.melee.Neuromancer 7.12 in melee (A): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | jk.melee.Neuromancer 7.12 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12658 | 11728 | 51.9% | 24 | 2 | 1 | 46.6% | +5.3 |
| 2 | 3 | 12020 | 12321 | 49.4% | 36 | 0 | 0 | 51.3% | -2.0 |
| 3 | 3 | 11658 | 14484 | 44.6% | 37 | 2 | 0 | 48.1% | -3.5 |
| 4 | 3 | 13474 | 14345 | 48.4% | 53 | 6 | 2 | 48.1% | +0.4 |

Battles used against jk.melee.Neuromancer 7.12: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 48.6% ± 4.8, baseline 48.5% ± 3.2, paired diff +0.0 ± 6.1.

Skipped turns: 150 over 4 battles (37.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

