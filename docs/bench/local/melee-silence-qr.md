# Bench suite: melee-silence-8.txt

## Melee bench: F01

hadur117.Hadur 3.26qr against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 525 over 12 battles (43.8 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 88.0 | 145 / 420 | 2.08 | 18.3% | 65966 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 1.1 | 19.4% | 228 |
| hadur117.Hadur 3.26qr | 1.9 | 18.3% | 145 |
| sgp.JollyNinja 3.53 | 3.3 | 11.3% | 32 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.1 | 10.8% | 3 |
| mz.MicroGodMelee 1 | 5.3 | 9.9% | 3 |
| lorneswork.Predator 1.0 | 5.4 | 9.7% | 7 |
| adt.Ar2 1.0 | 6.9 | 7.7% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.7% | 0 |
| skm.butterfly 1.0 | 8.9 | 4.5% | 2 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.6 | 88.6 | 14 / 35 | 5288 |
| 2 | 2 | 68.4 | 87.6 | 10 / 35 | 5450 |
| 3 | 2 | 68.8 | 87.9 | 11 / 35 | 5686 |
| 4 | 2 | 68.9 | 89.8 | 15 / 35 | 5328 |
| 5 | 2 | 68.3 | 86.3 | 10 / 35 | 5653 |
| 6 | 2 | 69.8 | 90.2 | 15 / 35 | 5818 |
| 7 | 2 | 68.2 | 86.7 | 11 / 35 | 5584 |
| 8 | 2 | 68.3 | 87.6 | 9 / 35 | 5500 |
| 9 | 2 | 68.8 | 88.3 | 12 / 35 | 5679 |
| 10 | 2 | 68.1 | 88.6 | 13 / 35 | 5019 |
| 11 | 1 | 68.4 | 87.3 | 12 / 35 | 5684 |
| 12 | 2 | 68.7 | 87.3 | 13 / 35 | 5277 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 259 | 33% |
| sgp.JollyNinja 3.53 | 41 | 59% |
| simonton.nano.WeekendObsession_Melee 1.0 | 18 | 83% |
| mz.MicroGodMelee 1 | 11 | 82% |
| lorneswork.Predator 1.0 | 11 | 45% |
| adt.Ar2 1.0 | 5 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |
| skm.butterfly 1.0 | 1 | 0% |

Hadur died in 276 of 420 rounds, at a mean tick of 1606. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 188 | 68% | 281 |
| sgp.JollyNinja 3.53 | 32 | 12% | 48 |
| lorneswork.Predator 1.0 | 26 | 9% | 31 |
| simonton.nano.WeekendObsession_Melee 1.0 | 17 | 6% | 27 |
| mz.MicroGodMelee 1 | 7 | 3% | 19 |
| adt.Ar2 1.0 | 3 | 1% | 7 |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 1% | 6 |
| skm.butterfly 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 398 rounds): 271127 melee ticks, 379084 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (398 rounds): longest scan gap while four or more were alive 81 ticks (398 rounds over 8); rounds whose longest gap at any count was over 8: 398; robots dropped as dead without a death event: 0.

