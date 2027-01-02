# justin.DemonicRage 3.4 in melee (B): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | justin.DemonicRage 3.4 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 13672 | 13142 | 51.0% | 46 | 0 | 0 | 48.5% | +2.5 |
| 2 | 1 | 14986 | 12229 | 55.1% | 38 | 4 | 3 | 52.9% | +2.1 |
| 3 | 1 | 16349 | 12908 | 55.9% | 27 | 4 | 2 | 50.8% | +5.1 |
| 4 | 2 | 14602 | 13630 | 51.7% | 29 | 1 | 0 | 53.4% | -1.7 |

Battles used against justin.DemonicRage 3.4: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 53.4% ± 3.8, baseline 51.4% ± 3.6, paired diff +2.0 ± 4.5.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

