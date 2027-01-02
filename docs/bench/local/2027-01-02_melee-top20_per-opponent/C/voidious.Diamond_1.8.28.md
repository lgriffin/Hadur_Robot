# voidious.Diamond 1.8.28 in melee (C): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | voidious.Diamond 1.8.28 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12560 | 13680 | 47.9% | 26 | 1 | 1 | 53.8% | -6.0 |
| 2 | 1 | 14258 | 10949 | 56.6% | 40 | 2 | 1 | 53.7% | +2.9 |
| 3 | 5 | 10896 | 13669 | 44.4% | 22 | 1 | 1 | 49.9% | -5.6 |
| 4 | 4 | 11926 | 13172 | 47.5% | 17 | 2 | 0 | 49.4% | -1.9 |

Battles used against voidious.Diamond 1.8.28: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 49.1% ± 8.3, baseline 51.7% ± 3.7, paired diff -2.6 ± 6.6.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

