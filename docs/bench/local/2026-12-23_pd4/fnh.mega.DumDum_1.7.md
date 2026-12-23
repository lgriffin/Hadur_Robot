# fnh.mega.DumDum 1.7 (live-1.7) vs hadur117.Hadur 3.27

35 rounds x 12 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 39.5% | 11.4% | 68.4% | 4 / 35 | 0.0% | 21.2% | 15 | 0 | 3.05 / 48.6 |
| 2 | 40.8% | 11.4% | 71.5% | 4 / 35 | 0.0% | 15.6% | 21 | 0 | 3.12 / 59.4 |
| 3 | 46.7% | 17.1% | 72.6% | 6 / 35 | 0.0% | 21.3% | 10 | 0 | 3.07 / 87.0 |
| 4 | 47.1% | 14.3% | 72.8% | 5 / 35 | 0.0% | 31.2% | 19 | 0 | 2.97 / 52.9 |
| 5 | 29.3% | 8.6% | 43.5% | 3 / 35 | 0.0% | 38.1% | 8 | 0 | 2.77 / 37.7 |
| 6 | 36.2% | 25.7% | 45.2% | 9 / 35 | 0.0% | 25.9% | 16 | 0 | 3.06 / 40.2 |
| 7 | 32.6% | 8.6% | 55.9% | 3 / 35 | 0.0% | 21.9% | 15 | 0 | 3.13 / 89.7 |
| 8 | 34.1% | 14.3% | 50.3% | 5 / 35 | 0.0% | 28.9% | 15 | 0 | 3.09 / 47.2 |
| 9 | 37.2% | 11.4% | 61.9% | 4 / 35 | 0.0% | 23.3% | 14 | 0 | 3.26 / 44.3 |
| 10 | 46.3% | 28.6% | 58.8% | 10 / 35 | 0.0% | 36.3% | 16 | 0 | 3.28 / 58.5 |
| 11 | 39.5% | 8.6% | 70.0% | 3 / 35 | 0.0% | 16.2% | 25 | 0 | 3.13 / 64.7 |
| 12 | 42.0% | 17.1% | 63.2% | 6 / 35 | 0.0% | 27.0% | 16 | 0 | 3.06 / 48.7 |

Mean score share 39.3% ± 3.6.

## Full report

35 rounds x 12 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 190 over 12 battles (15.8 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | live-1.7 | 39.3% ± 3.6 | 14.8% ± 4.2 | 61.2% ± 6.7 | 62 / 420 | 0.0% ± 0.0 | 25.6% ± 4.5 | 190 | 0 | 3.28 / 89.7 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 12 | 3025 | 49.3% | 34.3% | 0.2% | 16.2% | 1050 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 12 | 12 | 0 | 0 | 0.45 | 0 | 0 | 0 |

12 of 12 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 31028 | 25 | 30862 | 24614 (79.3%) | 6414 (20.7%) | 6248 (20.2%) | 854 | 763 | 129 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| fnh.mega.DumDum 1.7 | 0 | - | 0 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 400 | 611 | 400 | 900 | 44.3 / 29.7 | 0 | 928 | 0 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 25.6% | 190 | 722 | 1 | 73.5 | 1810 / 2199 (82%) | 0 | 0 |

## Opponent memory

"Started warm" counts battles whose first scan loaded a stored profile (MEM-1). Memory failures are profiles that failed to load, fold or save (MEM-4, MEM-3); seed evictions are profiles whose seeds were dropped for room (MEM-5). Tiers are what the profile said at each battle's first scan, and the opening is the gun the opening book chose from them (ADAPT-1; "live" leaves it to the virtual guns, as 1.20 did). Seeds are the gun and surf samples replayed at the start of the last battle (ADAPT-3); seed decays count the waves on which the live data disagreed with the profile and a seed lost weight (RES-4), over all battles.

| Opponent | Started warm | Memory failures | Seed evictions | Tiers by battle | Opening by battle | Seeds (last battle) | Seed decays |
|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 0 / 12 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |

### Stored profiles

Decoded from Hadur's data directory after the opponent's last battle. Hit rates are over all remembered shots; ratings are the virtual guns' weighted hits per wave; the normalised rate weights each of their hits by how small Hadur looked from where they fired, which is what the gun tier reads. Seeds are gun / surf samples. The last column is the estimated score share the profile recorded for each battle, oldest first.

| Opponent | Key | Battles | Rounds | Bytes | Their hit rate | Their normalised rate | Our hit rate | Main / anti-surfer rating | Stopped | Seeds | Tiers | Recorded score share |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | fnh.mega.DumDum | 1 | 35 | 292 | 27.2% | 25.7% ± 1.7 | - | - / - | 9.0% | 0 / 0 | T3/M? | 42% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.
