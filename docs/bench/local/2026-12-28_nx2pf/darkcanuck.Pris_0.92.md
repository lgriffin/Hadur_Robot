# darkcanuck.Pris 0.92 (learner) vs nn.PokerFace 1.9.1

35 rounds x 8 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 81.9% | 97.1% | 65.1% | 34 / 35 | - | - | 11 | - | 2.95 / 29.7 |
| 2 | 85.1% | 100.0% | 68.9% | 35 / 35 | - | - | 1 | - | 2.82 / 29.4 |
| 3 | 77.6% | 94.3% | 62.0% | 33 / 35 | - | - | 7 | - | 3.03 / 26.0 |
| 4 | 86.4% | 100.0% | 70.4% | 35 / 35 | - | - | 3 | - | 2.92 / 26.1 |
| 5 | 83.4% | 97.1% | 68.2% | 34 / 35 | - | - | 8 | - | 2.90 / 24.6 |
| 6 | 81.0% | 94.3% | 66.2% | 33 / 35 | - | - | 10 | - | 2.95 / 21.4 |
| 7 | 84.2% | 97.1% | 69.5% | 34 / 35 | - | - | 2 | - | 2.67 / 15.6 |
| 8 | 83.8% | 100.0% | 66.7% | 35 / 35 | - | - | 8 | - | 2.64 / 16.8 |

Mean score share 82.9% ± 2.3.

## Full report

35 rounds x 8 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Shares are the robot's fraction of the two robots' total, mean ± 95% interval over battles. It is a reference build, not Hadur: it writes no R records, so the columns that come from them show "-" and the battle's trust rests on the engine's skipped turns alone.

Skipped turns: 50 over 8 battles (6.3 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| darkcanuck.Pris 0.92 | learner | 82.9% ± 2.3 | 97.5% ± 2.0 | 67.1% ± 2.3 | 273 / 280 | - | - | 50 | - | 3.03 / 29.7 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| darkcanuck.Pris 0.92 | 8 | 787 | 5.6% | 92.0% | 0.0% | 2.5% | 767 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| darkcanuck.Pris 0.92 | 8 | 8 | n/a | 0 | 0.18 | 0 | 0 | 0 |

8 of 8 battles trusted.
