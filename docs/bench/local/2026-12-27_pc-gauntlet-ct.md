# Bench: hadur117.Hadur 3.27.1 (cold)

35 rounds x 16 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.10, 48 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 1778 over 112 battles (15.9 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | v1.8 | 60.2% ± 1.6 | 67.9% ± 2.0 | 46.7% ± 1.0 | 380 / 560 | 1.9% ± 0.3 | 7.0% ± 0.1 | 351 | 0 | 4.85 / 93.4 |
| stelo.NeuroVortex 1.9 | v1.9 | 60.9% ± 2.3 | 68.5% ± 3.4 | 47.8% ± 1.1 | 384 / 560 | 2.0% ± 0.2 | 6.9% ± 0.1 | 338 | 0 | 4.84 / 88.1 |
| stelo.NeuroVortex 2.0 | v2.0 | 59.7% ± 3.0 | 67.0% ± 4.1 | 47.2% ± 1.1 | 375 / 560 | 2.1% ± 0.3 | 6.8% ± 0.1 | 287 | 0 | 4.77 / 92.6 |
| stelo.NeuroVortex 2.1 | live | 53.2% ± 3.1 | 55.9% ± 4.9 | 49.3% ± 1.1 | 313 / 560 | 2.1% ± 0.3 | 7.4% ± 0.1 | 311 | 0 | 2.18 / 73.1 |
| fnh.mega.DumDum 1.7 | v1.7 | 60.5% ± 2.6 | 84.5% ± 2.9 | 37.9% ± 2.3 | 473 / 560 | 12.6% ± 2.2 | 9.9% ± 0.8 | 169 | 0 | 2.42 / 58.0 |
| fnh.mega.DumDum 1.8 | v1.8 | 57.7% ± 2.6 | 77.5% ± 3.0 | 38.8% ± 3.3 | 434 / 560 | 8.9% ± 2.1 | 9.6% ± 1.0 | 166 | 0 | 2.85 / 71.5 |
| fnh.mega.DumDum 1.9 | live | 59.0% ± 4.8 | 77.7% ± 7.0 | 40.5% ± 2.7 | 435 / 560 | 8.0% ± 2.9 | 8.9% ± 0.7 | 156 | 0 | 2.72 / 69.0 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 16 | 1372 | 41.0% | 47.3% | 0.0% | 11.8% | 6527 |
| stelo.NeuroVortex 1.9 | 16 | 1356 | 40.6% | 47.9% | 0.0% | 11.5% | 6365 |
| stelo.NeuroVortex 2.0 | 16 | 1397 | 41.4% | 46.7% | 0.0% | 11.9% | 6407 |
| stelo.NeuroVortex 2.1 | 16 | 1751 | 44.1% | 42.8% | 0.0% | 13.1% | 6863 |
| fnh.mega.DumDum 1.7 | 16 | 1814 | 15.0% | 76.9% | 0.1% | 8.1% | 1220 |
| fnh.mega.DumDum 1.8 | 16 | 1914 | 20.6% | 69.6% | 0.1% | 9.7% | 1731 |
| fnh.mega.DumDum 1.9 | 16 | 1828 | 21.4% | 68.6% | 0.2% | 9.9% | 1883 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 16 | 16 | 0 | 0 | 0.63 | 0 | 0 | 0 |
| stelo.NeuroVortex 1.9 | 16 | 15 | 0 | 0 | 0.60 | 1 | 0 | 0 |
| stelo.NeuroVortex 2.0 | 16 | 13 | 0 | 0 | 0.51 | 3 | 3 | 0 |
| stelo.NeuroVortex 2.1 | 16 | 10 | 0 | 0 | 0.56 | 6 | 6 | 0 |
| fnh.mega.DumDum 1.7 | 16 | 13 | 0 | 0 | 0.30 | 3 | 3 | 0 |
| fnh.mega.DumDum 1.8 | 16 | 12 | 0 | 0 | 0.30 | 4 | 4 | 0 |
| fnh.mega.DumDum 1.9 | 16 | 12 | 0 | 0 | 0.28 | 4 | 4 | 0 |

91 of 112 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 312489 | 212 | 295893 | 288764 (92.4%) | 23725 (7.6%) | 7129 (2.4%) | 113103 | 1367 | 142 |
| stelo.NeuroVortex 1.9 | 304206 | 184 | 288306 | 281644 (92.6%) | 22562 (7.4%) | 6662 (2.3%) | 107245 | 1455 | 124 |
| stelo.NeuroVortex 2.0 | 306407 | 210 | 291433 | 284551 (92.9%) | 21856 (7.1%) | 6882 (2.4%) | 107518 | 1285 | 131 |
| stelo.NeuroVortex 2.1 | 329262 | 38 | 309090 | 303685 (92.2%) | 25577 (7.8%) | 5405 (1.7%) | 102153 | 1181 | 126 |
| fnh.mega.DumDum 1.7 | 42786 | 17 | 42450 | 26227 (61.3%) | 16559 (38.7%) | 16223 (38.2%) | 7440 | 806 | 50 |
| fnh.mega.DumDum 1.8 | 69238 | 28 | 68268 | 56275 (81.3%) | 12963 (18.7%) | 11993 (17.6%) | 10162 | 2664 | 43 |
| fnh.mega.DumDum 1.9 | 77086 | 20 | 75913 | 65510 (85.0%) | 11576 (15.0%) | 10403 (13.7%) | 11119 | 2684 | 49 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| stelo.NeuroVortex 1.8 | 686 | 40166 (5855.1%) | 0 |
| stelo.NeuroVortex 1.9 | 674 | 38664 (5736.5%) | 0 |
| stelo.NeuroVortex 2.0 | 671 | 38802 (5782.7%) | 0 |
| stelo.NeuroVortex 2.1 | 672 | 39879 (5934.4%) | 0 |
| fnh.mega.DumDum 1.7 | 33576 | 3972 (11.8%) | 28802 |
| fnh.mega.DumDum 1.8 | 38393 | 6711 (17.5%) | 35885 |
| fnh.mega.DumDum 1.9 | 36477 | 7666 (21.0%) | 33892 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 650 | 581 | 650 | 6377 | 16.2 / 18.5 | 0 | 12517 | 4435 |
| stelo.NeuroVortex 1.9 | 650 | 581 | 650 | 6212 | 17.0 / 18.6 | 0 | 12962 | 3542 |
| stelo.NeuroVortex 2.0 | 650 | 581 | 650 | 6247 | 16.7 / 18.7 | 0 | 12091 | 4276 |
| stelo.NeuroVortex 2.1 | 650 | 574 | 650 | 6699 | 20.9 / 21.4 | 0 | 8320 | 45 |
| fnh.mega.DumDum 1.7 | 650 | 477 | 416 | 1069 | 24.5 / 39.8 | 0 | 26341 | 87 |
| fnh.mega.DumDum 1.8 | 650 | 495 | 528 | 1579 | 24.1 / 38.1 | 0 | 22655 | 2 |
| fnh.mega.DumDum 1.9 | 650 | 490 | 506 | 1725 | 24.3 / 35.8 | 0 | 23605 | 79 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 7.0% | 351 | 230 | 1 | 528.3 | 37003 / 40166 (92%) | 0 | 0 |
| stelo.NeuroVortex 1.9 | 6.9% | 338 | 235 | 1 | 513.7 | 35563 / 38664 (92%) | 0 | 0 |
| stelo.NeuroVortex 2.0 | 6.8% | 287 | 224 | 1 | 516.8 | 35864 / 38802 (92%) | 0 | 0 |
| stelo.NeuroVortex 2.1 | 7.4% | 311 | 197 | 1 | 544.6 | 36537 / 39879 (92%) | 0 | 0 |
| fnh.mega.DumDum 1.7 | 9.9% | 169 | 214 | 1 | 75.3 | 2474 / 3972 (62%) | 0 | 0 |
| fnh.mega.DumDum 1.8 | 9.6% | 166 | 290 | 1 | 120.7 | 5511 / 6711 (82%) | 0 | 0 |
| fnh.mega.DumDum 1.9 | 8.9% | 156 | 225 | 1 | 133.6 | 6487 / 7666 (85%) | 0 | 0 |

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
| stelo.NeuroVortex 1.8 | stelo.NeuroVortex | 1 | 35 | 300 | 7.3% | 6.4% ± 0.8 | 2897.8% | 48.5% / 50.8% | 0.4% | 0 / 0 | T2/M? | 65% |
| stelo.NeuroVortex 1.9 | stelo.NeuroVortex | 1 | 35 | 300 | 6.9% | 5.9% ± 1.0 | 3022.2% | 49.7% / 49.1% | 0.3% | 0 / 0 | T2/M? | 60% |
| stelo.NeuroVortex 2.0 | stelo.NeuroVortex | 1 | 35 | 300 | 6.8% | 6.0% ± 0.9 | 2797.8% | 49.6% / 49.1% | 0.3% | 0 / 0 | T2/M? | 70% |
| stelo.NeuroVortex 2.1 | stelo.NeuroVortex | 1 | 35 | 300 | 7.8% | 6.5% ± 1.0 | 3604.4% | 48.4% / 51.1% | 0.0% | 0 / 0 | T2/M? | 53% |
| fnh.mega.DumDum 1.7 | fnh.mega.DumDum | 1 | 35 | 292 | 11.0% | 4.3% ± 0.9 | 15.3% | - / 23.4% | 6.4% | 0 / 0 | T1/M? | 59% |
| fnh.mega.DumDum 1.8 | fnh.mega.DumDum | 1 | 35 | 292 | 11.5% | 5.8% ± 0.8 | 19.8% | - / 23.7% | 6.0% | 0 / 0 | T2/M? | 57% |
| fnh.mega.DumDum 1.9 | fnh.mega.DumDum | 1 | 35 | 292 | 11.7% | 7.2% ± 1.1 | 12.5% | - / 18.9% | 4.4% | 0 / 0 | T3/M? | 38% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.

## First rounds against last rounds

Per battle, the first 5 rounds against the last 10, then the paired difference (last minus first) over battles with its 95% interval. Win rate is rounds won over rounds with an R record; damage share is bullet damage dealt over dealt plus taken. Positive means the robot does better late in the battle.

| Opponent | Build | Battles | Win rate, first 5 | Win rate, last 10 | Late minus early (pp) | Damage share, first 5 | Damage share, last 10 | Late minus early (pp) |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | hadur117.Hadur 3.27.1 | 16 | 70.0% ± 13.5 | 87.9% ± 5.3 | +17.9 ± 14.8 | 36.1% ± 2.1 | 37.1% ± 3.3 | +1.0 ± 3.5 |
| fnh.mega.DumDum 1.8 | hadur117.Hadur 3.27.1 | 16 | 86.3% ± 7.5 | 74.2% ± 8.9 | -12.0 ± 13.9 | 33.7% ± 3.7 | 39.2% ± 3.9 | +5.6 ± 4.8 |
| fnh.mega.DumDum 1.9 | hadur117.Hadur 3.27.1 | 16 | 87.5% ± 6.6 | 80.3% ± 10.4 | -7.2 ± 10.7 | 33.7% ± 5.5 | 42.3% ± 4.2 | +8.5 ± 6.8 |
| stelo.NeuroVortex 1.8 | hadur117.Hadur 3.27.1 | 16 | 52.5% ± 10.9 | 82.5% ± 5.7 | +30.0 ± 15.2 | 46.7% ± 3.1 | 46.7% ± 2.6 | -0.1 ± 4.1 |
| stelo.NeuroVortex 1.9 | hadur117.Hadur 3.27.1 | 16 | 56.3% ± 11.2 | 80.5% ± 6.6 | +24.2 ± 14.6 | 53.3% ± 4.4 | 46.8% ± 2.0 | -6.6 ± 5.0 |
| stelo.NeuroVortex 2.0 | hadur117.Hadur 3.27.1 | 16 | 58.8% ± 7.2 | 84.6% ± 7.2 | +25.8 ± 11.1 | 48.5% ± 3.9 | 47.8% ± 2.2 | -0.7 ± 5.1 |
| stelo.NeuroVortex 2.1 | hadur117.Hadur 3.27.1 | 16 | 56.3% ± 8.9 | 52.9% ± 9.8 | -3.3 ± 14.8 | 50.9% ± 5.3 | 48.0% ± 1.7 | -2.9 ± 5.5 |
