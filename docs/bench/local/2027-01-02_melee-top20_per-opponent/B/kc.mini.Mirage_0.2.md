# kc.mini.Mirage 0.2 in melee (B): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | kc.mini.Mirage 0.2 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 13672 | 13415 | 50.5% | 46 | 1 | 0 | 53.6% | -3.1 |
| 2 | 1 | 14986 | 13316 | 53.0% | 38 | 1 | 0 | 54.1% | -1.2 |
| 3 | 1 | 16349 | 13460 | 54.8% | 27 | 3 | 3 | 50.7% | +4.1 |
| 4 | 2 | 14602 | 13532 | 51.9% | 29 | 0 | 0 | 53.0% | -1.1 |

Battles used against kc.mini.Mirage 0.2: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 52.5% ± 2.9, baseline 52.8% ± 2.4, paired diff -0.3 ± 4.9.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

