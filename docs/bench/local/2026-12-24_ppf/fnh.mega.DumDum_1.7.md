# fnh.mega.DumDum 1.7 (live-1.7) vs hadur117.Hadur 3.27

35 rounds x 12 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 37.5% | 22.9% | 47.7% | 8 / 35 | 0.0% | 43.6% | 8 | 0 | 2.31 / 32.1 |
| 2 | 36.2% | 5.7% | 67.9% | 2 / 35 | 0.0% | 22.0% | 16 | 0 | 2.59 / 48.0 |
| 3 | 43.3% | 25.7% | 58.3% | 9 / 35 | 0.0% | 18.0% | 10 | 0 | 2.59 / 81.8 |
| 4 | 44.4% | 31.4% | 53.9% | 11 / 35 | 0.0% | 28.3% | 15 | 0 | 2.46 / 38.6 |
| 5 | 35.3% | 8.6% | 62.4% | 3 / 35 | 0.0% | 17.9% | 12 | 0 | 2.37 / 48.8 |
| 6 | 37.4% | 22.9% | 49.2% | 8 / 35 | 0.0% | 28.7% | 6 | 0 | 2.08 / 35.9 |
| 7 | 36.9% | 11.4% | 63.6% | 4 / 35 | 0.0% | 19.4% | 13 | 0 | 2.68 / 50.1 |
| 8 | 30.7% | 14.3% | 43.1% | 5 / 35 | 0.0% | 38.2% | 8 | 0 | 2.41 / 79.1 |
| 9 | 35.5% | 8.6% | 63.2% | 3 / 35 | 0.0% | 17.4% | 6 | 0 | 2.90 / 44.0 |
| 10 | 47.0% | 25.7% | 60.9% | 9 / 35 | 0.0% | 35.1% | 8 | 0 | 2.85 / 45.1 |
| 11 | 39.7% | 25.7% | 52.2% | 9 / 35 | 0.0% | 21.1% | 11 | 0 | 2.79 / 34.8 |
| 12 | 41.3% | 11.4% | 68.8% | 4 / 35 | 0.0% | 24.7% | 16 | 0 | 2.75 / 77.5 |

Mean score share 38.8% ± 2.9.

## Full report

35 rounds x 12 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 129 over 12 battles (10.8 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | live-1.7 | 38.8% ± 2.9 | 17.9% ± 5.5 | 57.6% ± 5.3 | 75 / 420 | 0.0% ± 0.0 | 26.2% ± 5.6 | 129 | 0 | 2.90 / 81.8 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 12 | 3087 | 46.6% | 37.4% | 0.1% | 15.9% | 921 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 12 | 11 | 0 | 0 | 0.31 | 1 | 0 | 0 |

11 of 12 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 25754 | 31 | 25644 | 18020 (70.0%) | 7734 (30.0%) | 7624 (29.7%) | 420 | 630 | 99 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| fnh.mega.DumDum 1.7 | 0 | - | 0 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 650 | 606 | 629 | 772 | 42.9 / 32.9 | 0 | 1814 | 0 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 26.2% | 129 | 264 | 1 | 61.0 | 1326 / 1809 (73%) | 0 | 0 |

## Opponent memory

"Started warm" counts battles whose first scan loaded a stored profile (MEM-1). Memory failures are profiles that failed to load, fold or save (MEM-4, MEM-3); seed evictions are profiles whose seeds were dropped for room (MEM-5). Tiers are what the profile said at each battle's first scan, and the opening is the gun the opening book chose from them (ADAPT-1; "live" leaves it to the virtual guns, as 1.20 did). Seeds are the gun and surf samples replayed at the start of the last battle (ADAPT-3); seed decays count the waves on which the live data disagreed with the profile and a seed lost weight (RES-4), over all battles.

| Opponent | Started warm | Memory failures | Seed evictions | Tiers by battle | Opening by battle | Seeds (last battle) | Seed decays |
|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 0 / 12 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |

### Stored profiles

Decoded from Hadur's data directory after the opponent's last battle. Hit rates are over all remembered shots; ratings are the virtual guns' weighted hits per wave; the normalised rate weights each of their hits by how small Hadur looked from where they fired, which is what the gun tier reads. Seeds are gun / surf samples. The last column is the estimated score share the profile recorded for each battle, oldest first.

| Opponent | Key | Battles | Rounds | Bytes | Their hit rate | Their normalised rate | Our hit rate | Main / anti-surfer rating | Stopped | Seeds | Tiers | Recorded score share |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | fnh.mega.DumDum | 1 | 35 | 292 | 24.9% | 24.2% ± 1.7 | - | - / - | 8.6% | 0 / 0 | T3/M? | 41% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.
