# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 306 over 8 battles (38.3 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 91.1 | 161 / 280 | 1.80 | 19.9% | 49706 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.1 | 19.9% | 161 |
| voidious.Diamond 1.8.28 | 1.9 | 18.4% | 99 |
| sgp.JollyNinja 3.53 | 3.3 | 11.7% | 16 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 10.8% | 3 |
| mz.MicroGodMelee 1 | 5.5 | 9.5% | 0 |
| lorneswork.Predator 1.0 | 5.8 | 9.4% | 2 |
| adt.Ar2 1.0 | 6.8 | 7.6% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.5% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 92.1 | 18 / 35 | 6050 |
| 2 | 1 | 71.5 | 92.7 | 25 / 35 | 6377 |
| 3 | 1 | 70.4 | 90.5 | 22 / 35 | 6034 |
| 4 | 1 | 71.8 | 93.3 | 21 / 35 | 6552 |
| 5 | 1 | 69.8 | 90.2 | 18 / 35 | 6118 |
| 6 | 2 | 68.6 | 84.8 | 13 / 35 | 5958 |
| 7 | 1 | 71.9 | 94.0 | 25 / 35 | 6667 |
| 8 | 1 | 70.6 | 91.4 | 19 / 35 | 5950 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 187 | 64% |
| sgp.JollyNinja 3.53 | 20 | 85% |
| simonton.nano.WeekendObsession_Melee 1.0 | 12 | 92% |
| mz.MicroGodMelee 1 | 7 | 100% |
| lorneswork.Predator 1.0 | 4 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |
| skm.butterfly 1.0 | 1 | 100% |
| adt.Ar2 1.0 | 1 | 100% |

