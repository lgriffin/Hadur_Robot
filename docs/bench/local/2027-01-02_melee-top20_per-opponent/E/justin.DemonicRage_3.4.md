# justin.DemonicRage 3.4 in melee (E): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx1500M.

## Battles

| Seed | Hadur place | Hadur score | justin.DemonicRage 3.4 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 9185 | 11820 | 43.7% | 68 | 0 | 0 | 46.5% | -2.8 |
| 2 | 2 | 10483 | 9480 | 52.5% | 67 | 1 | 0 | 50.4% | +2.2 |
| 3 | 3 | 11314 | 10824 | 51.1% | 86 | 1 | 1 | 53.4% | -2.3 |
| 4 | 3 | 10786 | 12197 | 46.9% | 93 | 1 | 1 | 48.2% | -1.2 |

Battles used against justin.DemonicRage 3.4: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 48.6% ± 6.4, baseline 49.6% ± 4.8, paired diff -1.0 ± 3.5.

Skipped turns: 314 over 4 battles (78.5 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

