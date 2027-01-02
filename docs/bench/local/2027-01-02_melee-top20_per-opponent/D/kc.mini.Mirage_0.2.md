# kc.mini.Mirage 0.2 in melee (D): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | kc.mini.Mirage 0.2 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 11189 | 10704 | 51.1% | 56 | 2 | 2 | 45.8% | +5.3 |
| 2 | 5 | 10480 | 10601 | 49.7% | 35 | 1 | 1 | 51.2% | -1.5 |
| 3 | 3 | 10411 | 9757 | 51.6% | 25 | 1 | 1 | 48.2% | +3.5 |
| 4 | 3 | 10752 | 9014 | 54.4% | 50 | 0 | 0 | 54.1% | +0.3 |

Battles used against kc.mini.Mirage 0.2: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 51.7% ± 3.1, baseline 49.8% ± 5.7, paired diff +1.9 ± 4.9.

Skipped turns: 166 over 4 battles (41.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