Hadur died in 121 of 280 rounds, at a mean tick of 1414. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 78 | 64% | 202 |
| sgp.JollyNinja 3.53 | 13 | 11% | 22 |
| lorneswork.Predator 1.0 | 11 | 9% | 16 |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 7% | 20 |
| mz.MicroGodMelee 1 | 3 | 2% | 11 |
| adt.Ar2 1.0 | 3 | 2% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 2 |
| mym.EdgeStalker 1.0 | 1 | 1% | 1 |
| skm.butterfly 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 182770 melee ticks, 369565 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 74 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 56216 sent, 50020 reached their opponent, 9750 virtual hits (19.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 438 over 8 battles (54.8 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.2 | 189 / 280 | 1.97 | 20.8% | 50519 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.8% | 189 |
| pulsar.PulsarMax 0.8.9 | 2.1 | 14.0% | 39 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.1 | 12.5% | 21 |
| lrem.micro.SpikeSoldier 0.4 | 3.9 | 11.4% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 9.8% | 9 |
| sch.Simone 0.3d | 6.9 | 7.8% | 7 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.6% | 0 |
| Noran.BitchingElk 0.054 | 7.1 | 7.6% | 11 |
| stelo.PatternRobot 1.0 | 9.0 | 5.1% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.1 | 26 / 35 | 6402 |
| 2 | 1 | 71.4 | 90.2 | 23 / 35 | 6391 |
| 3 | 1 | 72.0 | 92.7 | 22 / 35 | 6517 |
| 4 | 1 | 71.8 | 91.4 | 24 / 35 | 6344 |
| 5 | 1 | 71.8 | 91.4 | 26 / 35 | 6383 |
| 6 | 1 | 69.4 | 86.0 | 20 / 35 | 5978 |
| 7 | 1 | 71.4 | 88.9 | 27 / 35 | 6259 |
| 8 | 1 | 69.5 | 81.0 | 21 / 35 | 6245 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 75 | 77% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 65 | 85% |
| com.cohesiva.robocode.ManOwaR 1.0 | 28 | 93% |
| lrem.micro.SpikeSoldier 0.4 | 19 | 100% |
| Noran.BitchingElk 0.054 | 17 | 65% |
| sch.Simone 0.3d | 15 | 93% |
| fnc.bandit.Bandit 5.2.0 | 2 | 100% |
| fullsail.SweetTea 1.1 | 2 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 34 | 37% | 85 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 16 | 18% | 74 |
| com.cohesiva.robocode.ManOwaR 1.0 | 9 | 10% | 37 |
| sch.Simone 0.3d | 8 | 9% | 26 |
| Noran.BitchingElk 0.054 | 8 | 9% | 19 |
| lrem.micro.SpikeSoldier 0.4 | 7 | 8% | 20 |
| stelo.PatternRobot 1.0 | 6 | 7% | 8 |
| fnc.bandit.Bandit 5.2.0 | 3 | 3% | 7 |
| fullsail.SweetTea 1.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 211510 melee ticks, 64346 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 71017 sent, 65109 reached their opponent, 11096 virtual hits (17.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 327 over 8 battles (40.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 94.1 | 238 / 280 | 1.53 | 22.4% | 61764 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.4% | 238 |
| radnor.DoctorBob 1.42 | 2.3 | 13.8% | 15 |
| vuen.Cake 2.51 | 3.1 | 12.6% | 17 |
| kawigi.nano.Lib 1.0 | 3.6 | 11.7% | 9 |
| urdos.URDOS 1.3 | 5.5 | 8.3% | 0 |
| adt.Ar1 2.1 | 5.8 | 8.0% | 1 |
| oa.weak.FlyMk1 0.1 | 7.1 | 6.8% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.1 | 6.0% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.6 | 5.5% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.9 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 90.2 | 29 / 35 | 7756 |
| 2 | 1 | 73.5 | 94.9 | 30 / 35 | 7876 |
| 3 | 1 | 72.0 | 91.1 | 27 / 35 | 7426 |
| 4 | 1 | 74.3 | 98.7 | 34 / 35 | 8147 |
| 5 | 1 | 72.4 | 93.7 | 28 / 35 | 7461 |
| 6 | 1 | 72.5 | 95.6 | 28 / 35 | 7358 |
| 7 | 1 | 73.5 | 95.2 | 32 / 35 | 8111 |
| 8 | 1 | 72.7 | 93.3 | 30 / 35 | 7629 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 128 | 91% |
| radnor.DoctorBob 1.42 | 84 | 99% |
| kawigi.nano.Lib 1.0 | 32 | 94% |
| oa.weak.FlyMk1 0.1 | 7 | 100% |
| adt.Ar1 2.1 | 2 | 100% |

Hadur died in 42 of 280 rounds, at a mean tick of 684. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 14 | 33% | 116 |
| radnor.DoctorBob 1.42 | 8 | 19% | 74 |
| kawigi.nano.Lib 1.0 | 7 | 17% | 37 |
| bwbaugh.nano.Tirunculus 0.0.0a | 6 | 14% | 7 |
| urdos.URDOS 1.3 | 4 | 10% | 9 |
| oa.weak.FlyMk1 0.1 | 3 | 7% | 17 |
| adt.Ar1 2.1 | 0 | 0% | 12 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 2 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 160761 melee ticks, 51290 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 47236 sent, 41038 reached their opponent, 11557 virtual hits (28.2% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 265 over 8 battles (33.1 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 90.8 | 120 / 280 | 1.83 | 20.4% | 56605 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.5 | 20.4% | 120 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 20.9% | 148 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.2% | 6 |
| TNT.TNT 0.99.1 | 4.0 | 10.7% | 5 |
| josago.Jorgito 0.16 | 5.1 | 8.4% | 0 |
| css.Delitioner 0.11 | 6.1 | 7.2% | 2 |
| tj.zombie1n 1.0.1 | 7.0 | 6.4% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.8% | 0 |
| spin.Bugstard 0.012b | 9.1 | 3.7% | 0 |
| sp.Nanos.Ember 1.1 | 9.9 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 91.7 | 16 / 35 | 6989 |
| 2 | 1 | 72.3 | 90.5 | 19 / 35 | 7411 |
| 3 | 2 | 72.5 | 93.0 | 16 / 35 | 7120 |
| 4 | 1 | 72.4 | 93.0 | 18 / 35 | 7297 |
| 5 | 2 | 70.9 | 87.9 | 11 / 35 | 7054 |
| 6 | 2 | 71.3 | 91.1 | 11 / 35 | 7084 |
| 7 | 2 | 69.6 | 85.4 | 9 / 35 | 6274 |
| 8 | 1 | 73.0 | 94.0 | 20 / 35 | 7376 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 189 | 42% |
| apc.LeeroyJenkins2 1.0 | 29 | 93% |
| TNT.TNT 0.99.1 | 14 | 64% |
| css.Delitioner 0.11 | 3 | 67% |
| josago.Jorgito 0.16 | 2 | 100% |

Hadur died in 161 of 280 rounds, at a mean tick of 2339. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 119 | 74% | 208 |
| apc.LeeroyJenkins2 1.0 | 21 | 13% | 40 |
| TNT.TNT 0.99.1 | 12 | 7% | 20 |
| josago.Jorgito 0.16 | 6 | 4% | 7 |
| css.Delitioner 0.11 | 2 | 1% | 4 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 239611 melee ticks, 395313 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 71267 sent, 65112 reached their opponent, 10138 virtual hits (15.6% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 257 over 8 battles (32.1 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 83.5 | 90 / 280 | 2.49 | 17.7% | 42699 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.4 | 17.7% | 90 |
| cb.fire.Firestarter 2.0f | 2.0 | 17.2% | 120 |
| justin.DemonicRage 3.4 | 2.6 | 16.5% | 49 |
| wompi.Numbat 2.1 | 4.0 | 12.2% | 15 |
| ms.Ares 0.19 | 5.4 | 9.2% | 1 |
| axeBots.HataMoto 3.09 | 5.6 | 8.9% | 6 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.4% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.6 | 5.1% | 0 |
| GarmBox.Oranges 1.0 | 9.4 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 86.7 | 13 / 35 | 5508 |
| 2 | 1 | 70.1 | 88.3 | 12 / 35 | 5808 |
| 3 | 1 | 68.2 | 83.8 | 12 / 35 | 5369 |
| 4 | 1 | 68.2 | 83.2 | 9 / 35 | 5617 |
| 5 | 2 | 65.9 | 79.0 | 9 / 35 | 4988 |
| 6 | 1 | 69.1 | 86.0 | 15 / 35 | 5531 |
| 7 | 3 | 65.2 | 76.2 | 7 / 35 | 4779 |
| 8 | 1 | 68.2 | 84.4 | 13 / 35 | 5099 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 73 | 81% |
| cb.fire.Firestarter 2.0f | 65 | 20% |
| wompi.Numbat 2.1 | 15 | 80% |
| axeBots.HataMoto 3.09 | 7 | 71% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 191 of 280 rounds, at a mean tick of 1121. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 92 | 48% | 110 |
| justin.DemonicRage 3.4 | 47 | 25% | 96 |
| wompi.Numbat 2.1 | 35 | 18% | 43 |
| axeBots.HataMoto 3.09 | 10 | 5% | 19 |
| ms.Ares 0.19 | 4 | 2% | 9 |
| supersample.SuperBoxBot 1.0 | 1 | 1% | 1 |
| GarmBox.Oranges 1.0 | 1 | 1% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 270 rounds): 205808 melee ticks, 120449 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 66 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 59838 sent, 53253 reached their opponent, 9037 virtual hits (17.0% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 321 over 8 battles (40.1 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 94.1 | 221 / 280 | 1.53 | 22.0% | 53554 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.0% | 221 |
| jekl.StoneGhost 0.7 | 2.1 | 14.1% | 14 |
| origin.SleepSiphon 1.7b | 3.1 | 13.1% | 30 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.9 | 11.3% | 12 |
| mld.Wisdom 1.0 | 4.9 | 10.4% | 1 |
| gg.Wolverine 2.0 | 6.0 | 8.1% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.1 | 6.8% | 2 |
| DBall.NUKE 0.1 | 8.3 | 6.1% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 95.9 | 29 / 35 | 6645 |
| 2 | 1 | 73.2 | 95.2 | 29 / 35 | 7021 |
| 3 | 1 | 71.5 | 91.4 | 23 / 35 | 6268 |
| 4 | 1 | 73.8 | 97.5 | 30 / 35 | 6897 |
| 5 | 1 | 73.0 | 95.2 | 28 / 35 | 6588 |
| 6 | 1 | 72.7 | 91.1 | 28 / 35 | 6956 |
| 7 | 1 | 71.9 | 90.8 | 26 / 35 | 6265 |
| 8 | 1 | 73.1 | 95.9 | 28 / 35 | 6914 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 108 | 94% |
| origin.SleepSiphon 1.7b | 83 | 92% |
| pe.minimelee.SandboxMiniMelee 1.1 | 25 | 84% |
| mld.Wisdom 1.0 | 10 | 90% |
| ers.nano.hawk.HawkLA 3.0m | 10 | 100% |
| gg.Wolverine 2.0 | 5 | 80% |

Hadur died in 60 of 280 rounds, at a mean tick of 869. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 19 | 32% | 97 |
| jekl.StoneGhost 0.7 | 17 | 28% | 75 |
| pe.minimelee.SandboxMiniMelee 1.1 | 10 | 17% | 43 |
| mld.Wisdom 1.0 | 7 | 12% | 23 |
| ers.nano.hawk.HawkLA 3.0m | 3 | 5% | 23 |
| gg.Wolverine 2.0 | 3 | 5% | 10 |
| DBall.NUKE 0.1 | 0 | 0% | 3 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |
| sample.Fire 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 183758 melee ticks, 63958 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 685 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 84 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55354 sent, 49218 reached their opponent, 11314 virtual hits (23.0% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 96.2 | 218 / 280 | 1.35 | 22.9% | 61710 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.9% | 218 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.1% | 29 |
| rtk.Tachikoma 1.0 | 2.5 | 15.9% | 24 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 10.6% | 4 |
| franzor.Lizt 1.3.1 | 4.6 | 10.3% | 6 |
| lrem.micro.MoggFanatic 0.2 | 6.1 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 6.9 | 7.5% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.1 | 2.4% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 94.6 | 23 / 35 | 7475 |
| 2 | 1 | 75.3 | 97.8 | 30 / 35 | 7862 |
| 3 | 1 | 75.0 | 97.5 | 28 / 35 | 7752 |
| 4 | 1 | 74.6 | 96.2 | 28 / 35 | 7621 |
| 5 | 1 | 74.3 | 94.9 | 26 / 35 | 7780 |
| 6 | 1 | 74.5 | 94.9 | 25 / 35 | 7831 |
| 7 | 1 | 75.0 | 96.2 | 29 / 35 | 8074 |
| 8 | 1 | 74.4 | 97.1 | 29 / 35 | 7315 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 121 | 86% |
| rsalesc.melee.Monk 0.3.6c | 81 | 78% |
| oog.melee.CapuletDroid 1.1 | 33 | 94% |
| franzor.Lizt 1.3.1 | 23 | 83% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 1588. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 28 | 45% | 129 |
| rsalesc.melee.Monk 0.3.6c | 22 | 35% | 97 |
| oog.melee.CapuletDroid 1.1 | 6 | 10% | 41 |
| franzor.Lizt 1.3.1 | 4 | 6% | 4 |
| exauge.GateKeeper 1.1.121g | 2 | 3% | 6 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 228274 melee ticks, 192197 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65668 sent, 59562 reached their opponent, 11557 virtual hits (19.4% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 520 over 8 battles (65.0 per battle, most in one battle 81). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 93.3 | 211 / 280 | 1.60 | 21.7% | 51956 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.7% | 211 |
| tm.Yuugao 1.0 | 2.1 | 13.2% | 25 |
| shrub.Vapour v159 | 3.0 | 12.4% | 18 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.6% | 15 |
| com.spp.robocode.MostlyHarmless 010 | 5.4 | 9.2% | 8 |
| m3thos.Eva00 1.1 | 6.3 | 8.4% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.3 | 8.3% | 3 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.6% | 0 |
| SHAM.WOW 1.4 | 9.5 | 4.6% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.3 | 29 / 35 | 6215 |
| 2 | 1 | 71.9 | 94.0 | 26 / 35 | 6486 |
| 3 | 1 | 72.3 | 93.7 | 27 / 35 | 6433 |
| 4 | 1 | 73.7 | 97.5 | 30 / 35 | 7124 |
| 5 | 1 | 71.7 | 93.7 | 25 / 35 | 6305 |
| 6 | 1 | 71.2 | 90.5 | 23 / 35 | 6517 |
| 7 | 1 | 71.0 | 89.8 | 25 / 35 | 6193 |
| 8 | 1 | 72.1 | 93.0 | 26 / 35 | 6683 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 82 | 88% |
| shrub.Vapour v159 | 59 | 85% |
| Krabb.sliNk.Garm 0.9u | 36 | 89% |
| com.spp.robocode.MostlyHarmless 010 | 32 | 94% |
| jwst.DAD.DarkAndDarker 1.1 | 18 | 94% |
| m3thos.Eva00 1.1 | 7 | 100% |
| qualidafial.MajorDick 1.0.1 | 2 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 821. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 22 | 32% | 63 |
| Krabb.sliNk.Garm 0.9u | 17 | 25% | 42 |
| tm.Yuugao 1.0 | 16 | 23% | 91 |
| com.spp.robocode.MostlyHarmless 010 | 5 | 7% | 32 |
| jwst.DAD.DarkAndDarker 1.1 | 3 | 4% | 25 |
| m3thos.Eva00 1.1 | 3 | 4% | 15 |
| qualidafial.MajorDick 1.0.1 | 3 | 4% | 4 |
| SHAM.WOW 1.4 | 0 | 0% | 4 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 187107 melee ticks, 57562 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 74 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 58732 sent, 52509 reached their opponent, 10518 virtual hits (20.0% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 370 over 8 battles (46.3 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 83.0 | 133 / 280 | 2.53 | 18.0% | 38743 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.3 | 18.0% | 133 |
| positive.Portia 1.26e | 2.0 | 16.1% | 86 |
| kc.micro.Figment 1.0 | 2.8 | 14.0% | 33 |
| yagami.Tidus 0.11 | 4.4 | 10.9% | 1 |
| pedersen.Grishnakh 1.0 | 4.9 | 10.4% | 18 |
| mc2.enemy.Original 0.9 | 5.8 | 9.3% | 6 |
| dft.Calliope 5.6 | 7.0 | 7.2% | 3 |
| step.nanoPri 1.0 | 8.3 | 5.7% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.9 | 4.5% | 0 |
| rdm.Dueler 0.4x | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 80.3 | 15 / 35 | 4741 |
| 2 | 1 | 67.0 | 79.7 | 16 / 35 | 4885 |
| 3 | 1 | 69.2 | 87.3 | 19 / 35 | 5000 |
| 4 | 2 | 65.9 | 77.1 | 15 / 35 | 4402 |
| 5 | 1 | 66.7 | 81.6 | 14 / 35 | 4540 |
| 6 | 1 | 69.0 | 86.7 | 19 / 35 | 5024 |
| 7 | 2 | 65.9 | 79.4 | 11 / 35 | 4534 |
| 8 | 1 | 71.5 | 92.1 | 24 / 35 | 5617 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 86 | 64% |
| kc.micro.Figment 1.0 | 50 | 80% |
| yagami.Tidus 0.11 | 16 | 100% |
| mc2.enemy.Original 0.9 | 12 | 92% |
| pedersen.Grishnakh 1.0 | 9 | 67% |
| dft.Calliope 5.6 | 6 | 67% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 147 of 280 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 57 | 39% | 110 |
| kc.micro.Figment 1.0 | 24 | 16% | 67 |
| yagami.Tidus 0.11 | 16 | 11% | 30 |
| mc2.enemy.Original 0.9 | 16 | 11% | 29 |
| pedersen.Grishnakh 1.0 | 14 | 10% | 19 |
| dft.Calliope 5.6 | 7 | 5% | 10 |
| robar.nano.Assertive_Melee 0.2 | 6 | 4% | 7 |
| step.nanoPri 1.0 | 5 | 3% | 6 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 192926 melee ticks, 72456 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 25 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60315 sent, 54380 reached their opponent, 8514 virtual hits (15.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 373 over 8 battles (46.6 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 95.7 | 234 / 280 | 1.39 | 21.9% | 54209 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.9% | 234 |
| DTF.Kludgy 1.2b | 2.4 | 14.1% | 23 |
| ne.Chimera 1.2 | 3.1 | 12.8% | 10 |
| ejb.Polaris 1.0.1 | 3.5 | 12.2% | 8 |
| vStar.RAFzilla 2.15 | 5.4 | 10.0% | 2 |
| tvv.micro.Antares 1.1.1 | 5.6 | 9.6% | 2 |
| kurios.DOSexe .9b | 7.3 | 5.6% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.6 | 4.8% | 0 |
| sam.Samspin 1.0 | 9.0 | 4.6% | 0 |
| donjezza.Muncho 1.0 | 9.1 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.4 | 27 / 35 | 6433 |
| 2 | 1 | 73.1 | 97.1 | 31 / 35 | 6798 |
| 3 | 1 | 71.9 | 95.2 | 27 / 35 | 6391 |
| 4 | 1 | 72.5 | 96.2 | 29 / 35 | 6631 |
| 5 | 1 | 72.9 | 96.8 | 30 / 35 | 6852 |
| 6 | 1 | 72.2 | 94.6 | 28 / 35 | 6759 |
| 7 | 1 | 72.7 | 93.7 | 28 / 35 | 6905 |
| 8 | 1 | 74.3 | 99.7 | 34 / 35 | 7440 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 90 | 87% |
| ejb.Polaris 1.0.1 | 65 | 97% |
| ne.Chimera 1.2 | 59 | 92% |
| vStar.RAFzilla 2.15 | 20 | 95% |
| tvv.micro.Antares 1.1.1 | 14 | 100% |
| kurios.DOSexe .9b | 4 | 100% |
| sam.Samspin 1.0 | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 25 | 53% | 86 |
| ne.Chimera 1.2 | 8 | 17% | 54 |
| ejb.Polaris 1.0.1 | 4 | 9% | 68 |
| tvv.micro.Antares 1.1.1 | 3 | 6% | 22 |
| vStar.RAFzilla 2.15 | 2 | 4% | 19 |
| sam.Samspin 1.0 | 2 | 4% | 4 |
| Grystrion.RandomTrackerNOREV 1.0 | 2 | 4% | 3 |
| donjezza.Muncho 1.0 | 1 | 2% | 3 |
| kurios.DOSexe .9b | 0 | 0% | 19 |

Posture (Hadur's M records, 264 rounds): 175565 melee ticks, 73631 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55924 sent, 49760 reached their opponent, 9696 virtual hits (19.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 354 over 8 battles (44.3 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 84.4 | 135 / 280 | 2.41 | 18.3% | 40287 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.3% | 135 |
| rz.Aleph 0.34 | 2.0 | 16.1% | 75 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.8% | 34 |
| djc.DynaBot 0.1.1 | 4.1 | 10.7% | 8 |
| rdt199.Warlord 0.73 | 5.1 | 9.2% | 14 |
| br2.MobyDickBot 1.6 | 6.1 | 8.3% | 9 |
| uji.YellohFellah 1.0 | 7.3 | 7.5% | 7 |
| KiraNL.Chupacabra 0.4 | 7.4 | 7.3% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.4 | 5.1% | 0 |
| stelo.MirrorNano 1.3 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.0 | 82.9 | 16 / 35 | 5192 |
| 2 | 1 | 68.9 | 87.0 | 21 / 35 | 5098 |
| 3 | 1 | 66.7 | 81.3 | 16 / 35 | 4736 |
| 4 | 1 | 67.9 | 84.4 | 18 / 35 | 4982 |
| 5 | 1 | 69.5 | 89.5 | 17 / 35 | 5568 |
| 6 | 1 | 67.4 | 82.9 | 16 / 35 | 4899 |
| 7 | 1 | 67.4 | 83.2 | 17 / 35 | 5046 |
| 8 | 1 | 67.0 | 83.8 | 14 / 35 | 4766 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 88 | 74% |
| cx.mini.Nimrod 0.55 | 29 | 72% |
| djc.DynaBot 0.1.1 | 26 | 92% |
| rdt199.Warlord 0.73 | 12 | 67% |
| uji.YellohFellah 1.0 | 10 | 70% |
| br2.MobyDickBot 1.6 | 8 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 145 of 280 rounds, at a mean tick of 822. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 61 | 42% | 125 |
| cx.mini.Nimrod 0.55 | 31 | 21% | 51 |
| rdt199.Warlord 0.73 | 20 | 14% | 32 |
| djc.DynaBot 0.1.1 | 13 | 9% | 35 |
| uji.YellohFellah 1.0 | 7 | 5% | 13 |
| KiraNL.Chupacabra 0.4 | 5 | 3% | 7 |
| jeremyreeder.Vincent 2011.12.09 | 4 | 3% | 5 |
| br2.MobyDickBot 1.6 | 3 | 2% | 10 |
| stelo.MirrorNano 1.3 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 201486 melee ticks, 54896 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 42 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 63358 sent, 57184 reached their opponent, 8467 virtual hits (14.8% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 372 over 8 battles (46.5 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 87.3 | 174 / 280 | 2.14 | 19.2% | 39094 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.2% | 174 |
| bts.wiki.RipCurl 0.9b | 2.4 | 13.8% | 32 |
| nat.PallasHawk 1.0 | 2.9 | 13.4% | 40 |
| darkcanuck.Leon 1.01 | 3.9 | 11.8% | 21 |
| brainfade.melee.Genghis 0.36 | 5.1 | 10.0% | 9 |
| jrm.Test0 1.0 | 5.8 | 8.5% | 2 |
| cs.sheldor.Talon 1.1 | 7.4 | 6.9% | 1 |
| jp.Perpy 16.0 | 8.0 | 6.1% | 1 |
| stuff.Vlad 0.1 | 9.0 | 5.4% | 0 |
| jaybot.bots.Oddball 4.0 | 9.6 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 84.1 | 21 / 35 | 4899 |
| 2 | 1 | 68.5 | 87.3 | 20 / 35 | 4713 |
| 3 | 1 | 68.9 | 87.9 | 21 / 35 | 4958 |
| 4 | 1 | 69.2 | 89.5 | 22 / 35 | 4860 |
| 5 | 1 | 68.3 | 85.1 | 21 / 35 | 4790 |
| 6 | 1 | 70.9 | 93.0 | 26 / 35 | 5273 |
| 7 | 1 | 69.5 | 87.9 | 22 / 35 | 4879 |
| 8 | 1 | 68.2 | 83.5 | 21 / 35 | 4722 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 70 | 77% |
| bts.wiki.RipCurl 0.9b | 66 | 83% |
| darkcanuck.Leon 1.01 | 37 | 95% |
| brainfade.melee.Genghis 0.36 | 20 | 90% |
| jrm.Test0 1.0 | 6 | 83% |
| jp.Perpy 16.0 | 4 | 75% |
| jaybot.bots.Oddball 4.0 | 3 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 0% |

Hadur died in 107 of 280 rounds, at a mean tick of 646. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 25 | 23% | 61 |
| nat.PallasHawk 1.0 | 24 | 22% | 67 |
| darkcanuck.Leon 1.01 | 18 | 17% | 69 |
| jrm.Test0 1.0 | 14 | 13% | 18 |
| brainfade.melee.Genghis 0.36 | 13 | 12% | 28 |
| cs.sheldor.Talon 1.1 | 7 | 7% | 15 |
| stuff.Vlad 0.1 | 2 | 2% | 9 |
| jp.Perpy 16.0 | 2 | 2% | 9 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 3 |

Posture (Hadur's M records, 264 rounds): 162264 melee ticks, 42718 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 51 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 53773 sent, 47562 reached their opponent, 8509 virtual hits (17.9% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 322 over 8 battles (40.3 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 84.4 | 126 / 280 | 2.40 | 17.6% | 40521 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.3 | 17.6% | 126 |
| ags.Glacier 0.2.11 | 2.3 | 15.9% | 41 |
| mn.Combat 3.25.0 | 2.5 | 15.7% | 79 |
| shinh.Entangled 0.3 | 4.1 | 11.8% | 23 |
| gh.micro.Gruweltje 0.7 | 4.9 | 11.1% | 11 |
| apc.Colossus2 0.17 | 6.0 | 8.4% | 0 |
| stelo.Wang 1.0 | 7.1 | 6.8% | 1 |
| ayk.WallHugger 1.0 | 8.4 | 4.8% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.8% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.6 | 82.2 | 9 / 35 | 4999 |
| 2 | 1 | 69.3 | 88.9 | 21 / 35 | 5301 |
| 3 | 1 | 69.5 | 88.9 | 20 / 35 | 5413 |
| 4 | 1 | 67.5 | 84.4 | 15 / 35 | 5106 |
| 5 | 1 | 67.1 | 82.2 | 18 / 35 | 4924 |
| 6 | 1 | 68.2 | 85.1 | 18 / 35 | 5198 |
| 7 | 1 | 66.9 | 83.5 | 13 / 35 | 5003 |
| 8 | 3 | 65.6 | 80.0 | 12 / 35 | 4577 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 70 | 74% |
| ags.Glacier 0.2.11 | 61 | 77% |
| shinh.Entangled 0.3 | 22 | 64% |
| gh.micro.Gruweltje 0.7 | 13 | 77% |
| stelo.Wang 1.0 | 3 | 100% |

Hadur died in 155 of 280 rounds, at a mean tick of 826. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 48 | 31% | 82 |
| mn.Combat 3.25.0 | 47 | 30% | 104 |
| shinh.Entangled 0.3 | 26 | 17% | 43 |
| gh.micro.Gruweltje 0.7 | 11 | 7% | 21 |
| stelo.Wang 1.0 | 10 | 6% | 16 |
| apc.Colossus2 0.17 | 6 | 4% | 6 |
| maribo.FollowFire 1 | 5 | 3% | 5 |
| ayk.WallHugger 1.0 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 191855 melee ticks, 79613 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 86 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 53603 sent, 47208 reached their opponent, 7631 virtual hits (16.2% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 257 over 8 battles (32.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 97.5 | 259 / 280 | 1.20 | 25.8% | 58855 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 25.8% | 259 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.8% | 15 |
| sanyi.mikrobi.Roberto 1.0 | 3.1 | 11.4% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 4.8 | 9.8% | 1 |
| Lo_Ian.Gandalf_V4 4.0 | 5.0 | 9.9% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.9 | 9.2% | 3 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.3 | 8.9% | 0 |
| pa.Improved 1.0 | 8.0 | 6.6% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 94.3 | 31 / 35 | 7578 |
| 2 | 1 | 74.2 | 97.9 | 32 / 35 | 6986 |
| 3 | 1 | 74.7 | 96.4 | 32 / 35 | 7352 |
| 4 | 1 | 74.5 | 97.1 | 31 / 35 | 7219 |
| 5 | 1 | 74.8 | 99.6 | 34 / 35 | 7363 |
| 6 | 1 | 74.9 | 100.0 | 35 / 35 | 7175 |
| 7 | 1 | 74.7 | 96.1 | 32 / 35 | 7586 |
| 8 | 1 | 75.2 | 98.9 | 32 / 35 | 7596 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 166 | 95% |
| sanyi.mikrobi.Roberto 1.0 | 49 | 98% |
| sheldor.micro.PointInLineRRAL 1.0 | 35 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 11 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 4 | 100% |
| pa.Improved 1.0 | 2 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 100% |

Hadur died in 21 of 280 rounds, at a mean tick of 727. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 11 | 52% | 140 |
| co.edu.usb.rc.LidisTron 1.0 | 4 | 19% | 20 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 14% | 55 |
| pa.Improved 1.0 | 2 | 10% | 8 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 5% | 38 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 11 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 4 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 159779 melee ticks, 67349 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 45755 sent, 40443 reached their opponent, 10976 virtual hits (27.1% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 450 over 8 battles (56.3 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 90.9 | 191 / 280 | 1.82 | 21.0% | 51565 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.0% | 191 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.3% | 19 |
| emp.Yngwie 1.11 | 3.1 | 12.8% | 45 |
| mld.DustBunny 3.8 | 3.4 | 12.2% | 7 |
| cb.nano.Insomnia 1.0 | 5.3 | 10.2% | 5 |
| kawigi.robot.Girl 1.2 | 5.9 | 8.9% | 12 |
| lambdaxy.TBot 0.1 | 7.4 | 6.5% | 0 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.6% | 0 |
| divineomega.TrialBot 0.003 | 9.4 | 4.4% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 4.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.0 | 26 / 35 | 6296 |
| 2 | 1 | 71.5 | 91.7 | 24 / 35 | 6654 |
| 3 | 1 | 71.9 | 90.8 | 25 / 35 | 6915 |
| 4 | 1 | 71.6 | 90.5 | 26 / 35 | 6348 |
| 5 | 1 | 71.9 | 91.4 | 26 / 35 | 6361 |
| 6 | 1 | 72.5 | 94.6 | 25 / 35 | 6545 |
| 7 | 1 | 70.3 | 87.3 | 20 / 35 | 6398 |
| 8 | 1 | 69.9 | 87.6 | 19 / 35 | 6048 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 91 | 82% |
| kawigi.micro.Shiz 1.1 | 51 | 88% |
| mld.DustBunny 3.8 | 41 | 98% |
| kawigi.robot.Girl 1.2 | 23 | 78% |
| divineomega.TrialBot 0.003 | 6 | 83% |
| cb.nano.Insomnia 1.0 | 4 | 50% |
| Grystrion.TrackerWO 1.0 | 4 | 100% |
| lambdaxy.TBot 0.1 | 2 | 100% |

Hadur died in 90 of 280 rounds, at a mean tick of 943. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 30 | 33% | 123 |
| kawigi.micro.Shiz 1.1 | 19 | 21% | 49 |
| kawigi.robot.Girl 1.2 | 13 | 14% | 23 |
| mld.DustBunny 3.8 | 9 | 10% | 40 |
| cb.nano.Insomnia 1.0 | 9 | 10% | 10 |
| divineomega.TrialBot 0.003 | 4 | 4% | 17 |
| lambdaxy.TBot 0.1 | 3 | 3% | 8 |
| Grystrion.TrackerWO 1.0 | 1 | 1% | 9 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 211998 melee ticks, 78124 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 51 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 65782 sent, 59587 reached their opponent, 10564 virtual hits (17.7% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 375 over 8 battles (46.9 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 93.1 | 213 / 280 | 1.63 | 21.9% | 54248 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.9% | 213 |
| gh.Griezel 0.5.2 | 2.0 | 15.3% | 32 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.9% | 10 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 9.9% | 17 |
| bvh.fnr.Fenrir 0.36l | 5.0 | 9.3% | 2 |
| tvv.nano.Polaris 1.2 | 6.1 | 8.2% | 3 |
| stelo.IntrinsicVolatility 1.4 | 6.6 | 7.8% | 1 |
| asd.Cthulhu 1.3 | 8.5 | 4.9% | 1 |
| divineomega.DivineBot 1.9.4.5 | 8.8 | 4.9% | 2 |
| repositorio.NanoStep 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 96.5 | 28 / 35 | 6931 |
| 2 | 1 | 73.5 | 94.3 | 29 / 35 | 6951 |
| 3 | 1 | 72.1 | 90.8 | 27 / 35 | 6863 |
| 4 | 1 | 70.4 | 87.9 | 22 / 35 | 5962 |
| 5 | 1 | 73.4 | 95.6 | 27 / 35 | 7111 |
| 6 | 1 | 71.8 | 90.2 | 25 / 35 | 6715 |
| 7 | 1 | 73.5 | 95.9 | 29 / 35 | 7159 |
| 8 | 1 | 72.4 | 93.3 | 26 / 35 | 6556 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 110 | 89% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 47 | 96% |
| techdude.forest.FlamingForest 1.1 | 46 | 83% |
| bvh.fnr.Fenrir 0.36l | 17 | 94% |
| stelo.IntrinsicVolatility 1.4 | 10 | 100% |
| divineomega.DivineBot 1.9.4.5 | 6 | 83% |
| tvv.nano.Polaris 1.2 | 1 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 996. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 18 | 27% | 118 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 13 | 19% | 50 |
| bvh.fnr.Fenrir 0.36l | 13 | 19% | 22 |
| techdude.forest.FlamingForest 1.1 | 12 | 18% | 55 |
| tvv.nano.Polaris 1.2 | 5 | 7% | 7 |
| divineomega.DivineBot 1.9.4.5 | 3 | 4% | 12 |
| asd.Cthulhu 1.3 | 2 | 3% | 3 |
| stelo.IntrinsicVolatility 1.4 | 1 | 1% | 12 |

Posture (Hadur's M records, 264 rounds): 218199 melee ticks, 92165 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 69023 sent, 63099 reached their opponent, 11141 virtual hits (17.7% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 442 over 8 battles (55.3 per battle, most in one battle 71). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 91.1 | 203 / 280 | 1.80 | 21.6% | 56736 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.6% | 203 |
| et.Predator 1.8 | 2.4 | 13.4% | 21 |
| oog.melee.Mercutio 1.0 | 2.9 | 12.6% | 27 |
| cx.BlestPain 1.41 | 4.0 | 11.9% | 20 |
| ahf.NanoAndrew .4 | 4.9 | 10.4% | 9 |
| nic.Nicator 2.4 | 6.3 | 8.6% | 0 |
| maribo.melee.BMV 0.1 | 6.6 | 8.3% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.9% | 0 |
| tex.Longbot 0.4 | 8.8 | 4.9% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 93.7 | 29 / 35 | 7264 |
| 2 | 1 | 72.2 | 89.5 | 27 / 35 | 6949 |
| 3 | 1 | 72.3 | 93.0 | 24 / 35 | 6995 |
| 4 | 1 | 71.1 | 87.9 | 23 / 35 | 6586 |
| 5 | 1 | 72.6 | 90.8 | 28 / 35 | 7113 |
| 6 | 1 | 72.1 | 90.5 | 22 / 35 | 7283 |
| 7 | 1 | 73.1 | 93.0 | 26 / 35 | 7476 |
| 8 | 1 | 72.3 | 90.2 | 24 / 35 | 7070 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 78 | 88% |
| oog.melee.Mercutio 1.0 | 77 | 87% |
| cx.BlestPain 1.41 | 47 | 94% |
| ahf.NanoAndrew .4 | 13 | 100% |
| maribo.melee.BMV 0.1 | 4 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 4 | 100% |
| tex.Longbot 0.4 | 1 | 100% |
| nic.Nicator 2.4 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 872. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cx.BlestPain 1.41 | 23 | 29% | 81 |
| et.Predator 1.8 | 19 | 24% | 78 |
| oog.melee.Mercutio 1.0 | 19 | 24% | 76 |
| ahf.NanoAndrew .4 | 9 | 12% | 18 |
| maribo.melee.BMV 0.1 | 6 | 8% | 13 |
| nic.Nicator 2.4 | 2 | 3% | 8 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 5 |
| goblin.Bender 2.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 205362 melee ticks, 113543 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 64 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 65062 sent, 59012 reached their opponent, 12216 virtual hits (20.7% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 420 over 8 battles (52.5 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 93.2 | 221 / 280 | 1.55 | 23.4% | 44974 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.4% | 221 |
| agd.Mooserwirt2 2.7 | 2.3 | 14.4% | 22 |
| uji.DBH 1.1 | 2.8 | 13.5% | 16 |
| ratosh.Nobo 0.21 | 5.0 | 9.7% | 6 |
| sigterm.Sigterm 1.0 | 5.0 | 9.5% | 5 |
| kawigi.mini.Fhqwhgads 1.1 | 5.5 | 9.2% | 6 |
| spinnercat.Robovirus 2.718 | 6.6 | 8.6% | 3 |
| stelo.WangRobot 1.0 | 8.1 | 6.2% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.8 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 94.3 | 28 / 35 | 5547 |
| 2 | 1 | 72.4 | 96.1 | 30 / 35 | 5761 |
| 3 | 1 | 73.6 | 98.6 | 33 / 35 | 5947 |
| 4 | 1 | 71.7 | 93.2 | 26 / 35 | 5623 |
| 5 | 1 | 70.5 | 89.3 | 25 / 35 | 5552 |
| 6 | 1 | 70.9 | 91.1 | 27 / 35 | 5555 |
| 7 | 1 | 70.9 | 91.1 | 25 / 35 | 5590 |
| 8 | 1 | 71.0 | 91.8 | 27 / 35 | 5399 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 84 | 94% |
| uji.DBH 1.1 | 72 | 93% |
| sigterm.Sigterm 1.0 | 43 | 91% |
| kawigi.mini.Fhqwhgads 1.1 | 14 | 93% |
| stelo.WangRobot 1.0 | 13 | 92% |
| ratosh.Nobo 0.21 | 7 | 86% |
| spinnercat.Robovirus 2.718 | 4 | 50% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 100% |

Hadur died in 59 of 280 rounds, at a mean tick of 745. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 16 | 27% | 75 |
| uji.DBH 1.1 | 11 | 19% | 56 |
| kawigi.mini.Fhqwhgads 1.1 | 9 | 15% | 35 |
| sigterm.Sigterm 1.0 | 8 | 14% | 43 |
| spinnercat.Robovirus 2.718 | 7 | 12% | 20 |
| ratosh.Nobo 0.21 | 5 | 8% | 24 |
| stelo.WangRobot 1.0 | 2 | 3% | 14 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 2% | 8 |

Posture (Hadur's M records, 266 rounds): 169650 melee ticks, 68028 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 50494 sent, 44962 reached their opponent, 9747 virtual hits (21.7% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 412 over 8 battles (51.5 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 98.3 | 261 / 280 | 1.16 | 23.3% | 57626 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.3% | 261 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.5% | 8 |
| krillr.mini.JointStrike 2.0.0 | 3.5 | 11.4% | 4 |
| mld.Infinity 2.2 | 3.6 | 11.6% | 3 |
| erdnis.Rover 0.3 | 5.0 | 10.5% | 1 |
| patson.PatsonTestBot 1.0 | 6.4 | 8.2% | 3 |
| mbh.Mbh 0.1 | 6.6 | 7.6% | 0 |
| pac.ABC 2.1 | 8.0 | 6.3% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.4% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 97.5 | 30 / 35 | 7207 |
| 2 | 1 | 74.3 | 96.2 | 33 / 35 | 7309 |
| 3 | 1 | 74.7 | 99.4 | 33 / 35 | 7284 |
| 4 | 1 | 74.7 | 100.0 | 35 / 35 | 7026 |
| 5 | 1 | 74.2 | 98.7 | 33 / 35 | 7226 |
| 6 | 1 | 74.2 | 98.4 | 33 / 35 | 6986 |
| 7 | 1 | 74.0 | 96.2 | 30 / 35 | 6955 |
| 8 | 1 | 75.1 | 99.7 | 34 / 35 | 7633 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 159 | 98% |
| krillr.mini.JointStrike 2.0.0 | 33 | 97% |
| mld.Infinity 2.2 | 24 | 96% |
| erdnis.Rover 0.3 | 24 | 96% |
| patson.PatsonTestBot 1.0 | 14 | 86% |
| pbg.R2D2 1.0 | 5 | 100% |
| pac.ABC 2.1 | 5 | 100% |
| mbh.Mbh 0.1 | 5 | 100% |

Hadur died in 21 of 280 rounds, at a mean tick of 704. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 7 | 33% | 40 |
| davidalves.net.DuelistMiniMelee 1.2 | 6 | 29% | 79 |
| patson.PatsonTestBot 1.0 | 3 | 14% | 34 |
| mld.Infinity 2.2 | 2 | 10% | 42 |
| erdnis.Rover 0.3 | 2 | 10% | 34 |
| pbg.R2D2 1.0 | 1 | 5% | 14 |
| mbh.Mbh 0.1 | 0 | 0% | 14 |
| pac.ABC 2.1 | 0 | 0% | 11 |

Posture (Hadur's M records, 264 rounds): 162642 melee ticks, 47523 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52740 sent, 46800 reached their opponent, 10489 virtual hits (22.4% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 336 over 8 battles (42.0 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 94.7 | 217 / 280 | 1.48 | 22.6% | 57674 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.6% | 217 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.0% | 30 |
| fwb.Nine 1.0.1 | 3.5 | 11.0% | 10 |
| catcat20.Rabbit 0.001 | 4.3 | 10.8% | 18 |
| nz.jdc.nano.GridFu 1.0 | 4.3 | 10.6% | 1 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.5% | 1 |
| bayen.nut.Squirrel 1.615 | 7.3 | 6.7% | 2 |
| ntc.ControlledChaos 1.1.4 | 8.0 | 5.9% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.9 | 5.1% | 1 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.3 | 28 / 35 | 6938 |
| 2 | 1 | 73.4 | 94.9 | 28 / 35 | 7363 |
| 3 | 1 | 72.8 | 93.7 | 25 / 35 | 7143 |
| 4 | 1 | 74.0 | 95.6 | 29 / 35 | 7247 |
| 5 | 1 | 73.3 | 94.9 | 27 / 35 | 7253 |
| 6 | 1 | 74.1 | 97.1 | 29 / 35 | 7393 |
| 7 | 1 | 72.2 | 92.1 | 24 / 35 | 6755 |
| 8 | 1 | 73.7 | 94.9 | 27 / 35 | 7582 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 132 | 86% |
| catcat20.Rabbit 0.001 | 47 | 85% |
| fwb.Nine 1.0.1 | 45 | 96% |
| nz.jdc.nano.GridFu 1.0 | 12 | 100% |
| m3thos.mini.Eva01 0.5.5 | 8 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 969. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 32 | 51% | 118 |
| catcat20.Rabbit 0.001 | 14 | 22% | 65 |
| fwb.Nine 1.0.1 | 8 | 13% | 23 |
| bayen.nut.Squirrel 1.615 | 3 | 5% | 12 |
| ntc.ControlledChaos 1.1.4 | 2 | 3% | 5 |
| djdjdj.NanoSkunk10 1.0 | 2 | 3% | 4 |
| nz.jdc.nano.GridFu 1.0 | 1 | 2% | 26 |
| m3thos.mini.Eva01 0.5.5 | 1 | 2% | 24 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 207090 melee ticks, 73508 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 31 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 62246 sent, 56295 reached their opponent, 12068 virtual hits (21.4% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.7 | 239 / 280 | 1.39 | 22.7% | 56343 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.7% | 239 |
| eem.EvBot v4.6.16 | 2.1 | 15.5% | 33 |
| dummy.mini.Scimitar 1.01 | 2.9 | 14.0% | 1 |
| cf.RiO.RiOx 4.2.1 | 4.1 | 11.3% | 1 |
| eld.Hmm 1.0 | 5.3 | 8.1% | 4 |
| oa.weak.BotherBot 0.1 | 5.6 | 7.5% | 1 |
| fire219.CatBot 1.0 | 7.4 | 6.2% | 0 |
| el.JumpShoot 0.2 | 8.1 | 5.6% | 1 |
| PSW.Relentless 0.1 | 8.5 | 5.6% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 93.7 | 31 / 35 | 6880 |
| 2 | 1 | 72.5 | 92.7 | 26 / 35 | 6563 |
| 3 | 1 | 72.4 | 93.0 | 27 / 35 | 6521 |
| 4 | 1 | 73.7 | 96.2 | 31 / 35 | 7057 |
| 5 | 1 | 74.0 | 96.2 | 31 / 35 | 7189 |
| 6 | 1 | 74.9 | 98.7 | 31 / 35 | 7654 |
| 7 | 1 | 74.1 | 96.8 | 30 / 35 | 7218 |
| 8 | 1 | 74.3 | 98.1 | 32 / 35 | 7261 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 172 | 92% |
| dummy.mini.Scimitar 1.01 | 42 | 100% |
| cf.RiO.RiOx 4.2.1 | 26 | 100% |
| eld.Hmm 1.0 | 10 | 100% |
| el.JumpShoot 0.2 | 1 | 0% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 42 of 280 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 18 | 43% | 140 |
| dummy.mini.Scimitar 1.01 | 12 | 29% | 77 |
| PSW.Relentless 0.1 | 5 | 12% | 5 |
| cf.RiO.RiOx 4.2.1 | 4 | 10% | 27 |
| eld.Hmm 1.0 | 2 | 5% | 23 |
| el.JumpShoot 0.2 | 1 | 2% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 5 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 227432 melee ticks, 121568 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63496 sent, 57480 reached their opponent, 10152 virtual hits (17.7% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 336 over 8 battles (42.0 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 91.4 | 180 / 280 | 1.69 | 22.2% | 42536 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.2% | 180 |
| pe.SandboxDT 2.71m | 2.5 | 15.9% | 40 |
| kvk.HebusLeTroll 0.35 | 2.5 | 15.8% | 35 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.2% | 16 |
| bigpete.Stewie 1.0 | 5.0 | 10.4% | 7 |
| yk.JahRoslav 1.1 | 6.1 | 6.8% | 2 |
| tad.Dalek98 0.98 | 7.0 | 5.9% | 0 |
| gg.Squaraus 0.6 | 7.9 | 5.2% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 94.6 | 27 / 35 | 5915 |
| 2 | 1 | 68.9 | 88.2 | 17 / 35 | 4676 |
| 3 | 1 | 71.5 | 92.1 | 26 / 35 | 5402 |
| 4 | 1 | 69.2 | 87.1 | 18 / 35 | 5026 |
| 5 | 1 | 69.8 | 87.9 | 19 / 35 | 5228 |
| 6 | 1 | 72.3 | 94.3 | 26 / 35 | 5806 |
| 7 | 1 | 71.4 | 93.2 | 23 / 35 | 5402 |
| 8 | 1 | 71.2 | 93.9 | 24 / 35 | 5081 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kvk.HebusLeTroll 0.35 | 82 | 78% |
| pe.SandboxDT 2.71m | 75 | 71% |
| jlm.javaDisturbance 0.59 | 62 | 89% |
| bigpete.Stewie 1.0 | 10 | 70% |
| yk.JahRoslav 1.1 | 3 | 33% |

Hadur died in 100 of 280 rounds, at a mean tick of 967. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kvk.HebusLeTroll 0.35 | 35 | 35% | 78 |
| pe.SandboxDT 2.71m | 34 | 34% | 88 |
| jlm.javaDisturbance 0.59 | 18 | 18% | 77 |
| bigpete.Stewie 1.0 | 9 | 9% | 23 |
| yk.JahRoslav 1.1 | 2 | 2% | 4 |
| tad.Dalek98 0.98 | 2 | 2% | 4 |
| pbg.NinjaX 1.2 | 0 | 0% | 3 |
| gg.Squaraus 0.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 204352 melee ticks, 73537 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57927 sent, 52637 reached their opponent, 7262 virtual hits (13.8% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.4 | 97.9 | 253 / 280 | 1.19 | 24.1% | 61844 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 24.1% | 253 |
| pe.SandboxLump 1.52 | 2.0 | 15.8% | 21 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 4 |
| stelo.AreaTargetingBot 1.1 | 4.5 | 9.7% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.3 | 9.0% | 2 |
| cw.megas.Blade 0.8 | 6.1 | 8.6% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.1 | 8.4% | 0 |
| sample.Walls 1.0 | 8.0 | 7.2% | 0 |
| cli.WasteOfAmmo 1.0 | 9.0 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 10.0 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.4 | 99.0 | 32 / 35 | 7611 |
| 2 | 1 | 75.8 | 99.0 | 33 / 35 | 8065 |
| 3 | 1 | 74.4 | 94.0 | 30 / 35 | 7378 |
| 4 | 1 | 75.7 | 98.7 | 32 / 35 | 7940 |
| 5 | 1 | 75.2 | 97.8 | 33 / 35 | 7479 |
| 6 | 1 | 75.3 | 97.8 | 30 / 35 | 7736 |
| 7 | 1 | 75.5 | 97.5 | 30 / 35 | 7422 |
| 8 | 1 | 76.3 | 99.4 | 33 / 35 | 8213 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 129 | 90% |
| cre.Karolos 0.32 | 99 | 98% |
| stelo.RamTrackSurfer 1.2 | 15 | 93% |
| cw.megas.Blade 0.8 | 8 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6 | 100% |
| sample.Walls 1.0 | 6 | 100% |
| stelo.AreaTargetingBot 1.1 | 6 | 100% |

Hadur died in 27 of 280 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 17 | 63% | 120 |
| cre.Karolos 0.32 | 7 | 26% | 89 |
| stelo.RamTrackSurfer 1.2 | 2 | 7% | 28 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 4% | 7 |
| cw.megas.Blade 0.8 | 0 | 0% | 11 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 10 |
| sample.Walls 1.0 | 0 | 0% | 7 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 156402 melee ticks, 61647 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 45939 sent, 39772 reached their opponent, 11837 virtual hits (29.8% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 335 over 8 battles (41.9 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 87.1 | 150 / 280 | 2.16 | 18.9% | 41302 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.9% | 150 |
| rz.GlowBlowMelee 1.4 | 2.3 | 14.3% | 37 |
| florent.XSeries.X2 0.12 | 3.4 | 13.1% | 28 |
| davidalves.Phoenix 0.54 | 4.0 | 12.0% | 36 |
| pedersen.Ugluk 1.1.1 | 4.4 | 11.5% | 20 |
| oog.melee.Corsair 1.0 | 6.0 | 9.9% | 11 |
| stelo.SoJNanoMelee 1.1 | 7.4 | 5.5% | 0 |
| lunchie.Lunchbox 0.93 | 8.0 | 5.5% | 0 |
| as.FrankTheTank 1.3 | 9.1 | 4.7% | 0 |
| evd.X1 0.01 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 91.1 | 22 / 35 | 5177 |
| 2 | 1 | 67.9 | 84.4 | 15 / 35 | 5168 |
| 3 | 1 | 69.3 | 87.9 | 20 / 35 | 5276 |
| 4 | 1 | 69.5 | 89.2 | 18 / 35 | 5431 |
| 5 | 1 | 67.2 | 82.2 | 16 / 35 | 4789 |
| 6 | 1 | 68.4 | 84.1 | 18 / 35 | 5007 |
| 7 | 1 | 69.7 | 88.9 | 21 / 35 | 5304 |
| 8 | 1 | 69.4 | 88.9 | 20 / 35 | 5150 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 69 | 77% |
| florent.XSeries.X2 0.12 | 41 | 71% |
| davidalves.Phoenix 0.54 | 37 | 73% |
| pedersen.Ugluk 1.1.1 | 31 | 74% |
| oog.melee.Corsair 1.0 | 21 | 76% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 131 of 280 rounds, at a mean tick of 765. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 39 | 30% | 69 |
| rz.GlowBlowMelee 1.4 | 28 | 21% | 77 |
| davidalves.Phoenix 0.54 | 26 | 20% | 49 |
| pedersen.Ugluk 1.1.1 | 17 | 13% | 36 |
| oog.melee.Corsair 1.0 | 14 | 11% | 36 |
| lunchie.Lunchbox 0.93 | 2 | 2% | 7 |
| stelo.SoJNanoMelee 1.1 | 2 | 2% | 3 |
| evd.X1 0.01 | 2 | 2% | 1 |
| as.FrankTheTank 1.3 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 179954 melee ticks, 71246 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 66 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56752 sent, 50301 reached their opponent, 8958 virtual hits (17.8% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 350 over 8 battles (43.8 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 88.7 | 192 / 280 | 2.01 | 19.8% | 40424 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.8% | 192 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.4% | 26 |
| jdw.Hurricane 1.4 | 3.4 | 11.9% | 27 |
| voidious.micro.BlitzBat 1.05 | 3.4 | 12.4% | 12 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.4% | 8 |
| ds.Oo 2.2 | 6.3 | 8.4% | 8 |
| awesomeness.Elite 1.0 | 7.0 | 7.2% | 2 |
| adt.Ar2 1.1 | 7.4 | 7.2% | 5 |
| gjr.Cephalosporin 0.1 | 8.9 | 5.7% | 0 |
| amk.ChumbaMini 0.2 | 10.0 | 4.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 86.0 | 23 / 35 | 5033 |
| 2 | 1 | 69.9 | 88.3 | 22 / 35 | 5323 |
| 3 | 1 | 69.6 | 87.6 | 23 / 35 | 5127 |
| 4 | 1 | 69.1 | 86.3 | 23 / 35 | 5023 |
| 5 | 1 | 69.1 | 88.6 | 24 / 35 | 4740 |
| 6 | 1 | 72.0 | 95.9 | 30 / 35 | 5418 |
| 7 | 1 | 69.0 | 87.9 | 22 / 35 | 4714 |
| 8 | 1 | 70.1 | 89.2 | 25 / 35 | 5046 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 71 | 85% |
| jdw.Hurricane 1.4 | 54 | 87% |
| voidious.micro.BlitzBat 1.05 | 49 | 100% |
| ds.Oo 2.2 | 13 | 77% |
| awesomeness.Elite 1.0 | 11 | 91% |
| adt.Ar2 1.1 | 8 | 75% |
| gre.svman4.Morfeas 1.4.1 | 7 | 86% |
| gjr.Cephalosporin 0.1 | 4 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 616. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 22 | 25% | 74 |
| jdw.Hurricane 1.4 | 20 | 23% | 56 |
| voidious.micro.BlitzBat 1.05 | 16 | 18% | 47 |
| ds.Oo 2.2 | 9 | 10% | 29 |
| adt.Ar2 1.1 | 7 | 8% | 23 |
| awesomeness.Elite 1.0 | 7 | 8% | 19 |
| gre.svman4.Morfeas 1.4.1 | 5 | 6% | 21 |
| gjr.Cephalosporin 0.1 | 1 | 1% | 6 |
| amk.ChumbaMini 0.2 | 1 | 1% | 4 |

Posture (Hadur's M records, 266 rounds): 161442 melee ticks, 33549 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 46 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55281 sent, 49199 reached their opponent, 8478 virtual hits (17.2% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 359 over 8 battles (44.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 96.8 | 242 / 280 | 1.29 | 23.4% | 62746 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.4% | 242 |
| ak.Fermat 2.0 | 2.0 | 13.9% | 15 |
| lrem.Spectre 0.4.4 | 3.4 | 12.5% | 5 |
| shu.nitro.LENIN .T34 | 3.6 | 12.1% | 13 |
| js.PinBall 1.6 | 5.0 | 10.6% | 5 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.5% | 0 |
| gh.mini.GrubbmOne 1.0 | 7.4 | 7.0% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.6 | 6.6% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.6% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 0.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.0 | 98.4 | 33 / 35 | 7779 |
| 2 | 1 | 74.5 | 95.9 | 29 / 35 | 7679 |
| 3 | 1 | 74.8 | 97.8 | 31 / 35 | 7712 |
| 4 | 1 | 74.0 | 94.9 | 29 / 35 | 7837 |
| 5 | 1 | 74.7 | 96.8 | 29 / 35 | 7989 |
| 6 | 1 | 74.6 | 96.2 | 31 / 35 | 7838 |
| 7 | 1 | 75.0 | 97.8 | 30 / 35 | 7995 |
| 8 | 1 | 74.7 | 96.5 | 30 / 35 | 7917 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 94 | 94% |
| lrem.Spectre 0.4.4 | 67 | 97% |
| shu.nitro.LENIN .T34 | 61 | 97% |
| js.PinBall 1.6 | 19 | 84% |
| jaybot.adv.bots.JayBot 2.0 | 10 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 4 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 900. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 16 | 42% | 92 |
| js.PinBall 1.6 | 8 | 21% | 31 |
| shu.nitro.LENIN .T34 | 6 | 16% | 79 |
| lrem.Spectre 0.4.4 | 4 | 11% | 54 |
| jaybot.adv.bots.JayBot 2.0 | 3 | 8% | 12 |
| gh.mini.GrubbmOne 1.0 | 1 | 3% | 5 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 202388 melee ticks, 61354 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61881 sent, 55762 reached their opponent, 13077 virtual hits (23.5% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 85.4 | 201 / 280 | 2.31 | 19.8% | 46730 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.3 | 19.8% | 201 |
| mk.Alpha 0.2.1 | 1.9 | 14.3% | 48 |
| EH.Eagle 1.0.6 | 3.1 | 11.2% | 2 |
| sheldor.melee.nano.TestMelee 0.1 | 4.8 | 9.6% | 6 |
| techdude.kombat.FlamingKombat 1.5 | 5.4 | 9.0% | 4 |
| wee.Gem 1.8.4 | 6.3 | 8.6% | 15 |
| joe.ADinosaur 1.0 | 6.8 | 8.3% | 1 |
| throxbot.ThroxBot 0.1 | 6.9 | 8.0% | 2 |
| caimano.Furia_Ceca 0.22 | 8.8 | 7.0% | 1 |
| cs.Grudge 1.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.3 | 63.8 | 14 / 35 | 5398 |
| 2 | 1 | 71.6 | 94.6 | 29 / 35 | 5850 |
| 3 | 1 | 71.9 | 95.9 | 28 / 35 | 5826 |
| 4 | 1 | 70.8 | 93.0 | 27 / 35 | 5833 |
| 5 | 1 | 71.7 | 94.0 | 30 / 35 | 6042 |
| 6 | 1 | 73.3 | 97.8 | 32 / 35 | 6661 |
| 7 | 2 | 57.2 | 48.6 | 10 / 35 | 4758 |
| 8 | 1 | 72.7 | 95.9 | 31 / 35 | 6362 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 139 | 88% |
| EH.Eagle 1.0.6 | 37 | 100% |
| throxbot.ThroxBot 0.1 | 14 | 93% |
| techdude.kombat.FlamingKombat 1.5 | 12 | 92% |
| sheldor.melee.nano.TestMelee 0.1 | 8 | 100% |
| joe.ADinosaur 1.0 | 4 | 100% |
| wee.Gem 1.8.4 | 4 | 100% |
| caimano.Furia_Ceca 0.22 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 531. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 25 | 32% | 114 |
| cs.Grudge 1.0 | 19 | 24% | 20 |
| EH.Eagle 1.0.6 | 8 | 10% | 52 |
| throxbot.ThroxBot 0.1 | 6 | 8% | 19 |
| joe.ADinosaur 1.0 | 6 | 8% | 9 |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 6% | 24 |
| wee.Gem 1.8.4 | 5 | 6% | 15 |
| caimano.Furia_Ceca 0.22 | 4 | 5% | 7 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 1% | 20 |

Posture (Hadur's M records, 266 rounds): 155274 melee ticks, 47705 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 49 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 50043 sent, 44058 reached their opponent, 9784 virtual hits (22.2% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 357 over 8 battles (44.6 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 92.7 | 212 / 280 | 1.66 | 20.5% | 41552 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.5% | 212 |
| kid.test.NightFox .2 | 2.0 | 14.5% | 30 |
| uji.Antique 1.0 | 3.4 | 11.4% | 18 |
| pfvicm.Sobieski 7.2.3b | 4.3 | 10.4% | 1 |
| qohnil.blot.BlotBot 3.61 | 4.4 | 10.3% | 11 |
| amk.ChumbaWumba 0.3 | 6.4 | 8.6% | 5 |
| ahr.ice.Ice 1.0.2 | 6.6 | 8.3% | 3 |
| matt.advanced.Katana 1.0 | 8.8 | 5.8% | 0 |
| stelo.Lifestealer 1.0 | 9.1 | 5.2% | 0 |
| stelo.PianistNano 1.2 | 9.1 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 93.7 | 26 / 35 | 5082 |
| 2 | 1 | 70.2 | 92.1 | 25 / 35 | 5068 |
| 3 | 1 | 70.8 | 92.4 | 28 / 35 | 5355 |
| 4 | 1 | 70.9 | 92.7 | 28 / 35 | 5140 |
| 5 | 1 | 69.9 | 90.8 | 24 / 35 | 5143 |
| 6 | 1 | 71.6 | 96.5 | 28 / 35 | 5521 |
| 7 | 1 | 71.2 | 93.0 | 29 / 35 | 5344 |
| 8 | 1 | 69.6 | 90.5 | 24 / 35 | 4899 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 124 | 94% |
| uji.Antique 1.0 | 58 | 88% |
| pfvicm.Sobieski 7.2.3b | 13 | 92% |
| amk.ChumbaWumba 0.3 | 12 | 92% |
| qohnil.blot.BlotBot 3.61 | 12 | 92% |
| ahr.ice.Ice 1.0.2 | 8 | 88% |
| stelo.PianistNano 1.2 | 2 | 100% |
| matt.advanced.Katana 1.0 | 2 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 655. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 19 | 28% | 75 |
| pfvicm.Sobieski 7.2.3b | 13 | 19% | 34 |
| kid.test.NightFox .2 | 12 | 18% | 66 |
| amk.ChumbaWumba 0.3 | 12 | 18% | 24 |
| qohnil.blot.BlotBot 3.61 | 5 | 7% | 35 |
| ahr.ice.Ice 1.0.2 | 5 | 7% | 27 |
| matt.advanced.Katana 1.0 | 1 | 1% | 7 |
| stelo.Lifestealer 1.0 | 1 | 1% | 5 |
| stelo.PianistNano 1.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 167072 melee ticks, 47524 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 58 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54008 sent, 47986 reached their opponent, 7551 virtual hits (15.7% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 298 over 8 battles (37.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 91.8 | 190 / 280 | 1.74 | 21.3% | 48471 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.3% | 190 |
| zyx.mega.YersiniaPestis 3.1 | 2.4 | 15.0% | 44 |
| deewiant.Anomaly 0.2 | 2.6 | 14.4% | 35 |
| myl.micro.Troodon 1.10 | 4.3 | 11.7% | 5 |
| jok.PheonixM 0.1.2 | 4.8 | 11.0% | 6 |
| ph.melee.ArcherME 0.3 | 6.0 | 7.8% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.4 | 6.0% | 0 |
| DBall.Anarchy 0.1 | 7.8 | 5.3% | 0 |
| ap.Frederick 1.1 | 9.1 | 4.3% | 0 |
| jangs.ns51 1.0 | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 94.0 | 27 / 35 | 6143 |
| 2 | 1 | 72.0 | 88.6 | 22 / 35 | 6494 |
| 3 | 1 | 72.3 | 92.4 | 23 / 35 | 6029 |
| 4 | 1 | 72.5 | 93.7 | 27 / 35 | 5905 |
| 5 | 1 | 70.8 | 88.3 | 18 / 35 | 5711 |
| 6 | 1 | 73.8 | 96.8 | 30 / 35 | 6310 |
| 7 | 1 | 71.2 | 88.6 | 21 / 35 | 5770 |
| 8 | 1 | 72.3 | 92.1 | 22 / 35 | 6109 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 99 | 85% |
| zyx.mega.YersiniaPestis 3.1 | 76 | 83% |
| jok.PheonixM 0.1.2 | 22 | 100% |
| myl.micro.Troodon 1.10 | 21 | 90% |
| ph.melee.ArcherME 0.3 | 1 | 100% |
| ap.Frederick 1.1 | 1 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 39 | 43% | 120 |
| zyx.mega.YersiniaPestis 3.1 | 27 | 30% | 92 |
| myl.micro.Troodon 1.10 | 11 | 12% | 28 |
| jok.PheonixM 0.1.2 | 10 | 11% | 28 |
| fullsail.TimbotNoPrediction 1.0 | 2 | 2% | 3 |
| DBall.Anarchy 0.1 | 1 | 1% | 3 |
| jangs.ns51 1.0 | 1 | 1% | 1 |
| ph.melee.ArcherME 0.3 | 0 | 0% | 5 |

Posture (Hadur's M records, 266 rounds): 210469 melee ticks, 93068 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66029 sent, 60024 reached their opponent, 9432 virtual hits (15.7% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 270 over 8 battles (33.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 83.3 | 126 / 280 | 2.33 | 20.1% | 41607 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.1% | 126 |
| darkcanuck.B26354 1.06 | 2.4 | 15.3% | 65 |
| oog.melee.Capulet 1.2 | 3.1 | 14.3% | 43 |
| stelo.PastFuture 2.3.2 | 3.5 | 14.0% | 24 |
| intruder.PrairieWolf 2.61 | 5.3 | 9.5% | 12 |
| tripphippy.Alice 1.1 | 6.8 | 8.4% | 3 |
| ntc.Opposite 1.5 | 6.9 | 8.2% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.1 | 7.3% | 7 |
| GarmBox.Anger 1.0 | 9.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 83.2 | 14 / 35 | 5634 |
| 2 | 1 | 68.9 | 86.8 | 17 / 35 | 5111 |
| 3 | 1 | 67.1 | 80.0 | 14 / 35 | 5062 |
| 4 | 1 | 69.3 | 83.9 | 17 / 35 | 5586 |
| 5 | 1 | 68.1 | 83.9 | 18 / 35 | 5004 |
| 6 | 1 | 66.5 | 79.6 | 13 / 35 | 4853 |
| 7 | 1 | 69.1 | 87.1 | 17 / 35 | 5442 |
| 8 | 1 | 67.5 | 82.1 | 16 / 35 | 4915 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 74 | 69% |
| oog.melee.Capulet 1.2 | 49 | 67% |
| stelo.PastFuture 2.3.2 | 29 | 72% |
| intruder.PrairieWolf 2.61 | 12 | 67% |
| tripphippy.Alice 1.1 | 7 | 86% |
| fowl3628800.LightningBolt 2.6.0 | 7 | 86% |
| ntc.Opposite 1.5 | 1 | 100% |

Hadur died in 154 of 280 rounds, at a mean tick of 920. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 47 | 31% | 92 |
| stelo.PastFuture 2.3.2 | 34 | 22% | 56 |
| oog.melee.Capulet 1.2 | 30 | 19% | 67 |
| intruder.PrairieWolf 2.61 | 14 | 9% | 23 |
| fowl3628800.LightningBolt 2.6.0 | 13 | 8% | 17 |
| tripphippy.Alice 1.1 | 11 | 7% | 17 |
| ntc.Opposite 1.5 | 5 | 3% | 8 |

Posture (Hadur's M records, 267 rounds): 206292 melee ticks, 68029 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 48 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57984 sent, 52336 reached their opponent, 9357 virtual hits (17.9% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 384 over 8 battles (48.0 per battle, most in one battle 73). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 85.4 | 126 / 280 | 2.31 | 18.3% | 39155 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.3 | 18.3% | 126 |
| abc.Shadow 3.84i | 1.8 | 17.3% | 92 |
| gh.mini.Griezel 0.2 | 3.1 | 13.0% | 48 |
| d414.nano.Quantum 1.0.0 | 4.4 | 11.2% | 5 |
| spinnercat.micro.Tyger 0.1 | 4.5 | 10.8% | 7 |
| gh.nano.Grofvuil 0.2 | 6.0 | 7.8% | 2 |
| timmit.nano.TimDog 0.33 | 7.3 | 6.4% | 1 |
| fm.mammillarias 1.3 | 8.5 | 5.5% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 5.1% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.3 | 83.8 | 12 / 35 | 4750 |
| 2 | 1 | 69.3 | 89.8 | 15 / 35 | 5185 |
| 3 | 1 | 68.3 | 86.3 | 15 / 35 | 4888 |
| 4 | 1 | 68.0 | 84.1 | 14 / 35 | 4945 |
| 5 | 2 | 66.6 | 80.3 | 13 / 35 | 4496 |
| 6 | 1 | 69.0 | 86.7 | 19 / 35 | 5038 |
| 7 | 1 | 69.2 | 88.9 | 20 / 35 | 4899 |
| 8 | 1 | 68.0 | 83.5 | 18 / 35 | 4954 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 106 | 65% |
| gh.mini.Griezel 0.2 | 48 | 69% |
| d414.nano.Quantum 1.0.0 | 12 | 92% |
| spinnercat.micro.Tyger 0.1 | 10 | 80% |
| Gecko.ultimateGeckoBot 1.0 | 2 | 100% |
| gh.nano.Grofvuil 0.2 | 2 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 100% |

Hadur died in 154 of 280 rounds, at a mean tick of 869. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 74 | 48% | 141 |
| gh.mini.Griezel 0.2 | 39 | 25% | 71 |
| spinnercat.micro.Tyger 0.1 | 16 | 10% | 18 |
| d414.nano.Quantum 1.0.0 | 11 | 7% | 23 |
| gh.nano.Grofvuil 0.2 | 5 | 3% | 9 |
| timmit.nano.TimDog 0.33 | 4 | 3% | 7 |
| tlp.ThreeLeggedPig 1 | 3 | 2% | 5 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 5 |
| fm.mammillarias 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 197773 melee ticks, 64276 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 60611 sent, 54412 reached their opponent, 8905 virtual hits (16.4% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 416 over 8 battles (52.0 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 92.7 | 214 / 280 | 1.66 | 20.6% | 46008 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.6% | 214 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.3% | 27 |
| apc.botM 3.0 | 3.3 | 11.5% | 21 |
| lxx.ConceptA 0.8 | 4.4 | 10.1% | 2 |
| vjik.UnViolation 1.1 | 5.0 | 9.2% | 9 |
| bayen.UbaMicro 1.4 | 5.8 | 8.8% | 5 |
| panzer.Panzer 0.2 | 7.1 | 7.5% | 0 |
| yk.JahMicro 1.0 | 7.8 | 7.0% | 2 |
| conscience.Electron 1.3g | 8.8 | 6.4% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 93.3 | 26 / 35 | 5837 |
| 2 | 1 | 71.1 | 94.9 | 28 / 35 | 5861 |
| 3 | 1 | 70.2 | 91.7 | 24 / 35 | 5774 |
| 4 | 1 | 70.4 | 92.4 | 28 / 35 | 5563 |
| 5 | 1 | 72.3 | 94.9 | 30 / 35 | 6330 |
| 6 | 1 | 71.5 | 94.9 | 28 / 35 | 5872 |
| 7 | 1 | 68.0 | 86.3 | 23 / 35 | 5012 |
| 8 | 1 | 70.8 | 92.7 | 27 / 35 | 5759 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 142 | 88% |
| apc.botM 3.0 | 38 | 82% |
| lxx.ConceptA 0.8 | 18 | 94% |
| bayen.UbaMicro 1.4 | 17 | 88% |
| vjik.UnViolation 1.1 | 9 | 78% |
| yk.JahMicro 1.0 | 7 | 100% |
| panzer.Panzer 0.2 | 5 | 100% |
| donjezza.Jezza 1.0 | 4 | 100% |
| conscience.Electron 1.3g | 3 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 712. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 20 | 30% | 122 |
| lxx.ConceptA 0.8 | 15 | 22% | 29 |
| apc.botM 3.0 | 10 | 15% | 48 |
| bayen.UbaMicro 1.4 | 8 | 12% | 17 |
| yk.JahMicro 1.0 | 5 | 7% | 12 |
| vjik.UnViolation 1.1 | 4 | 6% | 32 |
| conscience.Electron 1.3g | 2 | 3% | 10 |
| panzer.Panzer 0.2 | 2 | 3% | 6 |
| donjezza.Jezza 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 158186 melee ticks, 65471 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51687 sent, 45693 reached their opponent, 8589 virtual hits (18.8% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 364 over 8 battles (45.5 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 91.3 | 187 / 280 | 1.78 | 20.9% | 47694 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.9% | 187 |
| maribo.Quester 0.3 | 2.0 | 15.5% | 43 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 12.6% | 22 |
| gre.svman4.Leonidas 1.3.2 | 4.3 | 10.8% | 10 |
| labg.Cataclysm 2.05 | 4.8 | 10.4% | 15 |
| baal.nano.N 1.42 | 6.4 | 8.5% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.5 | 8.3% | 3 |
| zyx.micro.Ant 1.1 | 8.4 | 5.2% | 0 |
| sanja.First 0.1 | 8.6 | 4.8% | 1 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 92.4 | 23 / 35 | 5992 |
| 2 | 1 | 71.8 | 94.0 | 26 / 35 | 5783 |
| 3 | 1 | 72.2 | 92.7 | 22 / 35 | 6291 |
| 4 | 1 | 71.5 | 90.5 | 24 / 35 | 5995 |
| 5 | 1 | 71.4 | 89.2 | 25 / 35 | 5982 |
| 6 | 1 | 71.9 | 90.5 | 25 / 35 | 5993 |
| 7 | 1 | 71.7 | 91.7 | 20 / 35 | 5959 |
| 8 | 1 | 71.0 | 89.5 | 22 / 35 | 5699 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 89 | 84% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 56 | 82% |
| gre.svman4.Leonidas 1.3.2 | 38 | 97% |
| labg.Cataclysm 2.05 | 21 | 81% |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 86% |
| baal.nano.N 1.42 | 3 | 100% |
| sanja.First 0.1 | 2 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 97 of 280 rounds, at a mean tick of 981. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 38 | 39% | 125 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 15 | 15% | 58 |
| gre.svman4.Leonidas 1.3.2 | 15 | 15% | 33 |
| labg.Cataclysm 2.05 | 12 | 12% | 28 |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 10% | 15 |
| baal.nano.N 1.42 | 5 | 5% | 13 |
| zyx.micro.Ant 1.1 | 1 | 1% | 5 |
| sanja.First 0.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 224296 melee ticks, 78483 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 57 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68032 sent, 61891 reached their opponent, 9369 virtual hits (15.1% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 308 over 8 battles (38.5 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 91.6 | 176 / 280 | 1.76 | 20.7% | 51500 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.7% | 176 |
| kid.Gladiator .7.2 | 2.3 | 15.9% | 38 |
| stelo.Spread 0.9 | 2.8 | 15.1% | 49 |
| jcs.Seth 1.8 | 4.3 | 11.2% | 15 |
| tcf.Reach 3 | 4.8 | 10.8% | 3 |
| cli.Dancer 1.1 | 6.0 | 8.7% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 6.9% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 5.1% | 1 |
| sample.VelociRobot 1.0 | 9.1 | 3.0% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 94.9 | 26 / 35 | 6897 |
| 2 | 1 | 70.2 | 86.3 | 18 / 35 | 5990 |
| 3 | 1 | 71.4 | 89.5 | 21 / 35 | 6222 |
| 4 | 1 | 72.2 | 91.4 | 21 / 35 | 6611 |
| 5 | 1 | 71.7 | 92.4 | 22 / 35 | 6161 |
| 6 | 1 | 71.5 | 91.4 | 19 / 35 | 6191 |
| 7 | 1 | 72.9 | 94.0 | 27 / 35 | 6688 |
| 8 | 1 | 72.2 | 92.7 | 22 / 35 | 6740 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 103 | 83% |
| stelo.Spread 0.9 | 71 | 79% |
| jcs.Seth 1.8 | 33 | 70% |
| tcf.Reach 3 | 7 | 71% |
| ratosh.Wesco 1.4 | 6 | 100% |
| amk.Punbot.Punbot 0.01 | 2 | 50% |

Hadur died in 106 of 280 rounds, at a mean tick of 1096. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 43 | 41% | 116 |
| stelo.Spread 0.9 | 27 | 25% | 82 |
| jcs.Seth 1.8 | 20 | 19% | 45 |
| tcf.Reach 3 | 7 | 7% | 20 |
| ratosh.Wesco 1.4 | 3 | 3% | 7 |
| cli.Dancer 1.1 | 1 | 1% | 7 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 1 |
| sample.RamFire 1.0 | 1 | 1% | 1 |
| sample.VelociRobot 1.0 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 217918 melee ticks, 114488 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 57 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 64533 sent, 58353 reached their opponent, 10037 virtual hits (17.2% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 316 over 8 battles (39.5 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 86.5 | 107 / 280 | 2.22 | 17.8% | 36552 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.7% | 151 |
| hadur117.Hadur 3.27aa | 1.8 | 17.8% | 107 |
| gh.mini.Gruwel 0.9 | 3.3 | 12.4% | 13 |
| rz.HawkOnFire 0.1 | 4.4 | 11.4% | 2 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.4 | 11.2% | 8 |
| wit.Chuliath 1.0 | 6.3 | 6.9% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.2% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.3 | 5.7% | 0 |
| dans.Cinnamon 1.2 | 9.3 | 4.7% | 0 |
| stelo.MyAgileRobot 0.2 | 9.3 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.9 | 85.1 | 12 / 35 | 4421 |
| 2 | 2 | 67.4 | 86.7 | 12 / 35 | 4373 |
| 3 | 2 | 66.8 | 84.1 | 12 / 35 | 4325 |
| 4 | 1 | 68.4 | 89.2 | 15 / 35 | 4537 |
| 5 | 1 | 69.3 | 90.5 | 18 / 35 | 4894 |
| 6 | 2 | 66.7 | 83.8 | 12 / 35 | 4473 |
| 7 | 2 | 68.8 | 87.3 | 17 / 35 | 4871 |
| 8 | 2 | 67.2 | 85.1 | 9 / 35 | 4658 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 126 | 45% |
| gh.mini.Gruwel 0.9 | 22 | 77% |
| rz.HawkOnFire 0.1 | 16 | 94% |
| dmh.robocode.robot.BlackDeath 9.2 | 16 | 88% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 100% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 175 of 280 rounds, at a mean tick of 1023. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 110 | 63% | 168 |
| dmh.robocode.robot.BlackDeath 9.2 | 23 | 13% | 39 |
| gh.mini.Gruwel 0.9 | 19 | 11% | 36 |
| rz.HawkOnFire 0.1 | 12 | 7% | 19 |
| wit.Chuliath 1.0 | 4 | 2% | 7 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 2% | 7 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 191266 melee ticks, 126245 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 56559 sent, 50183 reached their opponent, 7445 virtual hits (14.8% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 421 over 8 battles (52.6 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 96.0 | 239 / 280 | 1.36 | 22.9% | 55411 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.9% | 239 |
| alpha.RainingFire 1.0 | 2.3 | 12.3% | 6 |
| bzdp.Pansy 2.1 | 3.0 | 12.0% | 17 |
| mz.Cork 0.1 | 4.6 | 10.6% | 7 |
| bvh.micro.Freya 0.3 | 5.0 | 10.8% | 8 |
| m3thos.Eva02 0.7.1 | 5.8 | 10.1% | 1 |
| bvh.mini.Fenrir 0.39 | 6.4 | 9.8% | 4 |
| dl.BetterWalls 1.0 | 8.3 | 4.4% | 0 |
| sample.MyFirstRobot 1.0 | 9.4 | 3.4% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.4 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 97.1 | 30 / 35 | 7158 |
| 2 | 1 | 73.5 | 95.6 | 28 / 35 | 6931 |
| 3 | 1 | 73.9 | 95.2 | 31 / 35 | 7124 |
| 4 | 1 | 73.4 | 96.5 | 28 / 35 | 6665 |
| 5 | 1 | 74.1 | 98.1 | 32 / 35 | 6699 |
| 6 | 1 | 73.7 | 94.6 | 29 / 35 | 7049 |
| 7 | 1 | 72.8 | 92.1 | 27 / 35 | 6823 |
| 8 | 1 | 74.6 | 98.7 | 34 / 35 | 6962 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 61 | 93% |
| bvh.micro.Freya 0.3 | 55 | 91% |
| alpha.RainingFire 1.0 | 51 | 96% |
| mz.Cork 0.1 | 38 | 92% |
| m3thos.Eva02 0.7.1 | 28 | 100% |
| bvh.mini.Fenrir 0.39 | 21 | 95% |

Hadur died in 42 of 280 rounds, at a mean tick of 809. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bzdp.Pansy 2.1 | 9 | 21% | 63 |
| mz.Cork 0.1 | 9 | 21% | 48 |
| bvh.micro.Freya 0.3 | 9 | 21% | 43 |
| alpha.RainingFire 1.0 | 5 | 12% | 56 |
| bvh.mini.Fenrir 0.39 | 5 | 12% | 21 |
| m3thos.Eva02 0.7.1 | 4 | 10% | 38 |
| dl.BetterWalls 1.0 | 0 | 0% | 4 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 3 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 185605 melee ticks, 56728 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 60637 sent, 54643 reached their opponent, 11496 virtual hits (21.0% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 410 over 8 battles (51.3 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 90.1 | 218 / 280 | 1.89 | 20.3% | 51636 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.3% | 218 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.8 | 10.3% | 7 |
| germ.TheMind .2 | 3.4 | 9.9% | 8 |
| EBBU.Sim2 1.02 | 5.4 | 9.3% | 4 |
| stelo.UntouchableNano 1.3 | 5.8 | 9.1% | 11 |
| agrach.Dalek 1.0 | 6.0 | 8.9% | 11 |
| lmk.ACPFinal 0.1 | 6.1 | 8.9% | 9 |
| mn.nano.perceptual.Impact 1.3.0 | 6.6 | 8.6% | 1 |
| mb.Beast 0.1 | 8.4 | 7.8% | 6 |
| skm.Ryubot 1.0 | 9.6 | 6.9% | 5 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 90.2 | 26 / 35 | 6576 |
| 2 | 1 | 69.8 | 89.5 | 29 / 35 | 6395 |
| 3 | 1 | 70.4 | 92.1 | 29 / 35 | 6411 |
| 4 | 1 | 68.9 | 88.6 | 26 / 35 | 6220 |
| 5 | 1 | 71.3 | 94.9 | 29 / 35 | 6747 |
| 6 | 1 | 71.1 | 94.0 | 30 / 35 | 6672 |
| 7 | 1 | 67.8 | 84.1 | 23 / 35 | 6326 |
| 8 | 1 | 69.2 | 87.6 | 26 / 35 | 6289 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 50 | 88% |
| com.syncleus.robocode.Dreadnaught 0.1 | 32 | 97% |
| germ.TheMind .2 | 32 | 100% |
| lmk.ACPFinal 0.1 | 29 | 97% |
| agrach.Dalek 1.0 | 28 | 93% |
| EBBU.Sim2 1.02 | 22 | 100% |
| mb.Beast 0.1 | 21 | 100% |
| skm.Ryubot 1.0 | 11 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 75% |

Hadur died in 64 of 280 rounds, at a mean tick of 429. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 15 | 23% | 28 |
| com.syncleus.robocode.Dreadnaught 0.1 | 10 | 16% | 48 |
| agrach.Dalek 1.0 | 10 | 16% | 45 |
| stelo.UntouchableNano 1.3 | 9 | 14% | 36 |
| lmk.ACPFinal 0.1 | 9 | 14% | 33 |
| germ.TheMind .2 | 4 | 6% | 32 |
| EBBU.Sim2 1.02 | 4 | 6% | 29 |
| mb.Beast 0.1 | 2 | 3% | 19 |
| skm.Ryubot 1.0 | 1 | 2% | 5 |

Posture (Hadur's M records, 269 rounds): 123086 melee ticks, 30167 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 45 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 40459 sent, 34526 reached their opponent, 10185 virtual hits (29.5% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 348 over 8 battles (43.5 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.7 | 197 / 280 | 1.75 | 20.6% | 47986 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.6% | 197 |
| justin.Mallais 14.0 | 2.0 | 15.0% | 49 |
| bvh.mini.Freya 0.55 | 3.0 | 12.5% | 5 |
| bts.mega.Gnarly 1.4 | 4.6 | 10.7% | 14 |
| kdf.KoulDestroyer 1.0 | 4.9 | 10.5% | 9 |
| cs.Wren 1.0 | 5.5 | 9.9% | 3 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.1 | 7.1% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 5.8% | 2 |
| matt.UnderDark3 2.4.34 | 9.3 | 4.2% | 1 |
| bzdp.BoxCar 2.0 | 9.6 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 90.5 | 22 / 35 | 5511 |
| 2 | 1 | 69.2 | 84.8 | 21 / 35 | 5652 |
| 3 | 1 | 72.1 | 93.3 | 25 / 35 | 6501 |
| 4 | 1 | 73.0 | 96.2 | 31 / 35 | 6396 |
| 5 | 1 | 70.9 | 91.4 | 23 / 35 | 5813 |
| 6 | 1 | 71.2 | 93.7 | 23 / 35 | 5782 |
| 7 | 1 | 72.0 | 93.7 | 28 / 35 | 6389 |
| 8 | 1 | 70.9 | 90.2 | 24 / 35 | 5942 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 112 | 85% |
| bvh.mini.Freya 0.55 | 39 | 95% |
| bts.mega.Gnarly 1.4 | 28 | 89% |
| kdf.KoulDestroyer 1.0 | 27 | 93% |
| cs.Wren 1.0 | 12 | 92% |
| matt.UnderDark3 2.4.34 | 3 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 747. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 27 | 33% | 117 |
| bvh.mini.Freya 0.55 | 17 | 20% | 43 |
| kdf.KoulDestroyer 1.0 | 17 | 20% | 32 |
| bts.mega.Gnarly 1.4 | 15 | 18% | 53 |
| cs.Wren 1.0 | 2 | 2% | 18 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 2% | 6 |
| matt.UnderDark3 2.4.34 | 2 | 2% | 3 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 1% | 8 |

Posture (Hadur's M records, 264 rounds): 176422 melee ticks, 53776 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55513 sent, 48916 reached their opponent, 9972 virtual hits (20.4% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 95.1 | 220 / 280 | 1.39 | 24.6% | 55341 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 24.6% | 220 |
| bvh.fry.Freya 0.82 | 2.0 | 16.3% | 13 |
| az.Ololobot 0.2.4 | 3.0 | 13.8% | 41 |
| winamp32.micro.MicroMacro 1.0 | 4.1 | 9.5% | 2 |
| gimp.GimpBot 0.1 | 5.5 | 8.5% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.8 | 8.4% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.8 | 7.4% | 3 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.4 | 5.7% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.5 | 5.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 94.6 | 25 / 35 | 6857 |
| 2 | 1 | 74.0 | 97.5 | 32 / 35 | 7138 |
| 3 | 1 | 73.1 | 94.6 | 26 / 35 | 7056 |
| 4 | 1 | 72.5 | 92.9 | 26 / 35 | 6881 |
| 5 | 1 | 72.7 | 94.6 | 26 / 35 | 6964 |
| 6 | 1 | 72.9 | 94.3 | 28 / 35 | 6817 |
| 7 | 1 | 72.4 | 93.9 | 25 / 35 | 6858 |
| 8 | 1 | 73.8 | 98.2 | 32 / 35 | 6770 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 116 | 95% |
| az.Ololobot 0.2.4 | 113 | 72% |
| winamp32.micro.MicroMacro 1.0 | 14 | 100% |
| gimp.GimpBot 0.1 | 6 | 83% |
| stelo.SoRobotNanoMelee 1.2 | 6 | 100% |
| apollokidd.ApolloKidd 0.9 | 3 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 1201. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 33 | 55% | 126 |
| bvh.fry.Freya 0.82 | 16 | 27% | 84 |
| winamp32.micro.MicroMacro 1.0 | 5 | 8% | 29 |
| apollokidd.ApolloKidd 0.9 | 2 | 3% | 6 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 3% | 6 |
| gimp.GimpBot 0.1 | 1 | 2% | 15 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 2% | 7 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 199133 melee ticks, 105042 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55891 sent, 50562 reached their opponent, 10024 virtual hits (19.8% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 397 over 8 battles (49.6 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.6 | 216 / 280 | 1.48 | 22.2% | 52376 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.2% | 216 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.2% | 22 |
| kano.gamma.KanoGamma 1.8 | 3.3 | 12.1% | 13 |
| Polkwane.SmashMelee 1.0 | 4.6 | 10.6% | 11 |
| mz.AntiGrav 1.0 | 4.6 | 10.6% | 4 |
| stelo.Randomness 1.0 | 5.8 | 9.2% | 10 |
| alpha.BlackIce 1.0 | 6.9 | 8.6% | 4 |
| amk.superstrike.SuperStrike 0.3 | 7.9 | 6.4% | 0 |
| sample.Corners 1.0 | 9.5 | 2.8% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.5 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 94.0 | 25 / 35 | 6526 |
| 2 | 1 | 73.1 | 95.6 | 26 / 35 | 6404 |
| 3 | 1 | 72.7 | 93.7 | 28 / 35 | 6246 |
| 4 | 1 | 72.7 | 94.3 | 26 / 35 | 6375 |
| 5 | 1 | 73.3 | 95.2 | 27 / 35 | 6770 |
| 6 | 1 | 72.8 | 92.1 | 28 / 35 | 6439 |
| 7 | 1 | 73.6 | 97.1 | 28 / 35 | 6750 |
| 8 | 1 | 73.9 | 95.2 | 28 / 35 | 6866 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 92 | 90% |
| kano.gamma.KanoGamma 1.8 | 61 | 84% |
| mz.AntiGrav 1.0 | 30 | 100% |
| Polkwane.SmashMelee 1.0 | 29 | 97% |
| stelo.Randomness 1.0 | 27 | 74% |
| alpha.BlackIce 1.0 | 4 | 75% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 872. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 21 | 33% | 72 |
| kano.gamma.KanoGamma 1.8 | 16 | 25% | 83 |
| stelo.Randomness 1.0 | 12 | 19% | 40 |
| alpha.BlackIce 1.0 | 6 | 9% | 17 |
| Polkwane.SmashMelee 1.0 | 4 | 6% | 24 |
| mz.AntiGrav 1.0 | 3 | 5% | 32 |
| amk.superstrike.SuperStrike 0.3 | 2 | 3% | 4 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 4 |
| sample.Corners 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 194709 melee ticks, 57924 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 159 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 159 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 60781 sent, 54547 reached their opponent, 11391 virtual hits (20.9% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 259 over 8 battles (32.4 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.6 | 164 / 280 | 2.03 | 19.4% | 42154 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.4% | 164 |
| eem.EvBotNG v12.8 | 2.0 | 15.8% | 80 |
| lessonz.robocode.Oz 0.5.0 | 3.5 | 12.8% | 19 |
| ary.Swarm 1.1 | 3.8 | 12.7% | 6 |
| simonton.nano.MeleeSeed 1.8 | 4.8 | 11.1% | 9 |
| shrub.Silver v048 | 6.0 | 8.6% | 2 |
| zyx.nano.Ant 1.1 | 7.0 | 7.4% | 0 |
| stelo.Mirror 1.1 | 8.4 | 5.0% | 1 |
| jsal.Jsalbot 1.0 | 8.6 | 5.0% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 81.0 | 13 / 35 | 5175 |
| 2 | 1 | 68.6 | 85.4 | 18 / 35 | 5039 |
| 3 | 1 | 71.5 | 93.7 | 23 / 35 | 5643 |
| 4 | 1 | 71.1 | 92.1 | 22 / 35 | 5564 |
| 5 | 1 | 70.5 | 90.5 | 22 / 35 | 5117 |
| 6 | 1 | 70.9 | 90.8 | 22 / 35 | 5361 |
| 7 | 1 | 68.3 | 84.8 | 21 / 35 | 4722 |
| 8 | 1 | 70.8 | 90.8 | 23 / 35 | 5533 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 113 | 65% |
| ary.Swarm 1.1 | 40 | 95% |
| lessonz.robocode.Oz 0.5.0 | 35 | 83% |
| simonton.nano.MeleeSeed 1.8 | 20 | 95% |
| shrub.Silver v048 | 4 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 959. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 61 | 52% | 132 |
| lessonz.robocode.Oz 0.5.0 | 20 | 17% | 43 |
| ary.Swarm 1.1 | 17 | 15% | 46 |
| simonton.nano.MeleeSeed 1.8 | 13 | 11% | 37 |
| shrub.Silver v048 | 2 | 2% | 8 |
| jsal.Jsalbot 1.0 | 1 | 1% | 7 |
| zyx.nano.Ant 1.1 | 1 | 1% | 2 |
| acogdev.alpha 0.2 | 1 | 1% | 2 |
| stelo.Mirror 1.1 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 195354 melee ticks, 85221 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 66 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61057 sent, 54614 reached their opponent, 8436 virtual hits (15.4% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 328 over 8 battles (41.0 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 93.8 | 222 / 280 | 1.56 | 22.4% | 59270 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.4% | 222 |
| wompi.Wallaby 5.1 | 2.1 | 14.9% | 31 |
| maribo.mini.MiniQuester 0.1 | 3.1 | 13.4% | 13 |
| ara.Shera 0.88 | 3.8 | 12.1% | 14 |
| amz.NanoClone 1.41 | 5.1 | 8.9% | 0 |
| dsw.StaticD 1.0 | 6.4 | 6.8% | 0 |
| maribo.IotaCT 1.1 | 7.0 | 6.5% | 1 |
| stelo.MirrorMicro 1.0 | 8.1 | 5.6% | 0 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.6% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.0 | 27 / 35 | 7345 |
| 2 | 1 | 74.3 | 96.5 | 30 / 35 | 7747 |
| 3 | 1 | 72.4 | 89.2 | 25 / 35 | 7423 |
| 4 | 1 | 71.8 | 89.8 | 26 / 35 | 6930 |
| 5 | 1 | 74.0 | 96.5 | 31 / 35 | 7540 |
| 6 | 1 | 75.0 | 98.1 | 32 / 35 | 8046 |
| 7 | 1 | 71.6 | 91.1 | 22 / 35 | 6714 |
| 8 | 1 | 73.6 | 95.2 | 29 / 35 | 7525 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 138 | 93% |
| maribo.mini.MiniQuester 0.1 | 63 | 97% |
| ara.Shera 0.88 | 34 | 82% |
| dsw.StaticD 1.0 | 3 | 100% |
| mme.NikeEnhanced 2.0 | 1 | 100% |
| amz.NanoClone 1.41 | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 892. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 25 | 42% | 124 |
| ara.Shera 0.88 | 15 | 25% | 56 |
| maribo.mini.MiniQuester 0.1 | 9 | 15% | 70 |
| amz.NanoClone 1.41 | 4 | 7% | 8 |
| mme.NikeEnhanced 2.0 | 3 | 5% | 6 |
| stelo.MirrorMicro 1.0 | 2 | 3% | 7 |
| maribo.IotaCT 1.1 | 1 | 2% | 1 |
| dsw.StaticD 1.0 | 0 | 0% | 6 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 200096 melee ticks, 64090 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 61393 sent, 55410 reached their opponent, 12004 virtual hits (21.7% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 83.5 | 96 / 280 | 2.49 | 17.9% | 41201 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.5% | 151 |
| hadur117.Hadur 3.27aa | 2.0 | 17.9% | 96 |
| brainfade.melee.Dusk 0.44 | 3.0 | 12.6% | 25 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.5% | 4 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.4% | 4 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.5% | 0 |
| mz.NanoGod 2.02 | 7.3 | 7.5% | 0 |
| jab.DiamondStealer 5 | 7.6 | 7.4% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.6 | 88.3 | 13 / 35 | 5142 |
| 2 | 2 | 68.3 | 82.9 | 10 / 35 | 5039 |
| 3 | 2 | 68.2 | 80.0 | 10 / 35 | 5068 |
| 4 | 2 | 67.1 | 79.4 | 12 / 35 | 4521 |
| 5 | 2 | 68.7 | 81.9 | 13 / 35 | 5386 |
| 6 | 2 | 69.8 | 86.3 | 13 / 35 | 5443 |
| 7 | 2 | 70.1 | 86.3 | 13 / 35 | 5515 |
| 8 | 2 | 68.7 | 82.5 | 12 / 35 | 5087 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 127 | 40% |
| brainfade.melee.Dusk 0.44 | 40 | 68% |
| dummy.micro.Sparrow 2.5 | 17 | 88% |
| wcsv.melee.EngineerMelee 0.1 | 1 | 100% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |
| jab.DiamondStealer 5 | 1 | 100% |

Hadur died in 184 of 280 rounds, at a mean tick of 1360. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 111 | 60% | 166 |
| brainfade.melee.Dusk 0.44 | 34 | 18% | 56 |
| dummy.micro.Sparrow 2.5 | 16 | 9% | 27 |
| wcsv.melee.EngineerMelee 0.1 | 9 | 5% | 11 |
| mz.NanoGod 2.02 | 9 | 5% | 9 |
| jab.DiamondStealer 5 | 4 | 2% | 6 |
| Krabb.akim2.Akim2 1.1b | 1 | 1% | 4 |

Posture (Hadur's M records, 268 rounds): 200635 melee ticks, 203620 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 24 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 60683 sent, 54278 reached their opponent, 9043 virtual hits (16.7% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 421 over 8 battles (52.6 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.3 | 225 / 280 | 1.34 | 22.8% | 56984 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.8% | 225 |
| stelo.Liblix 0.3.1 | 2.4 | 14.7% | 26 |
| tzu.TheArtOfWar 1.2 | 2.6 | 14.7% | 27 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.4% | 1 |
| disan.Chair 2.2.0 | 6.1 | 7.5% | 0 |
| wompi.Quokka 1.6 | 6.3 | 7.5% | 0 |
| jwirde.Gort 2.0 | 6.5 | 7.4% | 1 |
| stf.PanzerGeneral 0.1 | 7.1 | 6.6% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 4.9% | 0 |
| sample.Crazy 1.0 | 9.8 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 96.8 | 29 / 35 | 7143 |
| 2 | 1 | 73.0 | 96.2 | 28 / 35 | 6780 |
| 3 | 1 | 74.3 | 98.4 | 31 / 35 | 7257 |
| 4 | 1 | 73.3 | 94.3 | 27 / 35 | 7218 |
| 5 | 1 | 73.7 | 95.9 | 28 / 35 | 7178 |
| 6 | 1 | 73.4 | 96.2 | 28 / 35 | 6976 |
| 7 | 1 | 72.9 | 95.2 | 25 / 35 | 6845 |
| 8 | 1 | 74.3 | 97.1 | 29 / 35 | 7587 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 110 | 93% |
| tzu.TheArtOfWar 1.2 | 107 | 81% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 11 | 100% |
| disan.Chair 2.2.0 | 11 | 100% |
| wompi.Quokka 1.6 | 5 | 100% |
| sample.Crazy 1.0 | 4 | 75% |
| stf.PanzerGeneral 0.1 | 3 | 100% |
| jwirde.Gort 2.0 | 2 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 988. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tzu.TheArtOfWar 1.2 | 25 | 45% | 98 |
| stelo.Liblix 0.3.1 | 24 | 43% | 129 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 5% | 19 |
| wompi.Quokka 1.6 | 1 | 2% | 7 |
| jwirde.Gort 2.0 | 1 | 2% | 7 |
| sample.Crazy 1.0 | 1 | 2% | 2 |
| disan.Chair 2.2.0 | 0 | 0% | 9 |
| stf.PanzerGeneral 0.1 | 0 | 0% | 7 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 201850 melee ticks, 62748 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 50 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64292 sent, 58467 reached their opponent, 11641 virtual hits (19.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 411 over 8 battles (51.4 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 92.7 | 181 / 280 | 1.65 | 21.9% | 54577 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.9% | 181 |
| jje.BagPuss 1.2 | 2.5 | 12.3% | 12 |
| myl.nano.Graviton 1.10 | 3.4 | 10.9% | 1 |
| eem.IWillFireNoBullet v2.8 | 3.6 | 11.0% | 76 |
| sul.Lunar 1.1 | 4.6 | 10.2% | 4 |
| pez.mini.ChironexFleckeri 0.5 | 6.1 | 8.4% | 3 |
| hvilela.HVilela 0.9 | 7.3 | 8.2% | 0 |
| fm.claire 1.7 | 7.5 | 8.1% | 1 |
| wit.Deep7 2.0 | 9.0 | 5.2% | 2 |
| abud.ThirdRobo 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 94.0 | 25 / 35 | 6882 |
| 2 | 1 | 71.8 | 91.4 | 24 / 35 | 6318 |
| 3 | 1 | 72.3 | 91.4 | 21 / 35 | 7220 |
| 4 | 1 | 71.6 | 90.8 | 19 / 35 | 6849 |
| 5 | 1 | 73.2 | 96.5 | 26 / 35 | 6906 |
| 6 | 1 | 72.5 | 94.6 | 22 / 35 | 7031 |
| 7 | 1 | 71.4 | 90.8 | 20 / 35 | 6609 |
| 8 | 1 | 72.1 | 92.4 | 24 / 35 | 6762 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 91 | 49% |
| jje.BagPuss 1.2 | 48 | 83% |
| myl.nano.Graviton 1.10 | 34 | 100% |
| sul.Lunar 1.1 | 27 | 100% |
| pez.mini.ChironexFleckeri 0.5 | 25 | 92% |
| wit.Deep7 2.0 | 5 | 80% |
| hvilela.HVilela 0.9 | 5 | 100% |
| fm.claire 1.7 | 4 | 75% |

Hadur died in 99 of 280 rounds, at a mean tick of 1628. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 52 | 53% | 0 |
| jje.BagPuss 1.2 | 24 | 24% | 92 |
| pez.mini.ChironexFleckeri 0.5 | 8 | 8% | 31 |
| sul.Lunar 1.1 | 4 | 4% | 66 |
| myl.nano.Graviton 1.10 | 4 | 4% | 46 |
| fm.claire 1.7 | 3 | 3% | 17 |
| wit.Deep7 2.0 | 3 | 3% | 11 |
| hvilela.HVilela 0.9 | 1 | 1% | 12 |
| abud.ThirdRobo 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 245784 melee ticks, 122597 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 67 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 72557 sent, 66687 reached their opponent, 10818 virtual hits (16.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 85.2 | 120 / 280 | 2.33 | 17.9% | 40256 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.1 | 17.9% | 120 |
| kc.mini.Mirage 0.2 | 2.0 | 16.7% | 76 |
| rsalesc.melee.Medina 0.4.5 | 2.9 | 15.9% | 69 |
| mz.MicroSheep 1.0 | 4.5 | 10.5% | 1 |
| cx.Princess 1.0 | 5.0 | 9.9% | 12 |
| sadoner.killer 0.2 | 5.6 | 9.1% | 2 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.0% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.1 | 5.6% | 0 |
| kurios.DOSexe .9a | 8.8 | 4.8% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 86.7 | 15 / 35 | 5205 |
| 2 | 1 | 66.4 | 81.9 | 12 / 35 | 4580 |
| 3 | 1 | 68.7 | 87.9 | 16 / 35 | 5062 |
| 4 | 1 | 70.6 | 90.5 | 23 / 35 | 5648 |
| 5 | 2 | 66.7 | 80.6 | 10 / 35 | 5011 |
| 6 | 1 | 68.6 | 87.0 | 18 / 35 | 5051 |
| 7 | 1 | 67.4 | 84.1 | 12 / 35 | 4658 |
| 8 | 1 | 67.5 | 83.2 | 14 / 35 | 5041 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 100 | 72% |
| rsalesc.melee.Medina 0.4.5 | 50 | 58% |
| cx.Princess 1.0 | 10 | 70% |
| mz.MicroSheep 1.0 | 9 | 100% |
| arthord.NanoSatanMelee Beta | 3 | 100% |

Hadur died in 160 of 280 rounds, at a mean tick of 939. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 68 | 43% | 138 |
| rsalesc.melee.Medina 0.4.5 | 51 | 32% | 87 |
| mz.MicroSheep 1.0 | 14 | 9% | 17 |
| sadoner.killer 0.2 | 9 | 6% | 10 |
| cx.Princess 1.0 | 8 | 5% | 14 |
| arthord.NanoSatanMelee Beta | 6 | 4% | 9 |
| jeremyreeder.collective.Prophet 5 | 2 | 1% | 2 |
| kurios.DOSexe .9a | 2 | 1% | 2 |
| mbro.Detektor3 0.1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 194234 melee ticks, 93505 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 343 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 248 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 55013 sent, 48705 reached their opponent, 7686 virtual hits (15.8% of those reached).

