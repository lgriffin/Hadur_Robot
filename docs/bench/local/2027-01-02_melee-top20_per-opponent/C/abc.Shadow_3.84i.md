# abc.Shadow 3.84i in melee (C): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | abc.Shadow 3.84i score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12560 | 12222 | 50.7% | 26 | 3 | 2 | 57.5% | -6.8 |
| 2 | 1 | 14258 | 11123 | 56.2% | 40 | 4 | 3 | 55.4% | +0.8 |
| 3 | 5 | 10896 | 12102 | 47.4% | 22 | 2 | 1 | 51.6% | -4.2 |
| 4 | 4 | 11926 | 12282 | 49.3% | 17 | 2 | 1 | 45.5% | +3.8 |

Battles used against abc.Shadow 3.84i: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 50.9% ± 6.0, baseline 52.5% ± 8.4, paired diff -1.6 ± 7.6.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