Targeting waves (398 rounds): 85540 sent, 75724 reached their opponent, 14328 virtual hits (18.9% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26qr against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 268 over 12 battles (22.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 86.1 | 53 / 420 | 2.25 | 17.8% | 69978 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 23.0% | 340 |
| hadur117.Hadur 3.26qr | 2.0 | 17.8% | 53 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.4% | 15 |
| TNT.TNT 0.99.1 | 4.2 | 10.7% | 8 |
| josago.Jorgito 0.16 | 4.9 | 9.2% | 4 |
| css.Delitioner 0.11 | 6.1 | 7.1% | 0 |
| tj.zombie1n 1.0.1 | 7.1 | 6.2% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.4% | 0 |
| spin.Bugstard 0.012b | 9.2 | 3.9% | 0 |
| sp.Nanos.Ember 1.1 | 9.8 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.5 | 87.6 | 4 / 35 | 6060 |
| 2 | 2 | 69.2 | 87.6 | 5 / 35 | 6079 |
| 3 | 2 | 67.3 | 81.3 | 2 / 35 | 5610 |
| 4 | 2 | 69.6 | 87.0 | 7 / 35 | 6254 |
| 5 | 2 | 68.9 | 84.8 | 5 / 35 | 6220 |
| 6 | 2 | 68.4 | 87.6 | 3 / 35 | 5669 |
| 7 | 2 | 69.0 | 87.6 | 7 / 35 | 5739 |
| 8 | 2 | 68.5 | 87.6 | 4 / 35 | 5289 |
| 9 | 2 | 69.3 | 87.9 | 6 / 35 | 5702 |
| 10 | 2 | 68.6 | 85.7 | 5 / 35 | 5775 |
| 11 | 2 | 68.4 | 86.0 | 3 / 35 | 5809 |
| 12 | 2 | 67.5 | 82.2 | 2 / 35 | 5772 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 268 | 7% |
| apc.LeeroyJenkins2 1.0 | 27 | 67% |
| TNT.TNT 0.99.1 | 17 | 65% |
| josago.Jorgito 0.16 | 5 | 80% |
| rampancy.Durandal 2.1d | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 367 of 420 rounds, at a mean tick of 1528. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 285 | 78% | 306 |
| apc.LeeroyJenkins2 1.0 | 38 | 10% | 55 |
| TNT.TNT 0.99.1 | 19 | 5% | 29 |
| josago.Jorgito 0.16 | 17 | 5% | 19 |
| css.Delitioner 0.11 | 4 | 1% | 5 |
| tj.zombie1n 1.0.1 | 2 | 1% | 2 |
| rampancy.Durandal 2.1d | 1 | 0% | 3 |
| sp.Nanos.Ember 1.1 | 1 | 0% | 1 |

Posture (Hadur's M records, 398 rounds): 371476 melee ticks, 236616 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 91 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (398 rounds): longest scan gap while four or more were alive 91 ticks (398 rounds over 8); rounds whose longest gap at any count was over 8: 398; robots dropped as dead without a death event: 0.

Targeting waves (398 rounds): 111502 sent, 101665 reached their opponent, 14448 virtual hits (14.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26qr against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 365 over 12 battles (30.4 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.9 | 79.4 | 64 / 420 | 2.85 | 15.6% | 51005 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.3 | 18.0% | 203 |
| justin.DemonicRage 3.4 | 2.1 | 16.5% | 109 |
| hadur117.Hadur 3.26qr | 2.6 | 15.6% | 64 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 32 |
| ms.Ares 0.19 | 5.4 | 9.2% | 2 |
| axeBots.HataMoto 3.09 | 5.6 | 8.9% | 10 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.2% | 0 |
| GarmBox.Oranges 1.0 | 9.2 | 4.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.5 | 75.2 | 5 / 35 | 4045 |
| 2 | 3 | 65.0 | 78.4 | 5 / 35 | 4306 |
| 3 | 3 | 62.4 | 72.4 | 2 / 35 | 4014 |
| 4 | 3 | 64.8 | 78.1 | 5 / 35 | 4115 |
| 5 | 2 | 66.3 | 83.8 | 7 / 35 | 4409 |
| 6 | 2 | 66.0 | 81.9 | 7 / 35 | 4416 |
| 7 | 3 | 65.6 | 81.9 | 5 / 35 | 4550 |
| 8 | 2 | 65.9 | 81.6 | 7 / 35 | 4485 |
| 9 | 2 | 65.0 | 81.3 | 5 / 35 | 4307 |
| 10 | 3 | 64.7 | 78.7 | 5 / 35 | 4156 |
| 11 | 2 | 64.9 | 80.0 | 5 / 35 | 4117 |
| 12 | 3 | 65.0 | 79.4 | 6 / 35 | 4085 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 82 | 13% |
| justin.DemonicRage 3.4 | 81 | 42% |
| wompi.Numbat 2.1 | 34 | 35% |
| axeBots.HataMoto 3.09 | 9 | 56% |
| ms.Ares 0.19 | 2 | 50% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |

Hadur died in 356 of 420 rounds, at a mean tick of 1045. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 131 | 37% | 149 |
| justin.DemonicRage 3.4 | 115 | 32% | 139 |
| wompi.Numbat 2.1 | 63 | 18% | 72 |
| axeBots.HataMoto 3.09 | 27 | 8% | 35 |
| ms.Ares 0.19 | 16 | 4% | 18 |
| supersample.SuperBoxBot 1.0 | 3 | 1% | 3 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 0% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 403 rounds): 304405 melee ticks, 132127 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (403 rounds): longest scan gap while four or more were alive 49 ticks (403 rounds over 8); rounds whose longest gap at any count was over 8: 403; robots dropped as dead without a death event: 0.

Targeting waves (403 rounds): 92140 sent, 82042 reached their opponent, 13325 virtual hits (16.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26qr against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 361 over 12 battles (30.1 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.0 | 77.6 | 94 / 420 | 3.01 | 15.5% | 45390 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.2 | 17.6% | 209 |
| hadur117.Hadur 3.26qr | 1.9 | 15.5% | 94 |
| kc.micro.Figment 1.0 | 2.9 | 14.6% | 65 |
| yagami.Tidus 0.11 | 4.6 | 10.5% | 5 |
| pedersen.Grishnakh 1.0 | 4.9 | 10.0% | 22 |
| mc2.enemy.Original 0.9 | 5.6 | 9.3% | 23 |
| dft.Calliope 5.6 | 6.9 | 7.7% | 3 |
| step.nanoPri 1.0 | 8.4 | 5.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.9 | 5.0% | 0 |
| rdm.Dueler 0.4x | 9.7 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.9 | 76.5 | 6 / 35 | 3877 |
| 2 | 2 | 61.1 | 71.4 | 6 / 35 | 3437 |
| 3 | 2 | 64.3 | 76.8 | 10 / 35 | 3764 |
| 4 | 2 | 65.0 | 81.3 | 9 / 35 | 3856 |
| 5 | 2 | 64.5 | 79.0 | 6 / 35 | 3756 |
| 6 | 3 | 60.4 | 68.6 | 3 / 35 | 3344 |
| 7 | 2 | 63.9 | 78.4 | 7 / 35 | 3459 |
| 8 | 1 | 66.7 | 85.4 | 12 / 35 | 4022 |
| 9 | 2 | 64.2 | 76.8 | 9 / 35 | 3863 |
| 10 | 2 | 65.9 | 80.3 | 10 / 35 | 4408 |
| 11 | 1 | 65.9 | 81.6 | 10 / 35 | 4093 |
| 12 | 2 | 62.6 | 75.2 | 6 / 35 | 3511 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 124 | 18% |
| kc.micro.Figment 1.0 | 68 | 62% |
| mc2.enemy.Original 0.9 | 17 | 41% |
| pedersen.Grishnakh 1.0 | 16 | 50% |
| yagami.Tidus 0.11 | 12 | 75% |
| dft.Calliope 5.6 | 7 | 86% |

Hadur died in 327 of 420 rounds, at a mean tick of 1077. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 139 | 43% | 160 |
| kc.micro.Figment 1.0 | 52 | 16% | 97 |
| mc2.enemy.Original 0.9 | 46 | 14% | 53 |
| yagami.Tidus 0.11 | 33 | 10% | 39 |
| pedersen.Grishnakh 1.0 | 23 | 7% | 27 |
| dft.Calliope 5.6 | 15 | 5% | 24 |
| robar.nano.Assertive_Melee 0.2 | 15 | 5% | 15 |
| step.nanoPri 1.0 | 4 | 1% | 5 |

Posture (Hadur's M records, 402 rounds): 292096 melee ticks, 163321 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (402 rounds): longest scan gap while four or more were alive 48 ticks (402 rounds over 8); rounds whose longest gap at any count was over 8: 402; robots dropped as dead without a death event: 0.

Targeting waves (402 rounds): 93897 sent, 84373 reached their opponent, 11646 virtual hits (13.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26qr against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 490 over 12 battles (40.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.0 | 82.5 | 126 / 420 | 2.57 | 16.4% | 53572 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26qr | 1.8 | 16.4% | 126 |
| mn.Combat 3.25.0 | 2.0 | 16.2% | 155 |
| ags.Glacier 0.2.11 | 2.3 | 16.1% | 81 |
| shinh.Entangled 0.3 | 4.4 | 11.9% | 40 |
| gh.micro.Gruweltje 0.7 | 4.6 | 11.8% | 15 |
| apc.Colossus2 0.17 | 6.0 | 8.2% | 2 |
| stelo.Wang 1.0 | 7.0 | 6.8% | 1 |
| ayk.WallHugger 1.0 | 8.3 | 4.8% | 0 |
| maribo.FollowFire 1 | 8.7 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 88.3 | 11 / 35 | 4433 |
| 2 | 3 | 65.4 | 80.0 | 8 / 35 | 4444 |
| 3 | 2 | 65.8 | 83.2 | 8 / 35 | 4288 |
| 4 | 1 | 65.8 | 82.9 | 13 / 35 | 4220 |
| 5 | 2 | 67.7 | 86.3 | 12 / 35 | 4653 |
| 6 | 2 | 65.1 | 81.0 | 9 / 35 | 4144 |
| 7 | 1 | 67.0 | 84.8 | 13 / 35 | 4725 |
| 8 | 1 | 65.5 | 80.3 | 12 / 35 | 4527 |
| 9 | 1 | 66.6 | 81.9 | 11 / 35 | 4927 |
| 10 | 3 | 64.3 | 78.4 | 5 / 35 | 4532 |
| 11 | 2 | 65.6 | 80.6 | 10 / 35 | 4501 |
| 12 | 2 | 65.9 | 82.5 | 14 / 35 | 4178 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 111 | 32% |
| ags.Glacier 0.2.11 | 92 | 60% |
| shinh.Entangled 0.3 | 35 | 60% |
| gh.micro.Gruweltje 0.7 | 12 | 83% |
| stelo.Wang 1.0 | 5 | 100% |
| apc.Colossus2 0.17 | 2 | 0% |

Hadur died in 294 of 420 rounds, at a mean tick of 952. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 118 | 40% | 159 |
| ags.Glacier 0.2.11 | 88 | 30% | 135 |
| shinh.Entangled 0.3 | 34 | 12% | 55 |
| gh.micro.Gruweltje 0.7 | 30 | 10% | 41 |
| maribo.FollowFire 1 | 9 | 3% | 9 |
| apc.Colossus2 0.17 | 6 | 2% | 8 |
| stelo.Wang 1.0 | 5 | 2% | 9 |
| ayk.WallHugger 1.0 | 2 | 1% | 2 |
| sample.Tracker 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 402 rounds): 286984 melee ticks, 123602 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 113 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (402 rounds): longest scan gap while four or more were alive 113 ticks (402 rounds over 8); rounds whose longest gap at any count was over 8: 402; robots dropped as dead without a death event: 0.

Targeting waves (402 rounds): 82179 sent, 72009 reached their opponent, 11015 virtual hits (15.3% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26qr against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 410 over 12 battles (34.2 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.4 | 80.9 | 130 / 420 | 2.72 | 16.4% | 47453 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 17.7% | 180 |
| hadur117.Hadur 3.26qr | 1.8 | 16.4% | 130 |
| gh.mini.Griezel 0.2 | 3.1 | 13.2% | 77 |
| d414.nano.Quantum 1.0.0 | 4.3 | 11.6% | 13 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.7% | 12 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.7% | 5 |
| timmit.nano.TimDog 0.33 | 7.3 | 6.7% | 3 |
| fm.mammillarias 1.3 | 8.2 | 5.5% | 0 |
| tlp.ThreeLeggedPig 1 | 9.3 | 4.7% | 3 |
| Gecko.ultimateGeckoBot 1.0 | 9.3 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 86.3 | 16 / 35 | 4108 |
| 2 | 2 | 63.6 | 75.2 | 8 / 35 | 3803 |
| 3 | 2 | 65.4 | 80.0 | 11 / 35 | 3955 |
| 4 | 2 | 63.4 | 76.2 | 7 / 35 | 3616 |
| 5 | 2 | 67.4 | 84.1 | 11 / 35 | 4427 |
| 6 | 1 | 67.2 | 86.3 | 14 / 35 | 4190 |
| 7 | 2 | 63.9 | 76.8 | 8 / 35 | 3871 |
| 8 | 2 | 65.3 | 80.0 | 12 / 35 | 3844 |
| 9 | 2 | 64.9 | 78.4 | 11 / 35 | 3802 |
| 10 | 1 | 66.0 | 82.9 | 12 / 35 | 4031 |
| 11 | 2 | 65.5 | 81.9 | 12 / 35 | 3933 |
| 12 | 2 | 65.4 | 82.2 | 8 / 35 | 3873 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 114 | 41% |
| gh.mini.Griezel 0.2 | 70 | 50% |
| d414.nano.Quantum 1.0.0 | 27 | 89% |
| spinnercat.micro.Tyger 0.1 | 18 | 83% |
| timmit.nano.TimDog 0.33 | 5 | 60% |
| gh.nano.Grofvuil 0.2 | 4 | 100% |
| tlp.ThreeLeggedPig 1 | 2 | 0% |
| fm.mammillarias 1.3 | 1 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |

Hadur died in 294 of 420 rounds, at a mean tick of 985. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 127 | 43% | 174 |
| gh.mini.Griezel 0.2 | 75 | 26% | 118 |
| d414.nano.Quantum 1.0.0 | 31 | 11% | 49 |
| spinnercat.micro.Tyger 0.1 | 23 | 8% | 34 |
| gh.nano.Grofvuil 0.2 | 15 | 5% | 23 |
| timmit.nano.TimDog 0.33 | 9 | 3% | 11 |
| fm.mammillarias 1.3 | 6 | 2% | 7 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 1% | 4 |
| tlp.ThreeLeggedPig 1 | 2 | 1% | 0 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 400 rounds): 304914 melee ticks, 113913 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (400 rounds): longest scan gap while four or more were alive 65 ticks (400 rounds over 8); rounds whose longest gap at any count was over 8: 400; robots dropped as dead without a death event: 0.

Targeting waves (400 rounds): 95300 sent, 85403 reached their opponent, 13221 virtual hits (15.5% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26qr against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 347 over 12 battles (28.9 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 82.8 | 82 / 420 | 2.55 | 16.2% | 47643 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 19.5% | 276 |
| hadur117.Hadur 3.26qr | 2.0 | 16.2% | 82 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.8 | 12.2% | 20 |
| gh.mini.Gruwel 0.9 | 3.8 | 12.5% | 34 |
| rz.HawkOnFire 0.1 | 4.4 | 11.5% | 6 |
| wit.Chuliath 1.0 | 6.4 | 6.8% | 3 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.3 | 6.1% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.9 | 5.6% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.8% | 0 |
| stelo.MyAgileRobot 0.2 | 9.3 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.9 | 82.5 | 5 / 35 | 4122 |
| 2 | 2 | 64.9 | 81.9 | 6 / 35 | 3739 |
| 3 | 2 | 66.3 | 86.0 | 8 / 35 | 3906 |
| 4 | 2 | 65.1 | 79.7 | 9 / 35 | 4042 |
| 5 | 2 | 65.0 | 80.0 | 7 / 35 | 3875 |
| 6 | 2 | 65.1 | 80.6 | 3 / 35 | 4229 |
| 7 | 2 | 65.0 | 83.8 | 4 / 35 | 3754 |
| 8 | 2 | 67.2 | 84.4 | 10 / 35 | 4271 |
| 9 | 2 | 65.5 | 82.9 | 8 / 35 | 3939 |
| 10 | 2 | 63.6 | 78.1 | 6 / 35 | 3664 |
| 11 | 2 | 66.4 | 87.0 | 8 / 35 | 3912 |
| 12 | 2 | 66.8 | 86.0 | 8 / 35 | 4190 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 193 | 17% |
| gh.mini.Gruwel 0.9 | 37 | 54% |
| dmh.robocode.robot.BlackDeath 9.2 | 28 | 61% |
| rz.HawkOnFire 0.1 | 16 | 81% |
| wit.Chuliath 1.0 | 2 | 0% |

Hadur died in 339 of 420 rounds, at a mean tick of 1214. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 199 | 59% | 232 |
| dmh.robocode.robot.BlackDeath 9.2 | 46 | 14% | 62 |
| gh.mini.Gruwel 0.9 | 43 | 13% | 69 |
| rz.HawkOnFire 0.1 | 31 | 9% | 36 |
| wit.Chuliath 1.0 | 9 | 3% | 9 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6 | 2% | 6 |
| stelo.MyAgileRobot 0.2 | 2 | 1% | 2 |
| dans.Cinnamon 1.2 | 2 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 400 rounds): 284323 melee ticks, 207038 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (400 rounds): longest scan gap while four or more were alive 39 ticks (400 rounds over 8); rounds whose longest gap at any count was over 8: 400; robots dropped as dead without a death event: 0.

Targeting waves (400 rounds): 86568 sent, 76762 reached their opponent, 11369 virtual hits (14.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26qr against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 354 over 12 battles (29.5 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 83.2 | 105 / 420 | 2.51 | 17.0% | 54121 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.0% | 252 |
| hadur117.Hadur 3.26qr | 2.0 | 17.0% | 105 |
| brainfade.melee.Dusk 0.44 | 3.6 | 12.5% | 41 |
| dummy.micro.Sparrow 2.5 | 3.8 | 11.7% | 12 |
| wcsv.melee.EngineerMelee 0.1 | 4.8 | 10.8% | 6 |
| Krabb.akim2.Akim2 1.1b | 6.1 | 9.2% | 6 |
| mz.NanoGod 2.02 | 7.1 | 7.8% | 1 |
| jab.DiamondStealer 5 | 7.7 | 7.1% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.6% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.3 | 83.5 | 5 / 35 | 4664 |
| 2 | 2 | 68.9 | 88.6 | 11 / 35 | 4526 |
| 3 | 2 | 68.5 | 85.7 | 9 / 35 | 4662 |
| 4 | 2 | 67.3 | 82.9 | 6 / 35 | 4363 |
| 5 | 2 | 65.3 | 74.3 | 7 / 35 | 4369 |
| 6 | 2 | 67.4 | 80.6 | 8 / 35 | 4667 |
| 7 | 2 | 67.5 | 83.5 | 11 / 35 | 4300 |
| 8 | 2 | 66.7 | 80.3 | 7 / 35 | 4342 |
| 9 | 2 | 69.5 | 86.3 | 10 / 35 | 5059 |
| 10 | 2 | 67.8 | 85.1 | 10 / 35 | 4524 |
| 11 | 2 | 68.8 | 86.0 | 15 / 35 | 4635 |
| 12 | 2 | 66.5 | 81.6 | 6 / 35 | 4010 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 181 | 28% |
| brainfade.melee.Dusk 0.44 | 46 | 61% |
| dummy.micro.Sparrow 2.5 | 20 | 70% |
| wcsv.melee.EngineerMelee 0.1 | 11 | 82% |
| Krabb.akim2.Akim2 1.1b | 7 | 43% |

Hadur died in 317 of 420 rounds, at a mean tick of 1192. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 187 | 59% | 237 |
| brainfade.melee.Dusk 0.44 | 46 | 15% | 73 |
| dummy.micro.Sparrow 2.5 | 33 | 10% | 46 |
| wcsv.melee.EngineerMelee 0.1 | 21 | 7% | 32 |
| mz.NanoGod 2.02 | 13 | 4% | 13 |
| Krabb.akim2.Akim2 1.1b | 11 | 3% | 15 |
| jab.DiamondStealer 5 | 4 | 1% | 4 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 403 rounds): 308762 melee ticks, 186107 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (403 rounds): longest scan gap while four or more were alive 64 ticks (403 rounds over 8); rounds whose longest gap at any count was over 8: 403; robots dropped as dead without a death event: 0.

Targeting waves (403 rounds): 95375 sent, 85325 reached their opponent, 13272 virtual hits (15.6% of those reached).

