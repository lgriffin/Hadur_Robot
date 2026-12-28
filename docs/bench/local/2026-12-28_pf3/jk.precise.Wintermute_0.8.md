# jk.precise.Wintermute 0.8 (learner) vs nn.PokerFace 1.9.1

35 rounds x 8 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G.

## Battles

| Seed | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 87.0% | 100.0% | 71.2% | 35 / 35 | - | - | 0 | - | 1.92 / 16.2 |
| 2 | 83.0% | 97.1% | 66.4% | 34 / 35 | - | - | 0 | - | 1.90 / 17.8 |
| 3 | 85.5% | 100.0% | 68.3% | 35 / 35 | - | - | 0 | - | 1.80 / 13.7 |
| 4 | 84.9% | 100.0% | 67.8% | 35 / 35 | - | - | 5 | - | 1.94 / 13.9 |
| 5 | 86.8% | 100.0% | 70.5% | 35 / 35 | - | - | 0 | - | 1.96 / 11.8 |
| 6 | 87.4% | 100.0% | 72.0% | 35 / 35 | - | - | 0 | - | 1.80 / 14.3 |
| 7 | 86.6% | 100.0% | 69.8% | 35 / 35 | - | - | 1 | - | 1.87 / 15.4 |
| 8 | 88.5% | 100.0% | 74.0% | 35 / 35 | - | - | 0 | - | 1.83 / 15.4 |

Mean score share 86.2% ± 1.4.

## Full report

35 rounds x 8 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G.

Shares are the robot's fraction of the two robots' total, mean ± 95% interval over battles. It is a reference build, not Hadur: it writes no R records, so the columns that come from them show "-" and the battle's trust rests on the engine's skipped turns alone.

Skipped turns: 6 over 8 battles (0.8 per battle, most in one battle 5). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| jk.precise.Wintermute 0.8 | learner | 86.2% ± 1.4 | 99.6% ± 0.8 | 70.0% ± 2.0 | 279 / 280 | - | - | 6 | - | 1.96 / 17.8 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| jk.precise.Wintermute 0.8 | 8 | 599 | 1.0% | 98.4% | 0.0% | 0.6% | 794 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| jk.precise.Wintermute 0.8 | 8 | 8 | n/a | 0 | 0.02 | 0 | 0 | 0 |

8 of 8 battles trusted.
