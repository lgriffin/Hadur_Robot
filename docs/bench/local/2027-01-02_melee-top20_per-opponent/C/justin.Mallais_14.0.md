# justin.Mallais 14.0 in melee (C): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | justin.Mallais 14.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12560 | 10281 | 55.0% | 26 | 2 | 1 | 67.3% | -12.3 |
| 2 | 1 | 14258 | 8095 | 63.8% | 40 | 1 | 1 | 53.3% | +10.5 |
| 3 | 5 | 10896 | 9396 | 53.7% | 22 | 0 | 0 | 59.6% | -5.9 |
| 4 | 4 | 11926 | 10753 | 52.6% | 17 | 1 | 1 | 56.0% | -3.4 |

Battles used against justin.Mallais 14.0: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 56.3% ± 8.1, baseline 59.1% ± 9.7, paired diff -2.8 ± 15.3.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

