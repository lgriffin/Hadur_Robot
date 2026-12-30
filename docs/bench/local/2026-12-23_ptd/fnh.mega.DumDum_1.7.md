# fnh.mega.DumDum 1.7 (live-1.7) vs hadur117.Hadur 3.27

35 rounds x 12 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 52.1% | 31.4% | 63.8% | 11 / 35 | 0.0% | 40.5% | 29 | 0 | 3.30 / 61.0 |
| 2 | 31.4% | 11.4% | 46.6% | 4 / 35 | 0.0% | 36.9% | 25 | 0 | 3.22 / 49.5 |
| 3 | 39.6% | 14.3% | 66.3% | 5 / 35 | 0.0% | 14.6% | 22 | 0 | 3.42 / 112.5 |
| 4 | 33.6% | 17.1% | 46.0% | 6 / 35 | 0.0% | 32.5% | 26 | 0 | 3.29 / 107.5 |
| 5 | 40.5% | 11.4% | 64.5% | 4 / 35 | 0.0% | 32.2% | 14 | 0 | 3.04 / 55.2 |
| 6 | 29.2% | 5.7% | 47.4% | 2 / 35 | 0.0% | 36.3% | 11 | 0 | 2.98 / 72.9 |
| 7 | 36.9% | 8.6% | 67.7% | 3 / 35 | 0.0% | 17.2% | 11 | 0 | 3.17 / 53.0 |
| 8 | 43.0% | 22.9% | 58.0% | 8 / 35 | 0.0% | 27.0% | 15 | 0 | 2.95 / 84.4 |
| 9 | 36.9% | 20.0% | 49.0% | 7 / 35 | 0.0% | 35.2% | 27 | 0 | 2.95 / 122.0 |
| 10 | 42.7% | 8.6% | 76.5% | 3 / 35 | 0.0% | 16.1% | 15 | 0 | 3.17 / 44.6 |
| 11 | 55.0% | 42.9% | 61.6% | 15 / 35 | 0.0% | 37.9% | 13 | 0 | 3.29 / 49.3 |
| 12 | 43.7% | 17.1% | 66.9% | 6 / 35 | 0.0% | 20.4% | 9 | 0 | 3.31 / 41.4 |

Mean score share 40.4% ± 4.9.

## Full report

35 rounds x 12 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 217 over 12 battles (18.1 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | live-1.7 | 40.4% ± 4.9 | 17.6% ± 6.8 | 59.5% ± 6.4 | 74 / 420 | 0.0% ± 0.0 | 28.9% ± 6.0 | 217 | 0 | 3.42 / 122.0 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 12 | 3132 | 46.0% | 37.9% | 0.1% | 15.9% | 950 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 12 | 12 | 0 | 0 | 0.52 | 0 | 0 | 0 |

12 of 12 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 26884 | 33 | 26810 | 19795 (73.6%) | 7089 (26.4%) | 7015 (26.2%) | 473 | 735 | 154 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| fnh.mega.DumDum 1.7 | 0 | - | 0 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 650 | 613 | 615 | 801 | 47.6 / 33.9 | 0 | 1781 | 0 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 28.9% | 217 | 669 | 1 | 63.8 | 1373 / 1764 (78%) | 0 | 0 |

## Opponent memory

"Started warm" counts battles whose first scan loaded a stored profile (MEM-1). Memory failures are profiles that failed to load, fold or save (MEM-4, MEM-3); seed evictions are profiles whose seeds were dropped for room (MEM-5). Tiers are what the profile said at each battle's first scan, and the opening is the gun the opening book chose from them (ADAPT-1; "live" leaves it to the virtual guns, as 1.20 did). Seeds are the gun and surf samples replayed at the start of the last battle (ADAPT-3); seed decays count the waves on which the live data disagreed with the profile and a seed lost weight (RES-4), over all battles.

| Opponent | Started warm | Memory failures | Seed evictions | Tiers by battle | Opening by battle | Seeds (last battle) | Seed decays |
|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 0 / 12 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |

### Stored profiles

Decoded from Hadur's data directory after the opponent's last battle. Hit rates are over all remembered shots; ratings are the virtual guns' weighted hits per wave; the normalised rate weights each of their hits by how small Hadur looked from where they fired, which is what the gun tier reads. Seeds are gun / surf samples. The last column is the estimated score share the profile recorded for each battle, oldest first.

| Opponent | Key | Battles | Rounds | Bytes | Their hit rate | Their normalised rate | Our hit rate | Main / anti-surfer rating | Stopped | Seeds | Tiers | Recorded score share |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | fnh.mega.DumDum | 1 | 35 | 292 | 20.9% | 18.1% ± 1.5 | - | - / - | 8.3% | 0 / 0 | T3/M? | 43% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.
