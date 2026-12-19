# mn.Combat 3.25.0 in melee (D): hadur117.Hadur 3.26tl

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3326874. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | mn.Combat 3.25.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 8688 | 9746 | 47.1% | 11 | 2 | 0 | 55.2% | -8.1 |
| 2 | 3 | 11314 | 10568 | 51.7% | 5 | 4 | 1 | 52.1% | -0.4 |
| 3 | 2 | 10302 | 9076 | 53.2% | 11 | 0 | 0 | 48.8% | +4.3 |
| 4 | 5 | 9293 | 9296 | 50.0% | 8 | 0 | 0 | 60.4% | -10.4 |
| 5 | 2 | 11515 | 6976 | 62.3% | 13 | 0 | 0 | 58.4% | +3.9 |
| 6 | 4 | 10048 | 7498 | 57.3% | 4 | 0 | 0 | 56.4% | +0.8 |

Battles used against mn.Combat 3.25.0: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 53.6% ± 5.7, baseline 55.2% ± 4.4, paired diff -1.6 ± 6.5.

Skipped turns: 52 over 6 battles (8.7 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

