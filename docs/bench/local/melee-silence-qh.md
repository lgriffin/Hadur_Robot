# Bench suite: melee-silence-8.txt

## Melee bench: F01

hadur117.Hadur 3.26qh against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 495 over 12 battles (41.3 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 87.8 | 169 / 420 | 2.10 | 18.4% | 65876 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 1.4 | 18.6% | 196 |
| hadur117.Hadur 3.26qh | 1.6 | 18.4% | 169 |
| sgp.JollyNinja 3.53 | 3.3 | 11.5% | 28 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.7 | 10.6% | 8 |
| lorneswork.Predator 1.0 | 4.9 | 10.3% | 9 |
| mz.MicroGodMelee 1 | 5.4 | 9.7% | 8 |
| adt.Ar2 1.0 | 6.8 | 7.9% | 2 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 5.5% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.6% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.3 | 88.6 | 13 / 35 | 5458 |
| 2 | 2 | 68.4 | 89.8 | 15 / 35 | 5057 |
| 3 | 2 | 67.2 | 85.7 | 13 / 35 | 4863 |
| 4 | 1 | 69.3 | 91.1 | 17 / 35 | 5477 |
| 5 | 1 | 68.8 | 87.9 | 15 / 35 | 5586 |
| 6 | 1 | 68.4 | 85.7 | 18 / 35 | 5333 |
| 7 | 2 | 69.4 | 88.9 | 13 / 35 | 5571 |
| 8 | 1 | 68.3 | 85.1 | 14 / 35 | 5783 |
| 9 | 2 | 68.6 | 86.7 | 10 / 35 | 5784 |
| 10 | 1 | 69.1 | 89.5 | 18 / 35 | 5441 |
| 11 | 2 | 69.7 | 88.6 | 11 / 35 | 6323 |
| 12 | 2 | 67.7 | 86.0 | 12 / 35 | 5200 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 244 | 40% |
| sgp.JollyNinja 3.53 | 45 | 64% |
| simonton.nano.WeekendObsession_Melee 1.0 | 19 | 89% |
| lorneswork.Predator 1.0 | 15 | 60% |
| mz.MicroGodMelee 1 | 13 | 77% |
| adt.Ar2 1.0 | 5 | 100% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 251 of 420 rounds, at a mean tick of 1502. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 163 | 65% | 275 |
| sgp.JollyNinja 3.53 | 30 | 12% | 47 |
| lorneswork.Predator 1.0 | 19 | 8% | 29 |
| simonton.nano.WeekendObsession_Melee 1.0 | 16 | 6% | 33 |
| mz.MicroGodMelee 1 | 14 | 6% | 23 |
| adt.Ar2 1.0 | 8 | 3% | 9 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 0% | 4 |

Posture (Hadur's M records, 399 rounds): 268641 melee ticks, 338848 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (399 rounds): longest scan gap while four or more were alive 67 ticks (399 rounds over 8); rounds whose longest gap at any count was over 8: 399; robots dropped as dead without a death event: 0.

Targeting waves (399 rounds): 85449 sent, 75571 reached their opponent, 14498 virtual hits (19.2% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26qh against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 12 battles (22.8 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 86.7 | 71 / 420 | 2.20 | 18.2% | 71269 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.4% | 321 |
| hadur117.Hadur 3.26qh | 2.0 | 18.2% | 71 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.7% | 15 |
| TNT.TNT 0.99.1 | 4.1 | 10.6% | 10 |
| josago.Jorgito 0.16 | 5.0 | 8.8% | 2 |
| css.Delitioner 0.11 | 6.0 | 7.3% | 1 |
| rampancy.Durandal 2.1d | 7.4 | 5.9% | 0 |
| tj.zombie1n 1.0.1 | 7.5 | 6.0% | 0 |
| spin.Bugstard 0.012b | 9.3 | 3.8% | 0 |
| sp.Nanos.Ember 1.1 | 9.8 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.1 | 85.4 | 5 / 35 | 6281 |
| 2 | 2 | 68.5 | 85.7 | 2 / 35 | 6060 |
| 3 | 2 | 67.8 | 84.4 | 5 / 35 | 5217 |
| 4 | 2 | 69.9 | 89.8 | 9 / 35 | 5946 |
| 5 | 2 | 69.4 | 89.2 | 4 / 35 | 5873 |
| 6 | 2 | 69.6 | 86.7 | 7 / 35 | 6182 |
| 7 | 2 | 68.5 | 86.3 | 8 / 35 | 5445 |
| 8 | 2 | 70.1 | 89.5 | 7 / 35 | 6275 |
| 9 | 2 | 68.6 | 83.5 | 8 / 35 | 5761 |
| 10 | 2 | 69.9 | 88.9 | 8 / 35 | 6019 |
| 11 | 2 | 68.6 | 84.4 | 5 / 35 | 6026 |
| 12 | 2 | 69.2 | 86.0 | 3 / 35 | 6184 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 267 | 10% |
| apc.LeeroyJenkins2 1.0 | 35 | 69% |
| TNT.TNT 0.99.1 | 24 | 67% |
| josago.Jorgito 0.16 | 3 | 33% |
| css.Delitioner 0.11 | 2 | 100% |

Hadur died in 350 of 420 rounds, at a mean tick of 1773. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 269 | 77% | 299 |
| apc.LeeroyJenkins2 1.0 | 34 | 10% | 55 |
| TNT.TNT 0.99.1 | 24 | 7% | 39 |
| josago.Jorgito 0.16 | 15 | 4% | 16 |
| css.Delitioner 0.11 | 3 | 1% | 5 |
| tj.zombie1n 1.0.1 | 3 | 1% | 3 |
| rampancy.Durandal 2.1d | 2 | 1% | 3 |

Posture (Hadur's M records, 400 rounds): 371540 melee ticks, 338147 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (400 rounds): longest scan gap while four or more were alive 48 ticks (400 rounds over 8); rounds whose longest gap at any count was over 8: 400; robots dropped as dead without a death event: 0.

Targeting waves (400 rounds): 112381 sent, 102650 reached their opponent, 14543 virtual hits (14.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26qh against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 392 over 12 battles (32.7 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.1 | 79.1 | 70 / 420 | 2.88 | 15.7% | 51146 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.3 | 18.0% | 202 |
| justin.DemonicRage 3.4 | 2.0 | 16.8% | 105 |
| hadur117.Hadur 3.26qh | 2.8 | 15.7% | 70 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 27 |
| ms.Ares 0.19 | 5.5 | 9.0% | 2 |
| axeBots.HataMoto 3.09 | 5.5 | 9.3% | 14 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.5% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.7 | 5.2% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.7 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.5 | 74.9 | 5 / 35 | 4174 |
| 2 | 1 | 68.2 | 85.7 | 14 / 35 | 4791 |
| 3 | 3 | 63.1 | 73.0 | 4 / 35 | 3933 |
| 4 | 3 | 63.3 | 76.8 | 3 / 35 | 3755 |
| 5 | 3 | 64.5 | 76.8 | 5 / 35 | 4121 |
| 6 | 3 | 66.0 | 82.9 | 6 / 35 | 4335 |
| 7 | 3 | 65.5 | 81.3 | 4 / 35 | 4250 |
| 8 | 3 | 65.2 | 78.7 | 5 / 35 | 4346 |
| 9 | 3 | 65.3 | 81.0 | 6 / 35 | 4230 |
| 10 | 2 | 66.4 | 80.3 | 9 / 35 | 4692 |
| 11 | 3 | 65.8 | 80.3 | 6 / 35 | 4643 |
| 12 | 3 | 64.1 | 77.8 | 3 / 35 | 3876 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 85 | 34% |
| cb.fire.Firestarter 2.0f | 70 | 19% |
| wompi.Numbat 2.1 | 37 | 49% |
| axeBots.HataMoto 3.09 | 7 | 57% |
| ms.Ares 0.19 | 6 | 100% |

Hadur died in 350 of 420 rounds, at a mean tick of 949. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 129 | 37% | 153 |
| cb.fire.Firestarter 2.0f | 115 | 33% | 134 |
| wompi.Numbat 2.1 | 80 | 23% | 95 |
| axeBots.HataMoto 3.09 | 10 | 3% | 16 |
| ms.Ares 0.19 | 9 | 3% | 14 |
| supersample.SuperBoxBot 1.0 | 4 | 1% | 4 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 2 |
| GarmBox.Oranges 1.0 | 1 | 0% | 2 |

Posture (Hadur's M records, 400 rounds): 303059 melee ticks, 97377 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (400 rounds): longest scan gap while four or more were alive 49 ticks (400 rounds over 8); rounds whose longest gap at any count was over 8: 400; robots dropped as dead without a death event: 0.

Targeting waves (400 rounds): 91363 sent, 81303 reached their opponent, 12799 virtual hits (15.7% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26qh against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 373 over 12 battles (31.1 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.0 | 77.4 | 107 / 420 | 3.03 | 15.5% | 44440 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.1 | 17.4% | 187 |
| hadur117.Hadur 3.26qh | 2.3 | 15.5% | 107 |
| kc.micro.Figment 1.0 | 2.7 | 14.6% | 71 |
| yagami.Tidus 0.11 | 4.3 | 11.1% | 6 |
| pedersen.Grishnakh 1.0 | 5.1 | 10.2% | 24 |
| mc2.enemy.Original 0.9 | 5.9 | 9.0% | 23 |
| dft.Calliope 5.6 | 6.8 | 7.3% | 3 |
| step.nanoPri 1.0 | 8.1 | 5.8% | 0 |
| rdm.Dueler 0.4x | 9.4 | 4.5% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.1 | 81.6 | 14 / 35 | 4068 |
| 2 | 2 | 65.1 | 79.0 | 10 / 35 | 3914 |
| 3 | 3 | 62.1 | 73.0 | 4 / 35 | 3641 |
| 4 | 3 | 62.5 | 73.3 | 11 / 35 | 3357 |
| 5 | 2 | 65.5 | 81.0 | 10 / 35 | 4092 |
| 6 | 3 | 61.2 | 72.4 | 6 / 35 | 3079 |
| 7 | 3 | 61.9 | 70.2 | 8 / 35 | 3569 |
| 8 | 2 | 64.2 | 79.0 | 8 / 35 | 3634 |
| 9 | 2 | 64.2 | 79.4 | 6 / 35 | 3740 |
| 10 | 2 | 64.3 | 77.1 | 11 / 35 | 3503 |
| 11 | 2 | 66.7 | 83.2 | 13 / 35 | 4052 |
| 12 | 2 | 64.1 | 79.7 | 6 / 35 | 3791 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 110 | 31% |
| kc.micro.Figment 1.0 | 60 | 57% |
| yagami.Tidus 0.11 | 19 | 84% |
| pedersen.Grishnakh 1.0 | 19 | 42% |
| mc2.enemy.Original 0.9 | 18 | 44% |
| dft.Calliope 5.6 | 6 | 83% |
| step.nanoPri 1.0 | 2 | 100% |

Hadur died in 313 of 420 rounds, at a mean tick of 1001. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 127 | 41% | 165 |
| kc.micro.Figment 1.0 | 54 | 17% | 87 |
| mc2.enemy.Original 0.9 | 44 | 14% | 53 |
| yagami.Tidus 0.11 | 34 | 11% | 47 |
| pedersen.Grishnakh 1.0 | 21 | 7% | 26 |
| dft.Calliope 5.6 | 13 | 4% | 20 |
| robar.nano.Assertive_Melee 0.2 | 13 | 4% | 13 |
| step.nanoPri 1.0 | 5 | 2% | 6 |
| rdm.Dueler 0.4x | 2 | 1% | 3 |

Posture (Hadur's M records, 401 rounds): 292132 melee ticks, 135478 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (401 rounds): longest scan gap while four or more were alive 48 ticks (401 rounds over 8); rounds whose longest gap at any count was over 8: 401; robots dropped as dead without a death event: 0.

Targeting waves (401 rounds): 93936 sent, 84591 reached their opponent, 11847 virtual hits (14.0% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26qh against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 439 over 12 battles (36.6 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 81.7 | 121 / 420 | 2.65 | 16.1% | 51345 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| ags.Glacier 0.2.11 | 1.8 | 16.9% | 96 |
| mn.Combat 3.25.0 | 2.0 | 16.1% | 160 |
| hadur117.Hadur 3.26qh | 2.3 | 16.1% | 121 |
| shinh.Entangled 0.3 | 4.2 | 11.9% | 26 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.5% | 16 |
| apc.Colossus2 0.17 | 6.1 | 7.9% | 0 |
| stelo.Wang 1.0 | 7.0 | 6.8% | 1 |
| maribo.FollowFire 1 | 8.4 | 4.9% | 0 |
| ayk.WallHugger 1.0 | 8.5 | 4.8% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 80.0 | 13 / 35 | 4256 |
| 2 | 3 | 64.1 | 77.5 | 11 / 35 | 3943 |
| 3 | 1 | 67.4 | 86.7 | 12 / 35 | 4612 |
| 4 | 3 | 65.1 | 80.6 | 10 / 35 | 4218 |
| 5 | 2 | 66.5 | 85.1 | 12 / 35 | 4174 |
| 6 | 3 | 64.3 | 78.7 | 7 / 35 | 4276 |
| 7 | 3 | 63.8 | 77.8 | 5 / 35 | 3976 |
| 8 | 3 | 64.9 | 81.0 | 11 / 35 | 3889 |
| 9 | 2 | 64.3 | 78.4 | 9 / 35 | 4137 |
| 10 | 2 | 67.3 | 83.5 | 10 / 35 | 5031 |
| 11 | 2 | 65.9 | 85.4 | 8 / 35 | 4195 |
| 12 | 1 | 67.2 | 85.7 | 13 / 35 | 4638 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 110 | 57% |
| mn.Combat 3.25.0 | 93 | 32% |
| shinh.Entangled 0.3 | 27 | 63% |
| gh.micro.Gruweltje 0.7 | 14 | 57% |
| stelo.Wang 1.0 | 2 | 50% |
| ayk.WallHugger 1.0 | 1 | 100% |
| apc.Colossus2 0.17 | 1 | 100% |

Hadur died in 299 of 420 rounds, at a mean tick of 951. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 112 | 37% | 145 |
| ags.Glacier 0.2.11 | 98 | 33% | 158 |
| shinh.Entangled 0.3 | 44 | 15% | 60 |
| gh.micro.Gruweltje 0.7 | 23 | 8% | 34 |
| stelo.Wang 1.0 | 9 | 3% | 10 |
| maribo.FollowFire 1 | 7 | 2% | 7 |
| apc.Colossus2 0.17 | 4 | 1% | 4 |
| ayk.WallHugger 1.0 | 1 | 0% | 1 |
| sample.Tracker 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 404 rounds): 292711 melee ticks, 120067 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (404 rounds): longest scan gap while four or more were alive 80 ticks (404 rounds over 8); rounds whose longest gap at any count was over 8: 404; robots dropped as dead without a death event: 0.

Targeting waves (404 rounds): 83246 sent, 72842 reached their opponent, 10987 virtual hits (15.1% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26qh against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 446 over 12 battles (37.2 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 81.3 | 132 / 420 | 2.68 | 16.5% | 47357 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 17.6% | 161 |
| hadur117.Hadur 3.26qh | 1.7 | 16.5% | 132 |
| gh.mini.Griezel 0.2 | 3.0 | 13.2% | 91 |
| d414.nano.Quantum 1.0.0 | 4.4 | 11.3% | 10 |
| spinnercat.micro.Tyger 0.1 | 4.6 | 10.9% | 16 |
| gh.nano.Grofvuil 0.2 | 6.1 | 8.5% | 5 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.8% | 3 |
| fm.mammillarias 1.3 | 8.8 | 5.4% | 0 |
| tlp.ThreeLeggedPig 1 | 8.9 | 5.1% | 3 |
| Gecko.ultimateGeckoBot 1.0 | 9.3 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 84.4 | 16 / 35 | 4040 |
| 2 | 2 | 64.5 | 75.9 | 11 / 35 | 4090 |
| 3 | 1 | 66.0 | 82.9 | 10 / 35 | 4045 |
| 4 | 2 | 65.2 | 82.9 | 11 / 35 | 3730 |
| 5 | 2 | 64.2 | 77.5 | 10 / 35 | 3966 |
| 6 | 1 | 67.4 | 86.7 | 15 / 35 | 4173 |
| 7 | 2 | 65.6 | 81.3 | 9 / 35 | 4197 |
| 8 | 2 | 64.4 | 79.7 | 8 / 35 | 3671 |
| 9 | 2 | 64.6 | 79.7 | 10 / 35 | 3750 |
| 10 | 1 | 67.9 | 87.3 | 15 / 35 | 4111 |
| 11 | 2 | 65.0 | 80.6 | 11 / 35 | 3701 |
| 12 | 2 | 64.1 | 77.5 | 6 / 35 | 3883 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 118 | 45% |
| gh.mini.Griezel 0.2 | 82 | 41% |
| d414.nano.Quantum 1.0.0 | 25 | 80% |
| spinnercat.micro.Tyger 0.1 | 20 | 75% |
| gh.nano.Grofvuil 0.2 | 6 | 83% |
| timmit.nano.TimDog 0.33 | 4 | 100% |
| tlp.ThreeLeggedPig 1 | 3 | 33% |

Hadur died in 290 of 420 rounds, at a mean tick of 1012. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 115 | 40% | 161 |
| gh.mini.Griezel 0.2 | 82 | 28% | 124 |
| spinnercat.micro.Tyger 0.1 | 33 | 11% | 48 |
| d414.nano.Quantum 1.0.0 | 25 | 9% | 42 |
| timmit.nano.TimDog 0.33 | 14 | 5% | 20 |
| gh.nano.Grofvuil 0.2 | 9 | 3% | 14 |
| fm.mammillarias 1.3 | 8 | 3% | 8 |
| tlp.ThreeLeggedPig 1 | 3 | 1% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 400 rounds): 305468 melee ticks, 129624 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (400 rounds): longest scan gap while four or more were alive 41 ticks (400 rounds over 8); rounds whose longest gap at any count was over 8: 400; robots dropped as dead without a death event: 0.

Targeting waves (400 rounds): 95646 sent, 85713 reached their opponent, 13130 virtual hits (15.3% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26qh against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 356 over 12 battles (29.7 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 82.0 | 88 / 420 | 2.62 | 16.1% | 46729 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 19.3% | 280 |
| hadur117.Hadur 3.26qh | 2.0 | 16.1% | 88 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.8 | 12.2% | 20 |
| gh.mini.Gruwel 0.9 | 4.0 | 12.5% | 22 |
| rz.HawkOnFire 0.1 | 4.3 | 11.7% | 10 |
| wit.Chuliath 1.0 | 6.3 | 6.9% | 2 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.4 | 6.0% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.8 | 5.7% | 0 |
| stelo.MyAgileRobot 0.2 | 9.2 | 4.8% | 0 |
| dans.Cinnamon 1.2 | 9.3 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 87.9 | 8 / 35 | 4191 |
| 2 | 2 | 64.3 | 78.7 | 4 / 35 | 3821 |
| 3 | 2 | 65.6 | 84.8 | 9 / 35 | 3803 |
| 4 | 2 | 65.7 | 82.2 | 8 / 35 | 3884 |
| 5 | 2 | 65.8 | 82.2 | 9 / 35 | 3956 |
| 6 | 2 | 64.4 | 80.0 | 10 / 35 | 3645 |
| 7 | 2 | 64.8 | 81.3 | 6 / 35 | 3803 |
| 8 | 2 | 65.3 | 81.9 | 8 / 35 | 4114 |
| 9 | 2 | 65.1 | 81.6 | 10 / 35 | 3501 |
| 10 | 2 | 64.9 | 79.0 | 7 / 35 | 4184 |
| 11 | 2 | 66.1 | 85.4 | 3 / 35 | 4199 |
| 12 | 2 | 64.1 | 79.4 | 6 / 35 | 3628 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 172 | 17% |
| gh.mini.Gruwel 0.9 | 43 | 65% |
| dmh.robocode.robot.BlackDeath 9.2 | 23 | 70% |
| rz.HawkOnFire 0.1 | 16 | 69% |
| wit.Chuliath 1.0 | 2 | 0% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 2 | 100% |
| stelo.MyAgileRobot 0.2 | 1 | 100% |

Hadur died in 332 of 420 rounds, at a mean tick of 1153. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 202 | 61% | 235 |
| dmh.robocode.robot.BlackDeath 9.2 | 41 | 12% | 57 |
| gh.mini.Gruwel 0.9 | 39 | 12% | 66 |
| rz.HawkOnFire 0.1 | 28 | 8% | 37 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 9 | 3% | 12 |
| wit.Chuliath 1.0 | 8 | 2% | 7 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 2 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 0% | 2 |

Posture (Hadur's M records, 398 rounds): 278862 melee ticks, 184967 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (398 rounds): longest scan gap while four or more were alive 72 ticks (398 rounds over 8); rounds whose longest gap at any count was over 8: 398; robots dropped as dead without a death event: 2.

Targeting waves (398 rounds): 85160 sent, 75304 reached their opponent, 11259 virtual hits (15.0% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26qh against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 354 over 12 battles (29.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 81.5 | 105 / 420 | 2.66 | 16.6% | 52773 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.9% | 246 |
| hadur117.Hadur 3.26qh | 2.0 | 16.6% | 105 |
| brainfade.melee.Dusk 0.44 | 3.2 | 12.8% | 47 |
| dummy.micro.Sparrow 2.5 | 3.9 | 11.8% | 14 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.7% | 8 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.5% | 2 |
| jab.DiamondStealer 5 | 7.3 | 7.6% | 1 |
| mz.NanoGod 2.02 | 7.7 | 7.3% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 84.4 | 6 / 35 | 4403 |
| 2 | 2 | 70.1 | 89.2 | 16 / 35 | 4938 |
| 3 | 2 | 66.4 | 80.6 | 7 / 35 | 4163 |
| 4 | 2 | 67.2 | 80.6 | 12 / 35 | 4278 |
| 5 | 2 | 64.4 | 74.6 | 5 / 35 | 3791 |
| 6 | 2 | 66.6 | 79.0 | 7 / 35 | 4529 |
| 7 | 2 | 66.1 | 79.0 | 6 / 35 | 4283 |
| 8 | 2 | 67.2 | 80.6 | 8 / 35 | 4592 |
| 9 | 2 | 67.2 | 82.5 | 8 / 35 | 4363 |
| 10 | 2 | 67.9 | 83.5 | 11 / 35 | 4372 |
| 11 | 2 | 67.3 | 82.5 | 9 / 35 | 4461 |
| 12 | 2 | 67.7 | 81.3 | 10 / 35 | 4600 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 169 | 36% |
| brainfade.melee.Dusk 0.44 | 40 | 55% |
| dummy.micro.Sparrow 2.5 | 18 | 67% |
| Krabb.akim2.Akim2 1.1b | 6 | 67% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 60% |
| jab.DiamondStealer 5 | 2 | 100% |
| cvt.Firsty 1.0 | 1 | 100% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 317 of 420 rounds, at a mean tick of 1122. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 178 | 56% | 239 |
| brainfade.melee.Dusk 0.44 | 53 | 17% | 72 |
| dummy.micro.Sparrow 2.5 | 34 | 11% | 43 |
| wcsv.melee.EngineerMelee 0.1 | 26 | 8% | 32 |
| mz.NanoGod 2.02 | 12 | 4% | 13 |
| Krabb.akim2.Akim2 1.1b | 7 | 2% | 14 |
| jab.DiamondStealer 5 | 4 | 1% | 6 |
| cvt.Firsty 1.0 | 1 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 401 rounds): 305810 melee ticks, 156421 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (401 rounds): longest scan gap while four or more were alive 31 ticks (401 rounds over 8); rounds whose longest gap at any count was over 8: 401; robots dropped as dead without a death event: 0.

Targeting waves (401 rounds): 94382 sent, 84269 reached their opponent, 13358 virtual hits (15.9% of those reached).

