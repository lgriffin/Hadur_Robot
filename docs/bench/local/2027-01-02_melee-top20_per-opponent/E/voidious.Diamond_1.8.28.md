# voidious.Diamond 1.8.28 in melee (E): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx1500M.

## Battles

| Seed | Hadur place | Hadur score | voidious.Diamond 1.8.28 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 9185 | 10095 | 47.6% | 68 | 2 | 0 | 57.1% | -9.4 |
| 2 | 2 | 10483 | 9701 | 51.9% | 67 | 0 | 0 | 54.5% | -2.6 |
| 3 | 3 | 11314 | 8656 | 56.7% | 86 | 0 | 0 | 48.1% | +8.6 |
| 4 | 3 | 10786 | 9976 | 52.0% | 93 | 0 | 0 | 52.4% | -0.4 |

Battles used against voidious.Diamond 1.8.28: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 52.0% ± 5.9, baseline 53.0% ± 6.1, paired diff -1.0 ± 11.8.

Skipped turns: 314 over 4 battles (78.5 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

