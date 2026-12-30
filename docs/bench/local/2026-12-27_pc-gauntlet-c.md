# Bench: hadur117.Hadur 3.27.1 (cold)

35 rounds x 16 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.10, 48 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 1415 over 112 battles (12.6 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | v1.8 | 32.1% ± 2.9 | 19.5% ± 3.6 | 52.5% ± 1.9 | 109 / 560 | 0.7% ± 0.2 | 5.9% ± 0.3 | 247 | 0 | 3.71 / 49.0 |
| stelo.NeuroVortex 1.9 | v1.9 | 34.4% ± 3.0 | 22.3% ± 3.9 | 53.8% ± 1.9 | 125 / 560 | 0.6% ± 0.2 | 5.8% ± 0.2 | 234 | 0 | 3.78 / 68.8 |
| stelo.NeuroVortex 2.0 | v2.0 | 36.5% ± 2.8 | 25.0% ± 3.6 | 54.8% ± 1.5 | 140 / 560 | 0.5% ± 0.2 | 5.6% ± 0.2 | 258 | 0 | 3.77 / 49.6 |
| stelo.NeuroVortex 2.1 | live | 36.6% ± 3.4 | 25.5% ± 4.7 | 53.9% ± 1.5 | 143 / 560 | 0.6% ± 0.2 | 6.0% ± 0.2 | 272 | 0 | 2.57 / 44.0 |
| fnh.mega.DumDum 1.7 | v1.7 | 57.5% ± 2.0 | 81.1% ± 3.3 | 34.2% ± 1.1 | 454 / 560 | 12.6% ± 0.5 | 8.5% ± 0.3 | 162 | 0 | 1.94 / 58.4 |
| fnh.mega.DumDum 1.8 | v1.8 | 51.4% ± 5.8 | 67.7% ± 9.6 | 35.7% ± 2.0 | 379 / 560 | 12.2% ± 0.4 | 8.7% ± 0.6 | 113 | 0 | 2.08 / 59.5 |
| fnh.mega.DumDum 1.9 | live | 46.8% ± 4.3 | 59.6% ± 7.9 | 35.8% ± 1.3 | 334 / 560 | 12.3% ± 0.3 | 9.3% ± 0.5 | 129 | 0 | 2.21 / 69.9 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 16 | 2425 | 58.1% | 25.9% | 0.0% | 16.0% | 1632 |
| stelo.NeuroVortex 1.9 | 16 | 2337 | 58.2% | 25.9% | 0.0% | 15.9% | 1613 |
| stelo.NeuroVortex 2.0 | 16 | 2267 | 57.9% | 26.3% | 0.0% | 15.8% | 1618 |
| stelo.NeuroVortex 2.1 | 16 | 2284 | 57.0% | 27.2% | 0.0% | 15.7% | 1588 |
| fnh.mega.DumDum 1.7 | 16 | 1855 | 17.9% | 72.8% | 0.1% | 9.2% | 1462 |
| fnh.mega.DumDum 1.8 | 16 | 2197 | 25.7% | 61.9% | 0.2% | 12.1% | 1996 |
| fnh.mega.DumDum 1.9 | 16 | 2454 | 28.8% | 57.6% | 0.3% | 13.4% | 2306 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 16 | 16 | 0 | 0 | 0.44 | 0 | 0 | 0 |
| stelo.NeuroVortex 1.9 | 16 | 15 | 0 | 0 | 0.42 | 1 | 1 | 0 |
| stelo.NeuroVortex 2.0 | 16 | 15 | 0 | 0 | 0.46 | 1 | 1 | 0 |
| stelo.NeuroVortex 2.1 | 16 | 10 | 0 | 0 | 0.49 | 6 | 6 | 0 |
| fnh.mega.DumDum 1.7 | 16 | 15 | 0 | 0 | 0.29 | 1 | 1 | 0 |
| fnh.mega.DumDum 1.8 | 16 | 5 | 0 | 0 | 0.20 | 11 | 11 | 0 |
| fnh.mega.DumDum 1.9 | 16 | 8 | 0 | 0 | 0.23 | 8 | 8 | 0 |

84 of 112 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 66748 | 818 | 65317 | 64831 (97.1%) | 1917 (2.9%) | 486 (0.7%) | 9053 | 540 | 121 |
| stelo.NeuroVortex 1.9 | 65723 | 693 | 64326 | 63934 (97.3%) | 1789 (2.7%) | 392 (0.6%) | 7707 | 649 | 108 |
| stelo.NeuroVortex 2.0 | 65317 | 747 | 63983 | 63523 (97.3%) | 1794 (2.7%) | 460 (0.7%) | 8742 | 519 | 106 |
| stelo.NeuroVortex 2.1 | 63898 | 407 | 62295 | 61926 (96.9%) | 1972 (3.1%) | 369 (0.6%) | 7926 | 485 | 127 |
| fnh.mega.DumDum 1.7 | 55572 | 14 | 55542 | 49252 (88.6%) | 6320 (11.4%) | 6290 (11.3%) | 7495 | 703 | 34 |
| fnh.mega.DumDum 1.8 | 83085 | 24 | 83069 | 77800 (93.6%) | 5285 (6.4%) | 5269 (6.3%) | 9872 | 2506 | 39 |
| fnh.mega.DumDum 1.9 | 99666 | 13 | 99659 | 96588 (96.9%) | 3078 (3.1%) | 3071 (3.1%) | 11657 | 2647 | 32 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| stelo.NeuroVortex 1.8 | 674 | 7873 (1168.1%) | 0 |
| stelo.NeuroVortex 1.9 | 671 | 7632 (1137.4%) | 0 |
| stelo.NeuroVortex 2.0 | 672 | 7646 (1137.8%) | 0 |
| stelo.NeuroVortex 2.1 | 674 | 7167 (1063.4%) | 0 |
| fnh.mega.DumDum 1.7 | 61173 | 5207 (8.5%) | 53733 |
| fnh.mega.DumDum 1.8 | 85209 | 8129 (9.5%) | 77267 |
| fnh.mega.DumDum 1.9 | 100822 | 9917 (9.8%) | 95353 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 650 | 566 | 650 | 1482 | 19.9 / 17.9 | 0 | 5310 | 119 |
| stelo.NeuroVortex 1.9 | 650 | 565 | 650 | 1457 | 20.3 / 17.3 | 0 | 5379 | 132 |
| stelo.NeuroVortex 2.0 | 650 | 564 | 650 | 1469 | 20.6 / 17.0 | 0 | 5364 | 302 |
| stelo.NeuroVortex 2.1 | 650 | 559 | 650 | 1440 | 20.9 / 17.8 | 0 | 7506 | 3 |
| fnh.mega.DumDum 1.7 | 650 | 470 | 572 | 1310 | 20.0 / 38.6 | 0 | 27215 | 1 |
| fnh.mega.DumDum 1.8 | 650 | 475 | 619 | 1829 | 21.5 / 38.9 | 0 | 21190 | 31 |
| fnh.mega.DumDum 1.9 | 650 | 467 | 634 | 2144 | 22.6 / 40.4 | 0 | 17635 | 97 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 5.9% | 247 | 93 | 1 | 116.6 | 7448 / 7873 (95%) | 0 | 0 |
| stelo.NeuroVortex 1.9 | 5.8% | 234 | 75 | 1 | 114.0 | 7158 / 7632 (94%) | 0 | 0 |
| stelo.NeuroVortex 2.0 | 5.6% | 258 | 66 | 1 | 114.0 | 7211 / 7646 (94%) | 0 | 0 |
| stelo.NeuroVortex 2.1 | 6.0% | 272 | 70 | 1 | 110.0 | 6760 / 7167 (94%) | 0 | 0 |
| fnh.mega.DumDum 1.7 | 8.5% | 162 | 276 | 1 | 98.8 | 4649 / 5207 (89%) | 0 | 0 |
| fnh.mega.DumDum 1.8 | 8.7% | 113 | 390 | 1 | 143.7 | 7667 / 8129 (94%) | 0 | 0 |
| fnh.mega.DumDum 1.9 | 9.3% | 129 | 382 | 1 | 174.0 | 9660 / 9917 (97%) | 0 | 0 |

## Opponent memory

"Started warm" counts battles whose first scan loaded a stored profile (MEM-1). Memory failures are profiles that failed to load, fold or save (MEM-4, MEM-3); seed evictions are profiles whose seeds were dropped for room (MEM-5). Tiers are what the profile said at each battle's first scan, and the opening is the gun the opening book chose from them (ADAPT-1; "live" leaves it to the virtual guns, as 1.20 did). Seeds are the gun and surf samples replayed at the start of the last battle (ADAPT-3); seed decays count the waves on which the live data disagreed with the profile and a seed lost weight (RES-4), over all battles.

| Opponent | Started warm | Memory failures | Seed evictions | Tiers by battle | Opening by battle | Seeds (last battle) | Seed decays |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| stelo.NeuroVortex 1.9 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| stelo.NeuroVortex 2.0 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| stelo.NeuroVortex 2.1 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| fnh.mega.DumDum 1.7 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| fnh.mega.DumDum 1.8 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| fnh.mega.DumDum 1.9 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |

### Stored profiles

Decoded from Hadur's data directory after the opponent's last battle. Hit rates are over all remembered shots; ratings are the virtual guns' weighted hits per wave; the normalised rate weights each of their hits by how small Hadur looked from where they fired, which is what the gun tier reads. Seeds are gun / surf samples. The last column is the estimated score share the profile recorded for each battle, oldest first.

| Opponent | Key | Battles | Rounds | Bytes | Their hit rate | Their normalised rate | Our hit rate | Main / anti-surfer rating | Stopped | Seeds | Tiers | Recorded score share |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | stelo.NeuroVortex | 1 | 35 | 300 | 6.6% | 5.7% ± 0.8 | 511.1% | 49.6% / 49.0% | 0.6% | 0 / 0 | T2/M? | 29% |
| stelo.NeuroVortex 1.9 | stelo.NeuroVortex | 1 | 35 | 300 | 6.6% | 5.8% ± 0.8 | 506.7% | 49.7% / 49.1% | 0.8% | 0 / 0 | T2/M? | 39% |
| stelo.NeuroVortex 2.0 | stelo.NeuroVortex | 1 | 35 | 300 | 5.9% | 5.1% ± 0.8 | 444.4% | 49.6% / 49.0% | 0.9% | 0 / 0 | T2/M? | 34% |
| stelo.NeuroVortex 2.1 | stelo.NeuroVortex | 1 | 35 | 300 | 6.3% | 5.4% ± 0.7 | 653.3% | 49.7% / 49.1% | 0.5% | 0 / 0 | T2/M? | 52% |
| fnh.mega.DumDum 1.7 | fnh.mega.DumDum | 1 | 35 | 292 | 10.8% | 7.0% ± 0.9 | 12.8% | - / 20.0% | 5.9% | 0 / 0 | T2/M? | 57% |
| fnh.mega.DumDum 1.8 | fnh.mega.DumDum | 1 | 35 | 292 | 11.8% | 7.2% ± 1.0 | 12.9% | - / 19.2% | 4.8% | 0 / 0 | T3/M? | 47% |
| fnh.mega.DumDum 1.9 | fnh.mega.DumDum | 1 | 35 | 292 | 11.9% | 7.5% ± 0.8 | 13.2% | - / 19.1% | 4.7% | 0 / 0 | T3/M? | 42% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.

## First rounds against last rounds

Per battle, the first 5 rounds against the last 10, then the paired difference (last minus first) over battles with its 95% interval. Win rate is rounds won over rounds with an R record; damage share is bullet damage dealt over dealt plus taken. Positive means the robot does better late in the battle.

| Opponent | Build | Battles | Win rate, first 5 | Win rate, last 10 | Late minus early (pp) | Damage share, first 5 | Damage share, last 10 | Late minus early (pp) |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | hadur117.Hadur 3.27.1 | 16 | 73.8% ± 10.1 | 84.8% ± 4.6 | +11.0 ± 11.1 | 35.5% ± 3.2 | 33.7% ± 1.7 | -1.8 ± 3.6 |
| fnh.mega.DumDum 1.8 | hadur117.Hadur 3.27.1 | 16 | 95.0% ± 4.8 | 64.7% ± 10.3 | -30.3 ± 10.6 | 35.9% ± 4.6 | 36.1% ± 3.2 | +0.3 ± 5.7 |
| fnh.mega.DumDum 1.9 | hadur117.Hadur 3.27.1 | 16 | 90.0% ± 6.7 | 51.7% ± 12.2 | -38.3 ± 14.5 | 34.6% ± 3.7 | 36.2% ± 1.6 | +1.7 ± 3.7 |
| stelo.NeuroVortex 1.8 | hadur117.Hadur 3.27.1 | 16 | 27.5% ± 5.3 | 23.1% ± 8.4 | -4.4 ± 11.3 | 56.2% ± 3.8 | 52.7% ± 2.7 | -3.5 ± 4.9 |
| stelo.NeuroVortex 1.9 | hadur117.Hadur 3.27.1 | 16 | 36.3% ± 8.0 | 15.8% ± 7.4 | -20.4 ± 9.8 | 58.8% ± 4.7 | 52.7% ± 4.4 | -6.1 ± 6.3 |
| stelo.NeuroVortex 2.0 | hadur117.Hadur 3.27.1 | 16 | 28.8% ± 10.3 | 22.6% ± 8.3 | -6.2 ± 15.3 | 56.9% ± 6.1 | 54.3% ± 3.2 | -2.6 ± 7.9 |
| stelo.NeuroVortex 2.1 | hadur117.Hadur 3.27.1 | 16 | 37.5% ± 9.4 | 28.8% ± 9.6 | -8.8 ± 10.2 | 58.1% ± 4.3 | 54.3% ± 3.0 | -3.7 ± 4.9 |
