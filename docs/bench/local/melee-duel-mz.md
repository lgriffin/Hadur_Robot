# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 277 over 8 battles (34.6 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 90.2 | 160 / 280 | 1.88 | 19.4% | 45356 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.4 | 19.4% | 160 |
| voidious.Diamond 1.8.28 | 1.6 | 18.6% | 100 |
| sgp.JollyNinja 3.53 | 3.6 | 11.3% | 17 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.1 | 10.6% | 1 |
| lorneswork.Predator 1.0 | 5.0 | 9.9% | 2 |
| mz.MicroGodMelee 1 | 5.3 | 10.0% | 3 |
| adt.Ar2 1.0 | 7.0 | 7.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.6% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.3% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 93.7 | 19 / 35 | 5760 |
| 2 | 1 | 69.8 | 91.1 | 20 / 35 | 5507 |
| 3 | 1 | 71.6 | 93.7 | 24 / 35 | 6162 |
| 4 | 2 | 68.0 | 86.3 | 20 / 35 | 4776 |
| 5 | 1 | 70.0 | 87.9 | 20 / 35 | 6023 |
| 6 | 1 | 71.0 | 92.4 | 22 / 35 | 6012 |
| 7 | 2 | 69.9 | 88.3 | 20 / 35 | 5813 |
| 8 | 2 | 68.6 | 88.6 | 15 / 35 | 5303 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 186 | 67% |
| sgp.JollyNinja 3.53 | 17 | 76% |
| mz.MicroGodMelee 1 | 10 | 80% |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 100% |
| lorneswork.Predator 1.0 | 4 | 75% |
| adt.Ar2 1.0 | 2 | 100% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 123 of 280 rounds, at a mean tick of 1341. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 71 | 58% | 199 |
| simonton.nano.WeekendObsession_Melee 1.0 | 18 | 15% | 23 |
| sgp.JollyNinja 3.53 | 12 | 10% | 20 |
| lorneswork.Predator 1.0 | 7 | 6% | 13 |
| mz.MicroGodMelee 1 | 6 | 5% | 15 |
| adt.Ar2 1.0 | 4 | 3% | 6 |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 2% | 3 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 184690 melee ticks, 390941 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 82 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 57497 sent, 51013 reached their opponent, 9538 virtual hits (18.7% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 85.2 | 162 / 280 | 2.34 | 19.1% | 42768 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.1% | 162 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.1% | 46 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.8 | 13.5% | 32 |
| lrem.micro.SpikeSoldier 0.4 | 4.4 | 11.0% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 10.7% | 20 |
| sch.Simone 0.3d | 6.8 | 7.7% | 9 |
| Noran.BitchingElk 0.054 | 7.0 | 8.0% | 9 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.5% | 0 |
| stelo.PatternRobot 1.0 | 9.0 | 4.6% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 80.3 | 17 / 35 | 4877 |
| 2 | 1 | 70.4 | 88.3 | 24 / 35 | 5661 |
| 3 | 1 | 69.4 | 85.1 | 21 / 35 | 5346 |
| 4 | 1 | 66.2 | 77.1 | 15 / 35 | 4953 |
| 5 | 1 | 71.1 | 90.8 | 25 / 35 | 5790 |
| 6 | 1 | 70.1 | 88.3 | 19 / 35 | 5763 |
| 7 | 1 | 69.6 | 87.3 | 21 / 35 | 5402 |
| 8 | 1 | 67.9 | 84.1 | 20 / 35 | 4976 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 60 | 80% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 55 | 78% |
| com.cohesiva.robocode.ManOwaR 1.0 | 29 | 86% |
| Noran.BitchingElk 0.054 | 20 | 95% |
| lrem.micro.SpikeSoldier 0.4 | 15 | 100% |
| sch.Simone 0.3d | 10 | 80% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 118 of 280 rounds, at a mean tick of 852. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 31 | 26% | 77 |
| pulsar.PulsarMax 0.8.9 | 31 | 26% | 68 |
| lrem.micro.SpikeSoldier 0.4 | 17 | 14% | 28 |
| com.cohesiva.robocode.ManOwaR 1.0 | 13 | 11% | 39 |
| stelo.PatternRobot 1.0 | 10 | 8% | 13 |
| sch.Simone 0.3d | 6 | 5% | 14 |
| Noran.BitchingElk 0.054 | 5 | 4% | 27 |
| fnc.bandit.Bandit 5.2.0 | 5 | 4% | 12 |
| fullsail.SweetTea 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 212902 melee ticks, 72071 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 50 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 74728 sent, 68389 reached their opponent, 11031 virtual hits (16.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 92.9 | 234 / 280 | 1.64 | 21.2% | 53166 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.2% | 234 |
| radnor.DoctorBob 1.42 | 2.1 | 13.8% | 17 |
| vuen.Cake 2.51 | 3.4 | 12.3% | 15 |
| kawigi.nano.Lib 1.0 | 3.5 | 12.5% | 10 |
| urdos.URDOS 1.3 | 5.1 | 8.9% | 2 |
| adt.Ar1 2.1 | 6.0 | 7.9% | 0 |
| oa.weak.FlyMk1 0.1 | 7.5 | 6.7% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.6 | 6.6% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.3 | 5.1% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 92.7 | 30 / 35 | 6785 |
| 2 | 1 | 72.5 | 96.8 | 31 / 35 | 6817 |
| 3 | 1 | 71.1 | 92.7 | 30 / 35 | 6337 |
| 4 | 1 | 70.8 | 88.9 | 27 / 35 | 6606 |
| 5 | 1 | 72.7 | 97.5 | 29 / 35 | 7042 |
| 6 | 1 | 71.1 | 89.5 | 29 / 35 | 6828 |
| 7 | 1 | 71.9 | 92.7 | 30 / 35 | 6641 |
| 8 | 1 | 70.8 | 92.4 | 28 / 35 | 6110 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 98 | 92% |
| radnor.DoctorBob 1.42 | 79 | 99% |
| kawigi.nano.Lib 1.0 | 53 | 98% |
| oa.weak.FlyMk1 0.1 | 10 | 100% |
| adt.Ar1 2.1 | 2 | 100% |
| urdos.URDOS 1.3 | 2 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 0% |

Hadur died in 47 of 280 rounds, at a mean tick of 579. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 10 | 21% | 93 |
| radnor.DoctorBob 1.42 | 9 | 19% | 67 |
| kawigi.nano.Lib 1.0 | 9 | 19% | 62 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9 | 19% | 10 |
| urdos.URDOS 1.3 | 4 | 9% | 12 |
| ghent.ArthurPanzergon 1.0.0 | 3 | 6% | 7 |
| oa.weak.FlyMk1 0.1 | 2 | 4% | 17 |
| adt.Ar1 2.1 | 1 | 2% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 266 rounds): 162367 melee ticks, 54224 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 50 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 49279 sent, 42760 reached their opponent, 10274 virtual hits (24.0% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 188 over 8 battles (23.5 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.3 | 86 / 280 | 2.05 | 18.9% | 49073 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.7% | 179 |
| hadur117.Hadur 3.26mz | 2.0 | 18.9% | 86 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.5% | 8 |
| TNT.TNT 0.99.1 | 4.1 | 10.4% | 3 |
| josago.Jorgito 0.16 | 5.0 | 9.2% | 2 |
| css.Delitioner 0.11 | 5.9 | 7.5% | 2 |
| tj.zombie1n 1.0.1 | 7.1 | 5.9% | 0 |
| rampancy.Durandal 2.1d | 7.9 | 5.5% | 0 |
| sp.Nanos.Ember 1.1 | 9.4 | 3.6% | 0 |
| spin.Bugstard 0.012b | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.9 | 88.6 | 11 / 35 | 6058 |
| 2 | 2 | 69.8 | 88.3 | 10 / 35 | 6100 |
| 3 | 2 | 69.5 | 87.0 | 8 / 35 | 6093 |
| 4 | 2 | 70.9 | 91.1 | 13 / 35 | 6368 |
| 5 | 2 | 69.7 | 87.9 | 12 / 35 | 5953 |
| 6 | 2 | 69.5 | 86.7 | 8 / 35 | 6192 |
| 7 | 2 | 69.3 | 86.7 | 11 / 35 | 6010 |
| 8 | 2 | 70.7 | 90.2 | 13 / 35 | 6299 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 183 | 30% |
| apc.LeeroyJenkins2 1.0 | 22 | 91% |
| TNT.TNT 0.99.1 | 10 | 100% |
| josago.Jorgito 0.16 | 2 | 50% |
| css.Delitioner 0.11 | 1 | 0% |
| tj.zombie1n 1.0.1 | 1 | 100% |

Hadur died in 196 of 280 rounds, at a mean tick of 2296. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 142 | 72% | 198 |
| apc.LeeroyJenkins2 1.0 | 30 | 15% | 46 |
| josago.Jorgito 0.16 | 14 | 7% | 15 |
| TNT.TNT 0.99.1 | 5 | 3% | 15 |
| css.Delitioner 0.11 | 5 | 3% | 5 |
| tj.zombie1n 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 243731 melee ticks, 412044 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 54 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 73798 sent, 67280 reached their opponent, 9751 virtual hits (14.5% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 189 over 8 battles (23.6 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 80.6 | 75 / 280 | 2.75 | 16.3% | 34626 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.5 | 17.5% | 125 |
| hadur117.Hadur 3.26mz | 2.3 | 16.3% | 75 |
| justin.DemonicRage 3.4 | 2.3 | 16.1% | 55 |
| wompi.Numbat 2.1 | 4.0 | 12.8% | 17 |
| axeBots.HataMoto 3.09 | 5.5 | 9.0% | 7 |
| ms.Ares 0.19 | 5.5 | 9.3% | 1 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.6 | 5.3% | 0 |
| GarmBox.Oranges 1.0 | 9.4 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 83.2 | 11 / 35 | 4475 |
| 2 | 2 | 64.9 | 77.8 | 7 / 35 | 4431 |
| 3 | 3 | 65.0 | 77.5 | 8 / 35 | 4213 |
| 4 | 3 | 65.5 | 78.7 | 12 / 35 | 4177 |
| 5 | 2 | 66.5 | 84.1 | 10 / 35 | 4134 |
| 6 | 1 | 67.1 | 83.8 | 9 / 35 | 4825 |
| 7 | 2 | 67.2 | 84.4 | 12 / 35 | 4617 |
| 8 | 3 | 63.3 | 75.2 | 6 / 35 | 3754 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 60 | 72% |
| cb.fire.Firestarter 2.0f | 56 | 23% |
| wompi.Numbat 2.1 | 20 | 85% |
| axeBots.HataMoto 3.09 | 4 | 50% |
| ms.Ares 0.19 | 1 | 0% |

Hadur died in 205 of 280 rounds, at a mean tick of 1033. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 84 | 41% | 97 |
| justin.DemonicRage 3.4 | 53 | 26% | 94 |
| wompi.Numbat 2.1 | 35 | 17% | 51 |
| axeBots.HataMoto 3.09 | 20 | 10% | 24 |
| ms.Ares 0.19 | 7 | 3% | 7 |
| supersample.SuperBoxBot 1.0 | 4 | 2% | 4 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 0% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 268 rounds): 201692 melee ticks, 128053 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 56 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 61326 sent, 54543 reached their opponent, 8947 virtual hits (16.4% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 265 over 8 battles (33.1 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 92.6 | 213 / 280 | 1.67 | 21.1% | 48129 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.1% | 213 |
| jekl.StoneGhost 0.7 | 2.1 | 14.4% | 19 |
| origin.SleepSiphon 1.7b | 3.1 | 12.9% | 30 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.8 | 11.7% | 13 |
| mld.Wisdom 1.0 | 5.1 | 10.3% | 3 |
| gg.Wolverine 2.0 | 5.9 | 8.2% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.4 | 6.8% | 2 |
| DBall.NUKE 0.1 | 8.0 | 6.0% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.6% | 1 |
| sample.Fire 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 94.6 | 27 / 35 | 6381 |
| 2 | 1 | 71.6 | 92.7 | 26 / 35 | 6025 |
| 3 | 1 | 72.6 | 94.3 | 28 / 35 | 6371 |
| 4 | 1 | 73.0 | 96.2 | 30 / 35 | 6182 |
| 5 | 1 | 71.3 | 90.5 | 27 / 35 | 5897 |
| 6 | 1 | 71.9 | 92.4 | 28 / 35 | 6057 |
| 7 | 1 | 69.2 | 86.0 | 19 / 35 | 5371 |
| 8 | 1 | 71.9 | 94.0 | 28 / 35 | 5845 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 86 | 97% |
| origin.SleepSiphon 1.7b | 68 | 96% |
| pe.minimelee.SandboxMiniMelee 1.1 | 42 | 86% |
| gg.Wolverine 2.0 | 12 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 7 | 86% |
| mld.Wisdom 1.0 | 6 | 100% |
| DBall.NUKE 0.1 | 5 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 874. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 26 | 38% | 83 |
| jekl.StoneGhost 0.7 | 16 | 23% | 76 |
| pe.minimelee.SandboxMiniMelee 1.1 | 9 | 13% | 51 |
| mld.Wisdom 1.0 | 9 | 13% | 27 |
| ers.nano.hawk.HawkLA 3.0m | 3 | 4% | 15 |
| gg.Wolverine 2.0 | 2 | 3% | 13 |
| sample.Fire 1.0 | 1 | 1% | 2 |
| spinnercat.Omen 1.0 | 1 | 1% | 2 |
| DBall.NUKE 0.1 | 0 | 0% | 11 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 193613 melee ticks, 71385 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58557 sent, 52119 reached their opponent, 10600 virtual hits (20.3% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 186 over 8 battles (23.3 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 94.6 | 197 / 280 | 1.49 | 21.9% | 55563 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.9% | 197 |
| rsalesc.melee.Monk 0.3.6c | 2.3 | 16.6% | 42 |
| rtk.Tachikoma 1.0 | 2.8 | 15.9% | 23 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 10.8% | 11 |
| franzor.Lizt 1.3.1 | 4.8 | 10.3% | 7 |
| lrem.micro.MoggFanatic 0.2 | 6.3 | 8.1% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.5% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.1 | 2.4% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 94.6 | 24 / 35 | 6772 |
| 2 | 1 | 72.5 | 93.3 | 22 / 35 | 6581 |
| 3 | 1 | 74.1 | 97.1 | 26 / 35 | 7029 |
| 4 | 1 | 73.1 | 90.8 | 22 / 35 | 7240 |
| 5 | 1 | 74.1 | 95.6 | 27 / 35 | 6938 |
| 6 | 1 | 73.5 | 95.9 | 26 / 35 | 6975 |
| 7 | 1 | 74.0 | 95.9 | 27 / 35 | 6947 |
| 8 | 1 | 73.4 | 93.3 | 23 / 35 | 7081 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 100 | 87% |
| rsalesc.melee.Monk 0.3.6c | 77 | 62% |
| oog.melee.CapuletDroid 1.1 | 36 | 89% |
| franzor.Lizt 1.3.1 | 33 | 85% |
| exauge.GateKeeper 1.1.121g | 2 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 1503. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 40 | 48% | 105 |
| rtk.Tachikoma 1.0 | 30 | 36% | 124 |
| oog.melee.CapuletDroid 1.1 | 7 | 8% | 40 |
| franzor.Lizt 1.3.1 | 5 | 6% | 2 |
| lrem.micro.MoggFanatic 0.2 | 1 | 1% | 3 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 238024 melee ticks, 216557 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 69551 sent, 63117 reached their opponent, 11856 virtual hits (18.8% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 302 over 8 battles (37.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 90.9 | 186 / 280 | 1.82 | 19.8% | 40805 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.8% | 186 |
| shrub.Vapour v159 | 2.8 | 12.8% | 33 |
| tm.Yuugao 1.0 | 2.9 | 12.4% | 25 |
| Krabb.sliNk.Garm 0.9u | 3.6 | 11.5% | 20 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.8% | 5 |
| jwst.DAD.DarkAndDarker 1.1 | 6.1 | 8.9% | 11 |
| m3thos.Eva00 1.1 | 6.6 | 8.6% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.4 | 5.0% | 0 |
| SHAM.WOW 1.4 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 93.7 | 27 / 35 | 5248 |
| 2 | 1 | 70.1 | 91.4 | 22 / 35 | 5295 |
| 3 | 1 | 70.5 | 94.9 | 27 / 35 | 5011 |
| 4 | 1 | 69.2 | 89.5 | 20 / 35 | 5264 |
| 5 | 1 | 70.0 | 92.1 | 25 / 35 | 5000 |
| 6 | 1 | 68.4 | 86.3 | 18 / 35 | 5002 |
| 7 | 1 | 69.2 | 90.2 | 22 / 35 | 4933 |
| 8 | 1 | 69.8 | 89.2 | 25 / 35 | 5052 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 64 | 83% |
| shrub.Vapour v159 | 53 | 77% |
| Krabb.sliNk.Garm 0.9u | 40 | 78% |
| com.spp.robocode.MostlyHarmless 010 | 30 | 87% |
| jwst.DAD.DarkAndDarker 1.1 | 18 | 89% |
| m3thos.Eva00 1.1 | 15 | 93% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 860. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 25 | 27% | 72 |
| tm.Yuugao 1.0 | 24 | 26% | 80 |
| Krabb.sliNk.Garm 0.9u | 19 | 20% | 39 |
| com.spp.robocode.MostlyHarmless 010 | 9 | 10% | 35 |
| jwst.DAD.DarkAndDarker 1.1 | 9 | 10% | 26 |
| zyx.nano.BacillusComma 1.0 | 4 | 4% | 9 |
| m3thos.Eva00 1.1 | 3 | 3% | 13 |
| SHAM.WOW 1.4 | 1 | 1% | 4 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 192218 melee ticks, 71650 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 73 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61060 sent, 54549 reached their opponent, 9396 virtual hits (17.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 207 over 8 battles (25.9 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 81.7 | 117 / 280 | 2.64 | 17.2% | 34131 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.4 | 17.2% | 117 |
| positive.Portia 1.26e | 1.8 | 16.9% | 97 |
| kc.micro.Figment 1.0 | 2.9 | 14.2% | 39 |
| yagami.Tidus 0.11 | 4.4 | 10.5% | 2 |
| pedersen.Grishnakh 1.0 | 5.3 | 9.8% | 12 |
| mc2.enemy.Original 0.9 | 5.5 | 9.2% | 11 |
| dft.Calliope 5.6 | 6.9 | 7.7% | 1 |
| step.nanoPri 1.0 | 8.1 | 5.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.3 | 4.5% | 0 |
| rdm.Dueler 0.4x | 9.6 | 4.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.0 | 82.2 | 14 / 35 | 4442 |
| 2 | 1 | 68.3 | 84.8 | 15 / 35 | 4750 |
| 3 | 2 | 65.4 | 78.1 | 13 / 35 | 4192 |
| 4 | 1 | 67.9 | 85.4 | 19 / 35 | 4224 |
| 5 | 2 | 65.6 | 81.0 | 10 / 35 | 3988 |
| 6 | 1 | 67.0 | 83.5 | 17 / 35 | 4029 |
| 7 | 1 | 66.6 | 82.5 | 16 / 35 | 4290 |
| 8 | 1 | 65.0 | 76.5 | 13 / 35 | 4216 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 76 | 62% |
| kc.micro.Figment 1.0 | 55 | 82% |
| pedersen.Grishnakh 1.0 | 15 | 80% |
| yagami.Tidus 0.11 | 7 | 71% |
| mc2.enemy.Original 0.9 | 4 | 75% |
| dft.Calliope 5.6 | 3 | 100% |
| rdm.Dueler 0.4x | 2 | 100% |

Hadur died in 163 of 280 rounds, at a mean tick of 802. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 67 | 41% | 121 |
| kc.micro.Figment 1.0 | 37 | 23% | 82 |
| yagami.Tidus 0.11 | 19 | 12% | 23 |
| mc2.enemy.Original 0.9 | 11 | 7% | 16 |
| pedersen.Grishnakh 1.0 | 10 | 6% | 16 |
| robar.nano.Assertive_Melee 0.2 | 7 | 4% | 7 |
| step.nanoPri 1.0 | 6 | 4% | 7 |
| dft.Calliope 5.6 | 4 | 2% | 6 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 198429 melee ticks, 71081 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 45 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 62619 sent, 56483 reached their opponent, 8057 virtual hits (14.3% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 345 over 8 battles (43.1 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 95.0 | 227 / 280 | 1.45 | 21.1% | 48631 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.1% | 227 |
| ne.Chimera 1.2 | 2.8 | 13.2% | 14 |
| DTF.Kludgy 1.2b | 2.8 | 13.6% | 21 |
| ejb.Polaris 1.0.1 | 3.5 | 12.2% | 9 |
| vStar.RAFzilla 2.15 | 5.5 | 10.1% | 6 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.9% | 4 |
| kurios.DOSexe .9b | 7.3 | 5.9% | 0 |
| sam.Samspin 1.0 | 8.3 | 5.2% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.0 | 4.8% | 0 |
| donjezza.Muncho 1.0 | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 97.1 | 31 / 35 | 6029 |
| 2 | 1 | 71.1 | 92.7 | 25 / 35 | 5899 |
| 3 | 1 | 71.4 | 93.0 | 27 / 35 | 6116 |
| 4 | 1 | 73.1 | 98.7 | 34 / 35 | 6556 |
| 5 | 1 | 72.2 | 96.5 | 30 / 35 | 6150 |
| 6 | 1 | 71.5 | 94.9 | 26 / 35 | 6087 |
| 7 | 1 | 70.7 | 92.7 | 26 / 35 | 5822 |
| 8 | 1 | 71.4 | 94.6 | 28 / 35 | 5972 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 76 | 84% |
| ejb.Polaris 1.0.1 | 60 | 98% |
| ne.Chimera 1.2 | 55 | 85% |
| vStar.RAFzilla 2.15 | 24 | 92% |
| tvv.micro.Antares 1.1.1 | 23 | 100% |
| kurios.DOSexe .9b | 6 | 100% |
| donjezza.Muncho 1.0 | 3 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 2 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 862. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 20 | 37% | 83 |
| ne.Chimera 1.2 | 16 | 30% | 62 |
| vStar.RAFzilla 2.15 | 7 | 13% | 28 |
| ejb.Polaris 1.0.1 | 5 | 9% | 53 |
| tvv.micro.Antares 1.1.1 | 4 | 7% | 22 |
| kurios.DOSexe .9b | 1 | 2% | 20 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 6 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |
| sam.Samspin 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 185529 melee ticks, 78801 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 93 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59360 sent, 52915 reached their opponent, 9343 virtual hits (17.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 8 battles (33.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 84.8 | 143 / 280 | 2.37 | 17.7% | 33476 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.1 | 17.7% | 143 |
| rz.Aleph 0.34 | 1.9 | 16.1% | 67 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.9% | 27 |
| djc.DynaBot 0.1.1 | 3.9 | 11.0% | 12 |
| rdt199.Warlord 0.73 | 5.6 | 8.7% | 14 |
| br2.MobyDickBot 1.6 | 6.0 | 8.6% | 12 |
| uji.YellohFellah 1.0 | 6.6 | 7.9% | 5 |
| KiraNL.Chupacabra 0.4 | 7.8 | 6.9% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.1 | 5.6% | 0 |
| stelo.MirrorNano 1.3 | 9.9 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.5 | 82.9 | 17 / 35 | 4099 |
| 2 | 1 | 68.5 | 90.2 | 19 / 35 | 4604 |
| 3 | 1 | 66.7 | 83.5 | 18 / 35 | 4243 |
| 4 | 1 | 67.8 | 87.9 | 18 / 35 | 4212 |
| 5 | 1 | 67.3 | 83.5 | 19 / 35 | 4416 |
| 6 | 1 | 67.3 | 87.3 | 17 / 35 | 4044 |
| 7 | 1 | 66.4 | 83.2 | 19 / 35 | 3904 |
| 8 | 1 | 65.7 | 80.0 | 16 / 35 | 3954 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 93 | 75% |
| djc.DynaBot 0.1.1 | 30 | 90% |
| cx.mini.Nimrod 0.55 | 27 | 67% |
| rdt199.Warlord 0.73 | 14 | 79% |
| br2.MobyDickBot 1.6 | 8 | 88% |
| uji.YellohFellah 1.0 | 8 | 100% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |

Hadur died in 137 of 280 rounds, at a mean tick of 815. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 55 | 40% | 117 |
| cx.mini.Nimrod 0.55 | 27 | 20% | 44 |
| rdt199.Warlord 0.73 | 17 | 12% | 31 |
| djc.DynaBot 0.1.1 | 13 | 9% | 34 |
| uji.YellohFellah 1.0 | 8 | 6% | 24 |
| br2.MobyDickBot 1.6 | 6 | 4% | 17 |
| KiraNL.Chupacabra 0.4 | 5 | 4% | 6 |
| jeremyreeder.Vincent 2011.12.09 | 5 | 4% | 5 |
| stelo.MirrorNano 1.3 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 201602 melee ticks, 64676 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 96 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 96 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65207 sent, 58556 reached their opponent, 7525 virtual hits (12.9% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 86.9 | 165 / 280 | 2.18 | 18.3% | 32741 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 18.3% | 165 |
| bts.wiki.RipCurl 0.9b | 2.6 | 13.5% | 42 |
| nat.PallasHawk 1.0 | 2.8 | 13.5% | 42 |
| darkcanuck.Leon 1.01 | 3.8 | 12.2% | 18 |
| brainfade.melee.Genghis 0.36 | 4.9 | 10.6% | 7 |
| jrm.Test0 1.0 | 6.0 | 8.4% | 2 |
| jp.Perpy 16.0 | 7.5 | 6.5% | 1 |
| cs.sheldor.Talon 1.1 | 7.6 | 6.6% | 2 |
| stuff.Vlad 0.1 | 9.1 | 5.4% | 1 |
| jaybot.bots.Oddball 4.0 | 9.8 | 5.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 86.3 | 19 / 35 | 4302 |
| 2 | 1 | 66.3 | 81.9 | 17 / 35 | 3979 |
| 3 | 1 | 66.2 | 83.2 | 18 / 35 | 3860 |
| 4 | 1 | 68.8 | 87.9 | 24 / 35 | 4458 |
| 5 | 1 | 69.4 | 92.7 | 24 / 35 | 4123 |
| 6 | 1 | 66.9 | 84.8 | 17 / 35 | 3918 |
| 7 | 1 | 70.5 | 95.6 | 28 / 35 | 4215 |
| 8 | 1 | 66.7 | 83.2 | 18 / 35 | 3886 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 62 | 79% |
| bts.wiki.RipCurl 0.9b | 51 | 75% |
| darkcanuck.Leon 1.01 | 41 | 93% |
| brainfade.melee.Genghis 0.36 | 26 | 88% |
| jaybot.bots.Oddball 4.0 | 6 | 83% |
| jrm.Test0 1.0 | 5 | 100% |
| jp.Perpy 16.0 | 5 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |

Hadur died in 115 of 280 rounds, at a mean tick of 655. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 28 | 24% | 54 |
| nat.PallasHawk 1.0 | 26 | 23% | 70 |
| jrm.Test0 1.0 | 17 | 15% | 22 |
| brainfade.melee.Genghis 0.36 | 15 | 13% | 34 |
| darkcanuck.Leon 1.01 | 11 | 10% | 63 |
| cs.sheldor.Talon 1.1 | 10 | 9% | 16 |
| jaybot.bots.Oddball 4.0 | 5 | 4% | 11 |
| jp.Perpy 16.0 | 3 | 3% | 7 |
| stuff.Vlad 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 169619 melee ticks, 48390 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 61 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57046 sent, 50360 reached their opponent, 7962 virtual hits (15.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 81.6 | 110 / 280 | 2.65 | 16.5% | 35410 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.6 | 16.5% | 110 |
| mn.Combat 3.25.0 | 1.8 | 16.5% | 93 |
| ags.Glacier 0.2.11 | 2.6 | 15.7% | 43 |
| shinh.Entangled 0.3 | 4.4 | 12.1% | 23 |
| gh.micro.Gruweltje 0.7 | 4.6 | 11.9% | 10 |
| apc.Colossus2 0.17 | 6.1 | 7.9% | 1 |
| stelo.Wang 1.0 | 7.0 | 6.4% | 1 |
| maribo.FollowFire 1 | 8.4 | 5.1% | 0 |
| ayk.WallHugger 1.0 | 8.5 | 5.0% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 81.9 | 16 / 35 | 4602 |
| 2 | 2 | 65.2 | 79.4 | 11 / 35 | 4344 |
| 3 | 1 | 66.6 | 83.2 | 15 / 35 | 4637 |
| 4 | 1 | 66.1 | 84.4 | 11 / 35 | 4287 |
| 5 | 3 | 65.3 | 80.0 | 10 / 35 | 4508 |
| 6 | 2 | 65.3 | 78.4 | 14 / 35 | 4241 |
| 7 | 1 | 67.5 | 84.4 | 17 / 35 | 4574 |
| 8 | 2 | 65.9 | 81.3 | 16 / 35 | 4217 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 70 | 70% |
| ags.Glacier 0.2.11 | 51 | 63% |
| shinh.Entangled 0.3 | 25 | 72% |
| gh.micro.Gruweltje 0.7 | 7 | 100% |
| apc.Colossus2 0.17 | 3 | 67% |
| stelo.Wang 1.0 | 2 | 100% |

Hadur died in 171 of 280 rounds, at a mean tick of 823. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 56 | 33% | 84 |
| mn.Combat 3.25.0 | 51 | 30% | 101 |
| shinh.Entangled 0.3 | 26 | 15% | 44 |
| gh.micro.Gruweltje 0.7 | 20 | 12% | 28 |
| maribo.FollowFire 1 | 8 | 5% | 8 |
| stelo.Wang 1.0 | 5 | 3% | 8 |
| apc.Colossus2 0.17 | 2 | 1% | 4 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |
| sample.Tracker 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 189869 melee ticks, 86881 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 183 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 183 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 54783 sent, 47712 reached their opponent, 7179 virtual hits (15.0% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26mz against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 96.7 | 252 / 280 | 1.26 | 24.5% | 50974 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 24.5% | 252 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.8% | 15 |
| sanyi.mikrobi.Roberto 1.0 | 3.8 | 10.9% | 4 |
| Lo_Ian.Gandalf_V4 4.0 | 4.0 | 10.7% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 5.4 | 10.0% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.4 | 9.4% | 6 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.5 | 8.9% | 0 |
| pa.Improved 1.0 | 8.0 | 7.1% | 2 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 99.3 | 34 / 35 | 6526 |
| 2 | 1 | 72.9 | 95.7 | 30 / 35 | 6371 |
| 3 | 1 | 74.1 | 98.2 | 34 / 35 | 6534 |
| 4 | 1 | 74.2 | 98.6 | 32 / 35 | 6638 |
| 5 | 1 | 72.8 | 96.8 | 31 / 35 | 6156 |
| 6 | 1 | 72.7 | 96.4 | 32 / 35 | 6102 |
| 7 | 1 | 72.0 | 93.6 | 29 / 35 | 6002 |
| 8 | 1 | 73.1 | 95.0 | 30 / 35 | 6645 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 165 | 98% |
| sanyi.mikrobi.Roberto 1.0 | 34 | 91% |
| sheldor.micro.PointInLineRRAL 1.0 | 31 | 87% |
| co.edu.usb.rc.LidisTron 1.0 | 16 | 94% |
| Lo_Ian.Gandalf_V4 4.0 | 10 | 100% |
| pa.Improved 1.0 | 7 | 86% |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 100% |

Hadur died in 28 of 280 rounds, at a mean tick of 835. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 9 | 32% | 145 |
| sanyi.mikrobi.Roberto 1.0 | 5 | 18% | 50 |
| sheldor.micro.PointInLineRRAL 1.0 | 4 | 14% | 34 |
| Lo_Ian.Gandalf_V4 4.0 | 4 | 14% | 13 |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 11% | 7 |
| pa.Improved 1.0 | 2 | 7% | 14 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 4% | 15 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 163668 melee ticks, 73886 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 47691 sent, 42104 reached their opponent, 10087 virtual hits (24.0% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 270 over 8 battles (33.8 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 91.0 | 192 / 280 | 1.81 | 20.2% | 44049 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 20.2% | 192 |
| kawigi.micro.Shiz 1.1 | 2.0 | 14.2% | 29 |
| emp.Yngwie 1.11 | 3.5 | 12.6% | 41 |
| mld.DustBunny 3.8 | 3.5 | 12.5% | 6 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.0% | 7 |
| kawigi.robot.Girl 1.2 | 6.1 | 8.6% | 3 |
| lambdaxy.TBot 0.1 | 7.1 | 7.2% | 0 |
| Grystrion.TrackerWO 1.0 | 7.8 | 6.2% | 2 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.4 | 4.4% | 0 |
| divineomega.TrialBot 0.003 | 9.6 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 88.3 | 18 / 35 | 5329 |
| 2 | 1 | 68.4 | 84.4 | 22 / 35 | 4910 |
| 3 | 1 | 71.5 | 93.0 | 25 / 35 | 5960 |
| 4 | 1 | 69.8 | 88.9 | 20 / 35 | 5505 |
| 5 | 1 | 70.7 | 91.4 | 26 / 35 | 5384 |
| 6 | 1 | 70.9 | 91.7 | 27 / 35 | 5546 |
| 7 | 1 | 72.1 | 95.6 | 28 / 35 | 5662 |
| 8 | 1 | 71.6 | 94.6 | 26 / 35 | 5753 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 75 | 84% |
| kawigi.micro.Shiz 1.1 | 51 | 90% |
| mld.DustBunny 3.8 | 39 | 100% |
| cb.nano.Insomnia 1.0 | 24 | 92% |
| kawigi.robot.Girl 1.2 | 19 | 100% |
| Grystrion.TrackerWO 1.0 | 3 | 67% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |

Hadur died in 89 of 280 rounds, at a mean tick of 921. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 37 | 42% | 122 |
| kawigi.micro.Shiz 1.1 | 17 | 19% | 53 |
| cb.nano.Insomnia 1.0 | 13 | 15% | 20 |
| mld.DustBunny 3.8 | 11 | 12% | 45 |
| kawigi.robot.Girl 1.2 | 4 | 4% | 17 |
| Grystrion.TrackerWO 1.0 | 3 | 3% | 4 |
| divineomega.TrialBot 0.003 | 2 | 2% | 12 |
| lambdaxy.TBot 0.1 | 2 | 2% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 217129 melee ticks, 77007 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 42 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 69000 sent, 62545 reached their opponent, 9924 virtual hits (15.9% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 92.9 | 211 / 280 | 1.64 | 21.3% | 48510 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.3% | 211 |
| gh.Griezel 0.5.2 | 2.0 | 15.9% | 41 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 14.4% | 5 |
| techdude.forest.FlamingForest 1.1 | 4.5 | 10.3% | 18 |
| bvh.fnr.Fenrir 0.36l | 5.0 | 8.9% | 2 |
| tvv.nano.Polaris 1.2 | 5.6 | 8.5% | 2 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.1% | 2 |
| repositorio.NanoStep 1.0 | 8.6 | 5.0% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.1 | 4.4% | 1 |
| asd.Cthulhu 1.3 | 9.3 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 96.5 | 32 / 35 | 6651 |
| 2 | 1 | 71.5 | 91.4 | 25 / 35 | 5949 |
| 3 | 1 | 72.1 | 93.3 | 27 / 35 | 5846 |
| 4 | 1 | 72.7 | 95.2 | 29 / 35 | 6211 |
| 5 | 1 | 72.1 | 93.7 | 27 / 35 | 6199 |
| 6 | 1 | 71.1 | 89.5 | 23 / 35 | 5914 |
| 7 | 1 | 69.9 | 87.6 | 21 / 35 | 5437 |
| 8 | 1 | 72.9 | 95.6 | 27 / 35 | 6303 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 113 | 89% |
| techdude.forest.FlamingForest 1.1 | 46 | 93% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 45 | 96% |
| bvh.fnr.Fenrir 0.36l | 13 | 100% |
| tvv.nano.Polaris 1.2 | 7 | 100% |
| stelo.IntrinsicVolatility 1.4 | 4 | 100% |

Hadur died in 70 of 280 rounds, at a mean tick of 953. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 26 | 37% | 124 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 13 | 19% | 46 |
| bvh.fnr.Fenrir 0.36l | 10 | 14% | 18 |
| techdude.forest.FlamingForest 1.1 | 9 | 13% | 57 |
| stelo.IntrinsicVolatility 1.4 | 4 | 6% | 12 |
| tvv.nano.Polaris 1.2 | 3 | 4% | 7 |
| divineomega.DivineBot 1.9.4.5 | 2 | 3% | 8 |
| repositorio.NanoStep 1.0 | 1 | 1% | 6 |
| asd.Cthulhu 1.3 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 229589 melee ticks, 101016 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 72729 sent, 66383 reached their opponent, 10859 virtual hits (16.4% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 274 over 8 battles (34.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 89.2 | 187 / 280 | 1.97 | 20.3% | 47992 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 20.3% | 187 |
| et.Predator 1.8 | 2.6 | 13.3% | 22 |
| oog.melee.Mercutio 1.0 | 3.1 | 12.7% | 33 |
| cx.BlestPain 1.41 | 3.3 | 12.3% | 30 |
| ahf.NanoAndrew .4 | 5.5 | 9.7% | 2 |
| nic.Nicator 2.4 | 6.0 | 9.3% | 3 |
| maribo.melee.BMV 0.1 | 6.5 | 8.8% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.1 | 5.9% | 0 |
| tex.Longbot 0.4 | 8.9 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 86.7 | 24 / 35 | 5987 |
| 2 | 1 | 69.8 | 84.8 | 22 / 35 | 5904 |
| 3 | 1 | 71.8 | 92.4 | 25 / 35 | 6295 |
| 4 | 1 | 71.5 | 92.4 | 24 / 35 | 6099 |
| 5 | 1 | 69.4 | 86.7 | 19 / 35 | 5613 |
| 6 | 1 | 71.4 | 91.4 | 24 / 35 | 6239 |
| 7 | 1 | 70.3 | 89.5 | 24 / 35 | 5747 |
| 8 | 1 | 71.2 | 89.8 | 25 / 35 | 6108 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 64 | 89% |
| oog.melee.Mercutio 1.0 | 63 | 83% |
| cx.BlestPain 1.41 | 60 | 83% |
| ahf.NanoAndrew .4 | 13 | 100% |
| maribo.melee.BMV 0.1 | 8 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 4 | 100% |
| nic.Nicator 2.4 | 2 | 100% |
| tex.Longbot 0.4 | 1 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 871. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cx.BlestPain 1.41 | 24 | 26% | 80 |
| oog.melee.Mercutio 1.0 | 24 | 26% | 69 |
| et.Predator 1.8 | 21 | 23% | 75 |
| maribo.melee.BMV 0.1 | 11 | 12% | 20 |
| ahf.NanoAndrew .4 | 9 | 10% | 21 |
| goblin.Bender 2.4 | 2 | 2% | 2 |
| nic.Nicator 2.4 | 1 | 1% | 10 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 210973 melee ticks, 159353 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 77 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 77 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68511 sent, 62046 reached their opponent, 12555 virtual hits (20.2% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26mz against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 325 over 8 battles (40.6 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 94.1 | 227 / 280 | 1.48 | 23.1% | 40760 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 23.1% | 227 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.7% | 21 |
| uji.DBH 1.1 | 3.0 | 12.5% | 11 |
| sigterm.Sigterm 1.0 | 5.0 | 10.3% | 6 |
| spinnercat.Robovirus 2.718 | 5.3 | 9.8% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 5.4 | 9.4% | 6 |
| ratosh.Nobo 0.21 | 6.1 | 9.2% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.4 | 6.1% | 2 |
| stelo.WangRobot 1.0 | 8.6 | 5.9% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 95.7 | 28 / 35 | 5040 |
| 2 | 1 | 72.3 | 96.4 | 30 / 35 | 5582 |
| 3 | 1 | 71.2 | 94.6 | 30 / 35 | 5092 |
| 4 | 1 | 70.2 | 91.1 | 26 / 35 | 5074 |
| 5 | 1 | 70.9 | 92.9 | 27 / 35 | 5151 |
| 6 | 1 | 70.4 | 91.4 | 28 / 35 | 4920 |
| 7 | 1 | 71.3 | 95.0 | 29 / 35 | 4996 |
| 8 | 1 | 71.1 | 95.4 | 29 / 35 | 4905 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 72 | 94% |
| uji.DBH 1.1 | 65 | 89% |
| sigterm.Sigterm 1.0 | 40 | 93% |
| kawigi.mini.Fhqwhgads 1.1 | 25 | 88% |
| spinnercat.Robovirus 2.718 | 16 | 88% |
| stelo.WangRobot 1.0 | 14 | 100% |
| ratosh.Nobo 0.21 | 14 | 93% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 845. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 11 | 20% | 72 |
| uji.DBH 1.1 | 10 | 18% | 50 |
| ratosh.Nobo 0.21 | 10 | 18% | 26 |
| kawigi.mini.Fhqwhgads 1.1 | 7 | 13% | 47 |
| sigterm.Sigterm 1.0 | 5 | 9% | 33 |
| spinnercat.Robovirus 2.718 | 4 | 7% | 19 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 7% | 13 |
| stelo.WangRobot 1.0 | 3 | 5% | 20 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 168588 melee ticks, 82650 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 78 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 78 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 51708 sent, 45898 reached their opponent, 9702 virtual hits (21.1% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 266 over 8 battles (33.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 98.7 | 265 / 280 | 1.12 | 23.1% | 53998 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 23.1% | 265 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 15.0% | 10 |
| mld.Infinity 2.2 | 3.1 | 12.0% | 2 |
| krillr.mini.JointStrike 2.0.0 | 4.1 | 11.0% | 1 |
| erdnis.Rover 0.3 | 4.8 | 10.7% | 2 |
| mbh.Mbh 0.1 | 6.8 | 7.4% | 0 |
| patson.PatsonTestBot 1.0 | 6.8 | 7.7% | 0 |
| pac.ABC 2.1 | 7.6 | 6.6% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.5% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 98.7 | 33 / 35 | 6952 |
| 2 | 1 | 74.6 | 98.7 | 33 / 35 | 7261 |
| 3 | 1 | 74.0 | 98.4 | 32 / 35 | 6640 |
| 4 | 1 | 73.8 | 96.2 | 33 / 35 | 6651 |
| 5 | 1 | 73.6 | 98.1 | 31 / 35 | 6518 |
| 6 | 1 | 74.7 | 99.7 | 34 / 35 | 6823 |
| 7 | 1 | 74.4 | 99.4 | 34 / 35 | 6843 |
| 8 | 1 | 74.1 | 100.0 | 35 / 35 | 6310 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 166 | 98% |
| mld.Infinity 2.2 | 31 | 100% |
| erdnis.Rover 0.3 | 28 | 93% |
| krillr.mini.JointStrike 2.0.0 | 24 | 100% |
| patson.PatsonTestBot 1.0 | 11 | 100% |
| pac.ABC 2.1 | 6 | 100% |
| mbh.Mbh 0.1 | 2 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |

Hadur died in 15 of 280 rounds, at a mean tick of 854. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 8 | 53% | 103 |
| erdnis.Rover 0.3 | 3 | 20% | 34 |
| krillr.mini.JointStrike 2.0.0 | 2 | 13% | 44 |
| pac.ABC 2.1 | 2 | 13% | 10 |
| mld.Infinity 2.2 | 0 | 0% | 40 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 17 |
| mbh.Mbh 0.1 | 0 | 0% | 15 |
| pbg.R2D2 1.0 | 0 | 0% | 10 |

Posture (Hadur's M records, 264 rounds): 163976 melee ticks, 61368 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54188 sent, 47823 reached their opponent, 10530 virtual hits (22.0% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 214 over 8 battles (26.8 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 93.3 | 204 / 280 | 1.60 | 21.7% | 51885 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.7% | 204 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.6% | 34 |
| nz.jdc.nano.GridFu 1.0 | 4.0 | 10.5% | 6 |
| catcat20.Rabbit 0.001 | 4.0 | 10.8% | 16 |
| fwb.Nine 1.0.1 | 4.1 | 10.7% | 15 |
| m3thos.mini.Eva01 0.5.5 | 5.9 | 8.7% | 1 |
| bayen.nut.Squirrel 1.615 | 7.0 | 7.0% | 3 |
| ntc.ControlledChaos 1.1.4 | 8.3 | 5.6% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.8 | 5.4% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 4.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 95.6 | 26 / 35 | 6264 |
| 2 | 1 | 72.1 | 92.4 | 28 / 35 | 6331 |
| 3 | 1 | 73.4 | 96.8 | 29 / 35 | 6710 |
| 4 | 1 | 73.0 | 94.9 | 27 / 35 | 6832 |
| 5 | 1 | 71.5 | 92.4 | 24 / 35 | 6046 |
| 6 | 1 | 72.5 | 95.6 | 24 / 35 | 6760 |
| 7 | 1 | 71.5 | 88.3 | 22 / 35 | 6789 |
| 8 | 1 | 71.4 | 90.8 | 24 / 35 | 6153 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 121 | 87% |
| catcat20.Rabbit 0.001 | 48 | 83% |
| fwb.Nine 1.0.1 | 36 | 89% |
| nz.jdc.nano.GridFu 1.0 | 20 | 85% |
| m3thos.mini.Eva01 0.5.5 | 6 | 100% |
| bayen.nut.Squirrel 1.615 | 3 | 67% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 0% |

Hadur died in 76 of 280 rounds, at a mean tick of 979. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 38 | 50% | 125 |
| catcat20.Rabbit 0.001 | 14 | 18% | 63 |
| fwb.Nine 1.0.1 | 13 | 17% | 25 |
| bayen.nut.Squirrel 1.615 | 6 | 8% | 17 |
| nz.jdc.nano.GridFu 1.0 | 4 | 5% | 30 |
| sample.MyFirstJuniorRobot 1.0 | 1 | 1% | 2 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 12 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 3 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 208364 melee ticks, 88296 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 25 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 64335 sent, 57921 reached their opponent, 12121 virtual hits (20.9% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 185 over 8 battles (23.1 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 96.5 | 237 / 280 | 1.31 | 22.3% | 50441 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 22.3% | 237 |
| eem.EvBot v4.6.16 | 2.0 | 15.9% | 37 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.9% | 5 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.5% | 4 |
| eld.Hmm 1.0 | 5.3 | 8.1% | 0 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.7% | 0 |
| fire219.CatBot 1.0 | 7.1 | 6.3% | 0 |
| el.JumpShoot 0.2 | 8.3 | 5.3% | 0 |
| PSW.Relentless 0.1 | 8.8 | 5.0% | 0 |
| arthord.MannyPacquiao Beta | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 97.5 | 29 / 35 | 5937 |
| 2 | 1 | 73.7 | 96.2 | 30 / 35 | 6645 |
| 3 | 1 | 73.2 | 96.5 | 30 / 35 | 6334 |
| 4 | 1 | 73.8 | 97.8 | 29 / 35 | 6603 |
| 5 | 1 | 73.3 | 97.1 | 29 / 35 | 6152 |
| 6 | 1 | 73.4 | 94.6 | 30 / 35 | 6543 |
| 7 | 1 | 73.5 | 98.7 | 32 / 35 | 6237 |
| 8 | 1 | 72.0 | 94.0 | 28 / 35 | 5990 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 186 | 89% |
| dummy.mini.Scimitar 1.01 | 33 | 97% |
| cf.RiO.RiOx 4.2.1 | 30 | 93% |
| eld.Hmm 1.0 | 7 | 100% |
| oa.weak.BotherBot 0.1 | 4 | 100% |

Hadur died in 45 of 280 rounds, at a mean tick of 1199. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 24 | 53% | 140 |
| dummy.mini.Scimitar 1.01 | 9 | 20% | 65 |
| cf.RiO.RiOx 4.2.1 | 6 | 13% | 36 |
| PSW.Relentless 0.1 | 2 | 4% | 2 |
| eld.Hmm 1.0 | 1 | 2% | 27 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 7 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 232447 melee ticks, 139298 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66260 sent, 59866 reached their opponent, 9597 virtual hits (16.0% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26mz against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.8 | 167 / 280 | 1.90 | 20.7% | 35603 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 20.7% | 167 |
| pe.SandboxDT 2.71m | 2.1 | 17.4% | 56 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.2% | 29 |
| jlm.javaDisturbance 0.59 | 4.1 | 13.1% | 21 |
| bigpete.Stewie 1.0 | 4.9 | 11.6% | 7 |
| yk.JahRoslav 1.1 | 6.6 | 6.2% | 0 |
| tad.Dalek98 0.98 | 7.1 | 5.8% | 0 |
| gg.Squaraus 0.6 | 7.3 | 5.7% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 84.3 | 15 / 35 | 4258 |
| 2 | 1 | 70.3 | 90.4 | 23 / 35 | 4822 |
| 3 | 1 | 69.7 | 89.6 | 24 / 35 | 4382 |
| 4 | 1 | 68.4 | 85.0 | 21 / 35 | 4382 |
| 5 | 1 | 70.4 | 92.1 | 24 / 35 | 4596 |
| 6 | 1 | 69.2 | 89.6 | 20 / 35 | 4499 |
| 7 | 1 | 69.6 | 91.8 | 22 / 35 | 4234 |
| 8 | 1 | 68.8 | 87.1 | 18 / 35 | 4430 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 91 | 79% |
| kvk.HebusLeTroll 0.35 | 54 | 80% |
| jlm.javaDisturbance 0.59 | 37 | 76% |
| bigpete.Stewie 1.0 | 20 | 95% |
| pbg.NinjaX 1.2 | 2 | 100% |
| tad.Dalek98 0.98 | 1 | 100% |
| yk.JahRoslav 1.1 | 1 | 100% |
| gg.Squaraus 0.6 | 1 | 100% |

Hadur died in 113 of 280 rounds, at a mean tick of 915. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 38 | 34% | 107 |
| kvk.HebusLeTroll 0.35 | 33 | 29% | 76 |
| jlm.javaDisturbance 0.59 | 28 | 25% | 54 |
| bigpete.Stewie 1.0 | 7 | 6% | 26 |
| yk.JahRoslav 1.1 | 4 | 4% | 6 |
| gg.Squaraus 0.6 | 1 | 1% | 5 |
| pbg.NinjaX 1.2 | 1 | 1% | 3 |
| tad.Dalek98 0.98 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 201469 melee ticks, 78260 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 31 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 59154 sent, 53392 reached their opponent, 6961 virtual hits (13.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 214 over 8 battles (26.8 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 96.4 | 242 / 280 | 1.32 | 22.6% | 53752 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 22.6% | 242 |
| pe.SandboxLump 1.52 | 2.0 | 16.3% | 27 |
| cre.Karolos 0.32 | 3.0 | 13.3% | 10 |
| stelo.AreaTargetingBot 1.1 | 4.1 | 10.2% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.0 | 9.4% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.0 | 8.6% | 0 |
| cw.megas.Blade 0.8 | 7.1 | 7.8% | 0 |
| sample.Walls 1.0 | 7.8 | 7.3% | 0 |
| rrh.Iwillfindyou 2.0 | 9.4 | 2.5% | 0 |
| cli.WasteOfAmmo 1.0 | 9.6 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 96.5 | 33 / 35 | 6998 |
| 2 | 1 | 73.7 | 97.8 | 31 / 35 | 6605 |
| 3 | 1 | 74.3 | 98.7 | 34 / 35 | 6832 |
| 4 | 1 | 74.0 | 94.9 | 27 / 35 | 6801 |
| 5 | 1 | 74.0 | 96.8 | 30 / 35 | 6801 |
| 6 | 1 | 74.2 | 99.0 | 33 / 35 | 6467 |
| 7 | 1 | 73.5 | 95.2 | 29 / 35 | 6640 |
| 8 | 1 | 72.8 | 92.4 | 25 / 35 | 6608 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 149 | 92% |
| cre.Karolos 0.32 | 66 | 95% |
| stelo.RamTrackSurfer 1.2 | 15 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 9 | 100% |
| stelo.AreaTargetingBot 1.1 | 9 | 100% |
| sample.Walls 1.0 | 7 | 100% |
| cw.megas.Blade 0.8 | 2 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 20 | 53% | 137 |
| cre.Karolos 0.32 | 12 | 32% | 61 |
| stelo.AreaTargetingBot 1.1 | 3 | 8% | 24 |
| stelo.RamTrackSurfer 1.2 | 2 | 5% | 20 |
| cw.megas.Blade 0.8 | 1 | 3% | 6 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 13 |
| sample.Walls 1.0 | 0 | 0% | 9 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 161093 melee ticks, 65995 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 49863 sent, 43279 reached their opponent, 12107 virtual hits (28.0% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 212 over 8 battles (26.5 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 84.7 | 135 / 280 | 2.38 | 17.8% | 35513 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 17.8% | 135 |
| rz.GlowBlowMelee 1.4 | 2.8 | 14.0% | 35 |
| florent.XSeries.X2 0.12 | 3.1 | 13.1% | 33 |
| davidalves.Phoenix 0.54 | 3.8 | 12.9% | 50 |
| pedersen.Ugluk 1.1.1 | 4.6 | 11.3% | 14 |
| oog.melee.Corsair 1.0 | 5.8 | 9.7% | 7 |
| stelo.SoJNanoMelee 1.1 | 7.3 | 6.4% | 5 |
| lunchie.Lunchbox 0.93 | 8.5 | 5.4% | 0 |
| as.FrankTheTank 1.3 | 8.9 | 5.1% | 1 |
| evd.X1 0.01 | 9.4 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.5 | 83.8 | 14 / 35 | 4341 |
| 2 | 1 | 67.7 | 86.7 | 18 / 35 | 4267 |
| 3 | 1 | 66.2 | 81.3 | 15 / 35 | 4224 |
| 4 | 1 | 68.1 | 85.7 | 19 / 35 | 4675 |
| 5 | 1 | 66.4 | 81.9 | 15 / 35 | 4209 |
| 6 | 1 | 67.4 | 85.1 | 15 / 35 | 4315 |
| 7 | 1 | 69.1 | 89.2 | 22 / 35 | 4714 |
| 8 | 1 | 68.0 | 84.1 | 17 / 35 | 4768 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 49 | 78% |
| florent.XSeries.X2 0.12 | 46 | 76% |
| davidalves.Phoenix 0.54 | 41 | 73% |
| pedersen.Ugluk 1.1.1 | 25 | 84% |
| oog.melee.Corsair 1.0 | 8 | 88% |
| stelo.SoJNanoMelee 1.1 | 2 | 100% |
| as.FrankTheTank 1.3 | 2 | 50% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 145 of 280 rounds, at a mean tick of 736. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 36 | 25% | 71 |
| florent.XSeries.X2 0.12 | 33 | 23% | 70 |
| davidalves.Phoenix 0.54 | 33 | 23% | 54 |
| pedersen.Ugluk 1.1.1 | 17 | 12% | 33 |
| oog.melee.Corsair 1.0 | 14 | 10% | 29 |
| stelo.SoJNanoMelee 1.1 | 5 | 3% | 9 |
| lunchie.Lunchbox 0.93 | 3 | 2% | 6 |
| as.FrankTheTank 1.3 | 3 | 2% | 5 |
| evd.X1 0.01 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 182463 melee ticks, 62340 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59087 sent, 52378 reached their opponent, 9156 virtual hits (17.5% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 89.2 | 198 / 280 | 1.97 | 19.5% | 35115 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.5% | 198 |
| voidious.mini.BrokenSword 2.0.3 | 2.1 | 13.6% | 21 |
| voidious.micro.BlitzBat 1.05 | 2.9 | 12.8% | 14 |
| jdw.Hurricane 1.4 | 4.0 | 11.6% | 19 |
| gre.svman4.Morfeas 1.4.1 | 5.6 | 9.2% | 9 |
| ds.Oo 2.2 | 5.9 | 8.6% | 9 |
| awesomeness.Elite 1.0 | 7.1 | 7.5% | 2 |
| adt.Ar2 1.1 | 7.8 | 6.8% | 2 |
| gjr.Cephalosporin 0.1 | 8.6 | 5.9% | 6 |
| amk.ChumbaMini 0.2 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 94.3 | 26 / 35 | 4595 |
| 2 | 1 | 67.9 | 85.1 | 24 / 35 | 4207 |
| 3 | 1 | 68.6 | 87.0 | 23 / 35 | 4611 |
| 4 | 1 | 70.4 | 94.0 | 27 / 35 | 4254 |
| 5 | 1 | 70.8 | 93.0 | 28 / 35 | 4574 |
| 6 | 1 | 67.2 | 82.2 | 21 / 35 | 4212 |
| 7 | 1 | 67.9 | 84.4 | 20 / 35 | 4279 |
| 8 | 1 | 70.7 | 94.0 | 29 / 35 | 4383 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 70 | 94% |
| voidious.micro.BlitzBat 1.05 | 57 | 93% |
| jdw.Hurricane 1.4 | 46 | 91% |
| gre.svman4.Morfeas 1.4.1 | 14 | 86% |
| ds.Oo 2.2 | 11 | 73% |
| gjr.Cephalosporin 0.1 | 8 | 63% |
| awesomeness.Elite 1.0 | 7 | 100% |
| adt.Ar2 1.1 | 5 | 80% |
| amk.ChumbaMini 0.2 | 1 | 100% |

Hadur died in 82 of 280 rounds, at a mean tick of 613. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 17 | 21% | 48 |
| voidious.mini.BrokenSword 2.0.3 | 16 | 20% | 72 |
| jdw.Hurricane 1.4 | 12 | 15% | 47 |
| awesomeness.Elite 1.0 | 8 | 10% | 23 |
| gre.svman4.Morfeas 1.4.1 | 8 | 10% | 23 |
| adt.Ar2 1.1 | 8 | 10% | 19 |
| ds.Oo 2.2 | 7 | 9% | 26 |
| gjr.Cephalosporin 0.1 | 6 | 7% | 17 |
| amk.ChumbaMini 0.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 163382 melee ticks, 41057 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57117 sent, 50746 reached their opponent, 7956 virtual hits (15.7% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 93.9 | 214 / 280 | 1.55 | 21.8% | 55273 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.8% | 214 |
| ak.Fermat 2.0 | 2.0 | 14.7% | 34 |
| shu.nitro.LENIN .T34 | 3.5 | 11.8% | 16 |
| lrem.Spectre 0.4.4 | 3.8 | 12.1% | 9 |
| js.PinBall 1.6 | 5.0 | 10.5% | 4 |
| jaybot.adv.bots.JayBot 2.0 | 5.8 | 9.7% | 0 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.6% | 3 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.5% | 0 |
| sample.SpinBot 1.0 | 9.0 | 4.0% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 96.2 | 27 / 35 | 7127 |
| 2 | 1 | 72.7 | 92.1 | 25 / 35 | 6906 |
| 3 | 1 | 72.9 | 92.4 | 28 / 35 | 6824 |
| 4 | 1 | 72.6 | 93.3 | 25 / 35 | 7003 |
| 5 | 1 | 73.5 | 94.6 | 29 / 35 | 7161 |
| 6 | 1 | 73.3 | 94.6 | 27 / 35 | 7101 |
| 7 | 1 | 71.8 | 93.0 | 25 / 35 | 6259 |
| 8 | 1 | 73.4 | 94.9 | 28 / 35 | 6892 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 88 | 84% |
| shu.nitro.LENIN .T34 | 58 | 93% |
| lrem.Spectre 0.4.4 | 48 | 96% |
| jaybot.adv.bots.JayBot 2.0 | 18 | 100% |
| js.PinBall 1.6 | 14 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 7 | 100% |
| gh.mini.GrubbmOne 1.0 | 2 | 50% |

Hadur died in 67 of 280 rounds, at a mean tick of 917. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 22 | 33% | 84 |
| shu.nitro.LENIN .T34 | 18 | 27% | 79 |
| lrem.Spectre 0.4.4 | 9 | 13% | 51 |
| js.PinBall 1.6 | 9 | 13% | 28 |
| jaybot.adv.bots.JayBot 2.0 | 4 | 6% | 20 |
| gh.mini.GrubbmOne 1.0 | 4 | 6% | 5 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 1% | 10 |
| sample.SpinBot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 204846 melee ticks, 67706 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 24 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63668 sent, 57260 reached their opponent, 13082 virtual hits (22.8% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 84.0 | 208 / 280 | 2.44 | 19.6% | 44805 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.1 | 19.6% | 208 |
| mk.Alpha 0.2.1 | 2.1 | 13.0% | 31 |
| EH.Eagle 1.0.6 | 2.9 | 11.2% | 7 |
| techdude.kombat.FlamingKombat 1.5 | 5.1 | 9.6% | 4 |
| wee.Gem 1.8.4 | 5.3 | 9.5% | 15 |
| throxbot.ThroxBot 0.1 | 5.5 | 9.1% | 5 |
| sheldor.melee.nano.TestMelee 0.1 | 6.4 | 8.9% | 10 |
| joe.ADinosaur 1.0 | 7.8 | 8.3% | 0 |
| caimano.Furia_Ceca 0.22 | 9.0 | 6.7% | 0 |
| cs.Grudge 1.0 | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 96.2 | 33 / 35 | 5959 |
| 2 | 1 | 73.1 | 99.0 | 33 / 35 | 6108 |
| 3 | 1 | 67.0 | 72.7 | 20 / 35 | 5815 |
| 4 | 1 | 73.0 | 96.8 | 33 / 35 | 6102 |
| 5 | 2 | 60.8 | 59.0 | 13 / 35 | 4725 |
| 6 | 1 | 71.2 | 94.6 | 29 / 35 | 5631 |
| 7 | 1 | 71.2 | 94.6 | 31 / 35 | 5142 |
| 8 | 1 | 62.2 | 58.7 | 16 / 35 | 5323 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 91 | 97% |
| EH.Eagle 1.0.6 | 43 | 100% |
| throxbot.ThroxBot 0.1 | 22 | 95% |
| techdude.kombat.FlamingKombat 1.5 | 18 | 100% |
| wee.Gem 1.8.4 | 13 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 13 | 85% |
| joe.ADinosaur 1.0 | 8 | 100% |
| caimano.Furia_Ceca 0.22 | 6 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 428. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cs.Grudge 1.0 | 21 | 28% | 23 |
| mk.Alpha 0.2.1 | 15 | 20% | 84 |
| techdude.kombat.FlamingKombat 1.5 | 8 | 11% | 33 |
| EH.Eagle 1.0.6 | 7 | 9% | 47 |
| caimano.Furia_Ceca 0.22 | 7 | 9% | 15 |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 7% | 26 |
| joe.ADinosaur 1.0 | 5 | 7% | 12 |
| wee.Gem 1.8.4 | 4 | 5% | 19 |
| throxbot.ThroxBot 0.1 | 2 | 3% | 20 |

Posture (Hadur's M records, 267 rounds): 157590 melee ticks, 48720 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 35 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 51470 sent, 44990 reached their opponent, 10513 virtual hits (23.4% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 90.2 | 193 / 280 | 1.88 | 19.1% | 34563 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.1% | 193 |
| kid.test.NightFox .2 | 2.0 | 14.8% | 39 |
| uji.Antique 1.0 | 3.1 | 11.9% | 26 |
| pfvicm.Sobieski 7.2.3b | 4.4 | 10.5% | 4 |
| qohnil.blot.BlotBot 3.61 | 4.5 | 10.5% | 14 |
| amk.ChumbaWumba 0.3 | 6.3 | 8.1% | 2 |
| ahr.ice.Ice 1.0.2 | 6.8 | 8.1% | 1 |
| matt.advanced.Katana 1.0 | 8.3 | 6.3% | 1 |
| stelo.Lifestealer 1.0 | 9.1 | 5.7% | 0 |
| stelo.PianistNano 1.2 | 9.6 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 97.1 | 30 / 35 | 4833 |
| 2 | 1 | 67.9 | 87.9 | 22 / 35 | 4301 |
| 3 | 1 | 68.2 | 87.0 | 22 / 35 | 4377 |
| 4 | 1 | 70.4 | 94.3 | 27 / 35 | 4615 |
| 5 | 1 | 68.1 | 89.2 | 23 / 35 | 4086 |
| 6 | 1 | 68.2 | 88.6 | 22 / 35 | 4287 |
| 7 | 1 | 67.3 | 88.3 | 22 / 35 | 3997 |
| 8 | 1 | 68.5 | 89.5 | 25 / 35 | 4067 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 105 | 90% |
| uji.Antique 1.0 | 59 | 93% |
| qohnil.blot.BlotBot 3.61 | 17 | 76% |
| ahr.ice.Ice 1.0.2 | 12 | 100% |
| pfvicm.Sobieski 7.2.3b | 10 | 80% |
| amk.ChumbaWumba 0.3 | 7 | 100% |
| matt.advanced.Katana 1.0 | 3 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 661. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 25 | 28% | 76 |
| kid.test.NightFox .2 | 22 | 25% | 71 |
| pfvicm.Sobieski 7.2.3b | 15 | 17% | 30 |
| qohnil.blot.BlotBot 3.61 | 12 | 14% | 47 |
| amk.ChumbaWumba 0.3 | 6 | 7% | 15 |
| ahr.ice.Ice 1.0.2 | 3 | 3% | 21 |
| matt.advanced.Katana 1.0 | 3 | 3% | 9 |
| stelo.Lifestealer 1.0 | 1 | 1% | 4 |
| stelo.PianistNano 1.2 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 166714 melee ticks, 49501 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 55547 sent, 49024 reached their opponent, 6722 virtual hits (13.7% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 206 over 8 battles (25.8 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.4 | 192 / 280 | 1.78 | 20.6% | 41669 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 20.6% | 192 |
| deewiant.Anomaly 0.2 | 2.1 | 15.2% | 38 |
| zyx.mega.YersiniaPestis 3.1 | 2.9 | 14.3% | 38 |
| myl.micro.Troodon 1.10 | 4.0 | 12.5% | 6 |
| jok.PheonixM 0.1.2 | 5.0 | 10.6% | 3 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.0% | 2 |
| fullsail.TimbotNoPrediction 1.0 | 7.5 | 5.6% | 0 |
| DBall.Anarchy 0.1 | 7.8 | 5.1% | 2 |
| ap.Frederick 1.1 | 9.3 | 4.1% | 0 |
| jangs.ns51 1.0 | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 94.0 | 27 / 35 | 5509 |
| 2 | 1 | 70.9 | 90.2 | 24 / 35 | 5038 |
| 3 | 1 | 70.7 | 88.6 | 24 / 35 | 5083 |
| 4 | 1 | 71.9 | 94.3 | 25 / 35 | 5146 |
| 5 | 1 | 71.4 | 91.1 | 22 / 35 | 5278 |
| 6 | 1 | 71.1 | 89.8 | 24 / 35 | 5036 |
| 7 | 1 | 71.8 | 93.7 | 24 / 35 | 5301 |
| 8 | 1 | 70.9 | 89.5 | 22 / 35 | 5278 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 115 | 83% |
| zyx.mega.YersiniaPestis 3.1 | 50 | 82% |
| myl.micro.Troodon 1.10 | 33 | 100% |
| jok.PheonixM 0.1.2 | 18 | 100% |
| DBall.Anarchy 0.1 | 2 | 100% |
| ap.Frederick 1.1 | 1 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 956. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 38 | 43% | 121 |
| zyx.mega.YersiniaPestis 3.1 | 33 | 38% | 88 |
| myl.micro.Troodon 1.10 | 8 | 9% | 36 |
| jok.PheonixM 0.1.2 | 8 | 9% | 22 |
| ph.melee.ArcherME 0.3 | 1 | 1% | 4 |
| DBall.Anarchy 0.1 | 0 | 0% | 4 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 2 |
| jangs.ns51 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 268 rounds): 224136 melee ticks, 97353 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 102 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 102 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 70742 sent, 64211 reached their opponent, 9448 virtual hits (14.7% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26mz against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 81.9 | 119 / 280 | 2.45 | 19.1% | 35790 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.1% | 119 |
| darkcanuck.B26354 1.06 | 2.5 | 15.6% | 74 |
| oog.melee.Capulet 1.2 | 3.0 | 14.8% | 42 |
| stelo.PastFuture 2.3.2 | 3.5 | 13.9% | 28 |
| intruder.PrairieWolf 2.61 | 5.6 | 9.6% | 6 |
| tripphippy.Alice 1.1 | 6.1 | 8.7% | 4 |
| ntc.Opposite 1.5 | 6.8 | 8.1% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.5 | 7.3% | 7 |
| GarmBox.Anger 1.0 | 9.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.9 | 78.9 | 13 / 35 | 4295 |
| 2 | 1 | 66.4 | 81.1 | 14 / 35 | 4558 |
| 3 | 1 | 67.9 | 86.4 | 17 / 35 | 4588 |
| 4 | 1 | 65.3 | 77.5 | 11 / 35 | 4622 |
| 5 | 1 | 66.8 | 80.4 | 15 / 35 | 4588 |
| 6 | 1 | 67.1 | 82.5 | 17 / 35 | 4285 |
| 7 | 1 | 66.5 | 83.9 | 14 / 35 | 4142 |
| 8 | 1 | 68.7 | 84.6 | 18 / 35 | 4712 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 57 | 54% |
| oog.melee.Capulet 1.2 | 47 | 70% |
| stelo.PastFuture 2.3.2 | 39 | 77% |
| fowl3628800.LightningBolt 2.6.0 | 10 | 80% |
| intruder.PrairieWolf 2.61 | 10 | 90% |
| tripphippy.Alice 1.1 | 8 | 75% |
| ntc.Opposite 1.5 | 2 | 100% |

Hadur died in 161 of 280 rounds, at a mean tick of 939. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 53 | 33% | 86 |
| oog.melee.Capulet 1.2 | 36 | 22% | 73 |
| stelo.PastFuture 2.3.2 | 34 | 21% | 68 |
| tripphippy.Alice 1.1 | 13 | 8% | 16 |
| intruder.PrairieWolf 2.61 | 11 | 7% | 22 |
| ntc.Opposite 1.5 | 7 | 4% | 8 |
| fowl3628800.LightningBolt 2.6.0 | 7 | 4% | 7 |

Posture (Hadur's M records, 267 rounds): 213041 melee ticks, 70004 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 46 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61030 sent, 55112 reached their opponent, 9153 virtual hits (16.6% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 212 over 8 battles (26.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 84.8 | 126 / 280 | 2.36 | 17.7% | 34291 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.3 | 17.7% | 126 |
| abc.Shadow 3.84i | 1.8 | 16.9% | 92 |
| gh.mini.Griezel 0.2 | 3.1 | 13.2% | 40 |
| spinnercat.micro.Tyger 0.1 | 4.4 | 11.1% | 7 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.3% | 12 |
| gh.nano.Grofvuil 0.2 | 6.3 | 8.2% | 3 |
| timmit.nano.TimDog 0.33 | 6.8 | 6.9% | 0 |
| fm.mammillarias 1.3 | 8.5 | 5.3% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.6 | 5.1% | 1 |
| tlp.ThreeLeggedPig 1 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 88.9 | 19 / 35 | 4483 |
| 2 | 1 | 67.4 | 84.1 | 16 / 35 | 4261 |
| 3 | 2 | 65.9 | 81.0 | 11 / 35 | 4303 |
| 4 | 2 | 66.3 | 81.3 | 14 / 35 | 4162 |
| 5 | 1 | 67.9 | 87.3 | 17 / 35 | 4421 |
| 6 | 1 | 67.4 | 85.7 | 15 / 35 | 4356 |
| 7 | 1 | 67.1 | 82.5 | 17 / 35 | 4171 |
| 8 | 1 | 68.2 | 87.9 | 17 / 35 | 4134 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 85 | 56% |
| gh.mini.Griezel 0.2 | 62 | 71% |
| d414.nano.Quantum 1.0.0 | 16 | 81% |
| spinnercat.micro.Tyger 0.1 | 14 | 93% |
| gh.nano.Grofvuil 0.2 | 4 | 75% |
| timmit.nano.TimDog 0.33 | 3 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 3 | 67% |

Hadur died in 155 of 280 rounds, at a mean tick of 864. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 65 | 42% | 118 |
| gh.mini.Griezel 0.2 | 41 | 26% | 81 |
| d414.nano.Quantum 1.0.0 | 15 | 10% | 26 |
| spinnercat.micro.Tyger 0.1 | 11 | 7% | 21 |
| timmit.nano.TimDog 0.33 | 9 | 6% | 12 |
| gh.nano.Grofvuil 0.2 | 5 | 3% | 11 |
| fm.mammillarias 1.3 | 4 | 3% | 5 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 4 |
| tlp.ThreeLeggedPig 1 | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 205058 melee ticks, 67063 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 56 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 64331 sent, 57655 reached their opponent, 8684 virtual hits (15.1% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 282 over 8 battles (35.3 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 91.9 | 203 / 280 | 1.73 | 19.6% | 38397 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.6% | 203 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 13.8% | 32 |
| apc.botM 3.0 | 3.4 | 11.5% | 17 |
| vjik.UnViolation 1.1 | 4.9 | 9.5% | 6 |
| lxx.ConceptA 0.8 | 4.9 | 9.8% | 7 |
| bayen.UbaMicro 1.4 | 5.0 | 9.3% | 9 |
| panzer.Panzer 0.2 | 7.5 | 7.6% | 1 |
| yk.JahMicro 1.0 | 7.5 | 7.4% | 4 |
| conscience.Electron 1.3g | 9.0 | 6.5% | 1 |
| donjezza.Jezza 1.0 | 9.9 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 90.5 | 26 / 35 | 4978 |
| 2 | 1 | 70.0 | 95.9 | 27 / 35 | 4836 |
| 3 | 1 | 69.1 | 92.1 | 25 / 35 | 4573 |
| 4 | 1 | 70.8 | 96.2 | 28 / 35 | 5100 |
| 5 | 1 | 67.5 | 86.3 | 22 / 35 | 4495 |
| 6 | 1 | 68.5 | 89.5 | 22 / 35 | 4657 |
| 7 | 1 | 69.3 | 92.4 | 27 / 35 | 4791 |
| 8 | 1 | 69.6 | 92.1 | 26 / 35 | 4967 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 118 | 84% |
| apc.botM 3.0 | 37 | 84% |
| lxx.ConceptA 0.8 | 22 | 91% |
| vjik.UnViolation 1.1 | 18 | 94% |
| yk.JahMicro 1.0 | 14 | 100% |
| bayen.UbaMicro 1.4 | 9 | 89% |
| donjezza.Jezza 1.0 | 9 | 100% |
| panzer.Panzer 0.2 | 3 | 100% |
| conscience.Electron 1.3g | 2 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 684. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 28 | 36% | 124 |
| apc.botM 3.0 | 17 | 22% | 50 |
| lxx.ConceptA 0.8 | 10 | 13% | 26 |
| vjik.UnViolation 1.1 | 7 | 9% | 31 |
| bayen.UbaMicro 1.4 | 6 | 8% | 15 |
| panzer.Panzer 0.2 | 5 | 6% | 8 |
| yk.JahMicro 1.0 | 3 | 4% | 16 |
| conscience.Electron 1.3g | 2 | 3% | 8 |
| donjezza.Jezza 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 162512 melee ticks, 75241 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 54888 sent, 48362 reached their opponent, 8222 virtual hits (17.0% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 226 over 8 battles (28.3 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.3 | 171 / 280 | 1.96 | 19.8% | 41403 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.8% | 171 |
| maribo.Quester 0.3 | 2.0 | 15.8% | 46 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 13.0% | 33 |
| gre.svman4.Leonidas 1.3.2 | 4.1 | 11.2% | 17 |
| labg.Cataclysm 2.05 | 5.0 | 10.2% | 9 |
| baal.nano.N 1.42 | 6.3 | 8.6% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.5 | 8.0% | 2 |
| zyx.micro.Ant 1.1 | 8.3 | 5.1% | 1 |
| sanja.First 0.1 | 8.8 | 4.9% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 84.8 | 18 / 35 | 4954 |
| 2 | 1 | 70.8 | 90.5 | 21 / 35 | 5366 |
| 3 | 1 | 69.6 | 87.0 | 21 / 35 | 4940 |
| 4 | 1 | 71.4 | 91.7 | 24 / 35 | 5494 |
| 5 | 1 | 70.3 | 88.9 | 21 / 35 | 5245 |
| 6 | 1 | 70.7 | 90.2 | 24 / 35 | 5204 |
| 7 | 1 | 69.7 | 89.5 | 20 / 35 | 4999 |
| 8 | 1 | 70.8 | 91.7 | 22 / 35 | 5201 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 89 | 88% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 49 | 78% |
| gre.svman4.Leonidas 1.3.2 | 30 | 90% |
| labg.Cataclysm 2.05 | 23 | 83% |
| kinsen.melee.Angsaichmophobia 1.8c | 6 | 83% |
| zyx.micro.Ant 1.1 | 2 | 100% |
| sanja.First 0.1 | 1 | 100% |
| baal.nano.N 1.42 | 1 | 100% |

Hadur died in 110 of 280 rounds, at a mean tick of 966. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 36 | 33% | 99 |
| gre.svman4.Leonidas 1.3.2 | 26 | 24% | 49 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 25 | 23% | 66 |
| labg.Cataclysm 2.05 | 8 | 7% | 26 |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 7% | 16 |
| zyx.micro.Ant 1.1 | 4 | 4% | 7 |
| baal.nano.N 1.42 | 3 | 3% | 13 |
| sanja.First 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 225090 melee ticks, 75877 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 70621 sent, 64071 reached their opponent, 8632 virtual hits (13.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 206 over 8 battles (25.8 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 89.6 | 154 / 280 | 1.94 | 19.5% | 44989 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.5% | 154 |
| kid.Gladiator .7.2 | 2.4 | 16.2% | 56 |
| stelo.Spread 0.9 | 2.6 | 15.5% | 52 |
| jcs.Seth 1.8 | 4.4 | 11.2% | 16 |
| tcf.Reach 3 | 4.6 | 10.7% | 2 |
| cli.Dancer 1.1 | 6.0 | 9.1% | 3 |
| ratosh.Wesco 1.4 | 7.0 | 7.3% | 0 |
| amk.Punbot.Punbot 0.01 | 8.1 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.1 | 3.1% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 87.3 | 19 / 35 | 5762 |
| 2 | 1 | 71.1 | 90.8 | 18 / 35 | 6005 |
| 3 | 1 | 71.0 | 92.1 | 23 / 35 | 5477 |
| 4 | 1 | 71.4 | 92.4 | 21 / 35 | 5777 |
| 5 | 1 | 71.4 | 91.7 | 22 / 35 | 5848 |
| 6 | 1 | 70.6 | 91.1 | 23 / 35 | 5405 |
| 7 | 1 | 69.4 | 86.0 | 16 / 35 | 5412 |
| 8 | 1 | 68.4 | 85.4 | 12 / 35 | 5303 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 85 | 78% |
| stelo.Spread 0.9 | 80 | 75% |
| jcs.Seth 1.8 | 19 | 74% |
| tcf.Reach 3 | 9 | 89% |
| cli.Dancer 1.1 | 6 | 83% |
| ratosh.Wesco 1.4 | 1 | 100% |

Hadur died in 130 of 280 rounds, at a mean tick of 1020. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 46 | 35% | 96 |
| stelo.Spread 0.9 | 42 | 32% | 104 |
| jcs.Seth 1.8 | 21 | 16% | 43 |
| tcf.Reach 3 | 12 | 9% | 22 |
| cli.Dancer 1.1 | 5 | 4% | 12 |
| ratosh.Wesco 1.4 | 1 | 1% | 3 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 221662 melee ticks, 113072 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66414 sent, 59992 reached their opponent, 9467 virtual hits (15.8% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 183 over 8 battles (22.9 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 85.4 | 94 / 280 | 2.31 | 17.1% | 32751 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 19.1% | 157 |
| hadur117.Hadur 3.26mz | 1.9 | 17.1% | 94 |
| gh.mini.Gruwel 0.9 | 3.5 | 12.8% | 17 |
| rz.HawkOnFire 0.1 | 4.0 | 11.5% | 4 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.5 | 11.5% | 10 |
| wit.Chuliath 1.0 | 6.1 | 7.4% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.5 | 5.6% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.5 | 5.6% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.5 | 85.4 | 12 / 35 | 3871 |
| 2 | 2 | 67.6 | 86.0 | 15 / 35 | 4110 |
| 3 | 1 | 68.6 | 90.8 | 16 / 35 | 4286 |
| 4 | 2 | 65.0 | 80.3 | 6 / 35 | 3778 |
| 5 | 2 | 67.9 | 87.6 | 12 / 35 | 4552 |
| 6 | 2 | 66.4 | 84.8 | 9 / 35 | 4058 |
| 7 | 2 | 66.7 | 84.4 | 9 / 35 | 4230 |
| 8 | 2 | 66.6 | 84.1 | 15 / 35 | 3866 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 135 | 39% |
| gh.mini.Gruwel 0.9 | 28 | 71% |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 67% |
| rz.HawkOnFire 0.1 | 8 | 88% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 188 of 280 rounds, at a mean tick of 1075. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 109 | 58% | 166 |
| dmh.robocode.robot.BlackDeath 9.2 | 27 | 14% | 37 |
| gh.mini.Gruwel 0.9 | 26 | 14% | 44 |
| rz.HawkOnFire 0.1 | 16 | 9% | 23 |
| wit.Chuliath 1.0 | 4 | 2% | 6 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 2% | 3 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 195733 melee ticks, 143496 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 42 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58947 sent, 52251 reached their opponent, 7803 virtual hits (14.9% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 292 over 8 battles (36.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 95.0 | 223 / 280 | 1.45 | 21.8% | 47615 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.8% | 223 |
| alpha.RainingFire 1.0 | 3.0 | 12.4% | 20 |
| bzdp.Pansy 2.1 | 3.0 | 12.1% | 14 |
| bvh.micro.Freya 0.3 | 3.9 | 11.1% | 10 |
| mz.Cork 0.1 | 4.5 | 10.7% | 10 |
| bvh.mini.Fenrir 0.39 | 6.3 | 9.4% | 1 |
| m3thos.Eva02 0.7.1 | 6.4 | 9.3% | 2 |
| squidM.TentalceMeleeNano 1.1 | 8.3 | 5.3% | 1 |
| dl.BetterWalls 1.0 | 8.8 | 4.7% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 98.1 | 31 / 35 | 6328 |
| 2 | 1 | 71.7 | 92.4 | 24 / 35 | 5909 |
| 3 | 1 | 72.7 | 95.2 | 27 / 35 | 6166 |
| 4 | 1 | 71.8 | 93.0 | 27 / 35 | 5939 |
| 5 | 1 | 73.0 | 96.8 | 29 / 35 | 6180 |
| 6 | 1 | 72.5 | 94.9 | 28 / 35 | 5917 |
| 7 | 1 | 73.6 | 98.7 | 33 / 35 | 6052 |
| 8 | 1 | 70.2 | 90.5 | 24 / 35 | 5124 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 63 | 95% |
| bvh.micro.Freya 0.3 | 49 | 86% |
| alpha.RainingFire 1.0 | 46 | 87% |
| mz.Cork 0.1 | 43 | 100% |
| bvh.mini.Fenrir 0.39 | 17 | 100% |
| m3thos.Eva02 0.7.1 | 16 | 94% |
| sample.MyFirstRobot 1.0 | 4 | 100% |
| squidM.TentalceMeleeNano 1.1 | 1 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 822. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 17 | 30% | 54 |
| bzdp.Pansy 2.1 | 16 | 28% | 63 |
| bvh.micro.Freya 0.3 | 12 | 21% | 55 |
| bvh.mini.Fenrir 0.39 | 5 | 9% | 19 |
| mz.Cork 0.1 | 4 | 7% | 49 |
| m3thos.Eva02 0.7.1 | 2 | 4% | 27 |
| dl.BetterWalls 1.0 | 1 | 2% | 6 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 3 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 186766 melee ticks, 66563 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63128 sent, 56791 reached their opponent, 11067 virtual hits (19.5% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 361 over 8 battles (45.1 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 89.8 | 216 / 280 | 1.92 | 19.8% | 47044 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.8% | 216 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.3 | 10.5% | 10 |
| germ.TheMind .2 | 3.8 | 9.9% | 10 |
| agrach.Dalek 1.0 | 5.1 | 9.3% | 13 |
| EBBU.Sim2 1.02 | 5.5 | 9.1% | 0 |
| mn.nano.perceptual.Impact 1.3.0 | 6.0 | 8.8% | 5 |
| stelo.UntouchableNano 1.3 | 6.5 | 8.5% | 11 |
| lmk.ACPFinal 0.1 | 7.0 | 8.4% | 5 |
| mb.Beast 0.1 | 7.3 | 8.5% | 6 |
| skm.Ryubot 1.0 | 9.6 | 7.2% | 6 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 92.4 | 28 / 35 | 6043 |
| 2 | 1 | 71.0 | 97.1 | 30 / 35 | 6395 |
| 3 | 1 | 68.0 | 87.3 | 27 / 35 | 5537 |
| 4 | 1 | 70.3 | 94.3 | 30 / 35 | 6105 |
| 5 | 1 | 70.1 | 93.3 | 29 / 35 | 6010 |
| 6 | 1 | 66.7 | 81.0 | 23 / 35 | 5460 |
| 7 | 1 | 65.5 | 80.3 | 20 / 35 | 5292 |
| 8 | 1 | 70.2 | 92.4 | 29 / 35 | 6202 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 40 | 88% |
| mb.Beast 0.1 | 32 | 97% |
| agrach.Dalek 1.0 | 32 | 97% |
| germ.TheMind .2 | 30 | 90% |
| stelo.UntouchableNano 1.3 | 29 | 93% |
| EBBU.Sim2 1.02 | 24 | 100% |
| skm.Ryubot 1.0 | 21 | 95% |
| lmk.ACPFinal 0.1 | 17 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 75% |

Hadur died in 67 of 280 rounds, at a mean tick of 424. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 19 | 28% | 52 |
| mn.nano.perceptual.Impact 1.3.0 | 14 | 21% | 18 |
| stelo.UntouchableNano 1.3 | 8 | 12% | 33 |
| agrach.Dalek 1.0 | 7 | 10% | 55 |
| germ.TheMind .2 | 7 | 10% | 21 |
| lmk.ACPFinal 0.1 | 5 | 7% | 29 |
| mb.Beast 0.1 | 4 | 6% | 27 |
| EBBU.Sim2 1.02 | 1 | 1% | 25 |
| skm.Ryubot 1.0 | 1 | 1% | 12 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 123717 melee ticks, 33650 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 40547 sent, 34487 reached their opponent, 9589 virtual hits (27.8% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 251 over 8 battles (31.4 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 89.3 | 168 / 280 | 1.96 | 19.2% | 39542 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 19.2% | 168 |
| justin.Mallais 14.0 | 2.0 | 15.7% | 63 |
| bvh.mini.Freya 0.55 | 3.0 | 12.9% | 10 |
| cs.Wren 1.0 | 4.9 | 9.9% | 3 |
| bts.mega.Gnarly 1.4 | 5.0 | 10.5% | 17 |
| kdf.KoulDestroyer 1.0 | 5.4 | 9.6% | 9 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.1 | 7.8% | 3 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.6 | 6.9% | 5 |
| matt.UnderDark3 2.4.34 | 9.3 | 4.3% | 2 |
| bzdp.BoxCar 2.0 | 9.8 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 87.9 | 19 / 35 | 4861 |
| 2 | 1 | 71.7 | 92.4 | 27 / 35 | 5677 |
| 3 | 1 | 70.1 | 92.1 | 23 / 35 | 4884 |
| 4 | 1 | 68.4 | 87.6 | 19 / 35 | 4764 |
| 5 | 1 | 68.8 | 88.9 | 17 / 35 | 4953 |
| 6 | 1 | 69.2 | 88.6 | 21 / 35 | 4918 |
| 7 | 1 | 69.0 | 88.3 | 20 / 35 | 4648 |
| 8 | 1 | 69.0 | 88.9 | 22 / 35 | 4837 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 107 | 70% |
| bvh.mini.Freya 0.55 | 40 | 88% |
| bts.mega.Gnarly 1.4 | 27 | 85% |
| cs.Wren 1.0 | 18 | 94% |
| kdf.KoulDestroyer 1.0 | 14 | 86% |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 100% |
| matt.UnderDark3 2.4.34 | 2 | 50% |

Hadur died in 112 of 280 rounds, at a mean tick of 789. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 49 | 44% | 112 |
| bts.mega.Gnarly 1.4 | 18 | 16% | 49 |
| bvh.mini.Freya 0.55 | 16 | 14% | 42 |
| cs.Wren 1.0 | 10 | 9% | 29 |
| kdf.KoulDestroyer 1.0 | 8 | 7% | 20 |
| davidalves.net.DuelistNanoMelee 1.01 | 6 | 5% | 10 |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 4% | 13 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 5 |

Posture (Hadur's M records, 264 rounds): 184370 melee ticks, 56364 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 35 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 58858 sent, 52188 reached their opponent, 10514 virtual hits (20.1% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26mz against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 93.0 | 205 / 280 | 1.56 | 22.9% | 45887 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 22.9% | 205 |
| bvh.fry.Freya 0.82 | 2.0 | 16.4% | 22 |
| az.Ololobot 0.2.4 | 3.0 | 14.2% | 45 |
| winamp32.micro.MicroMacro 1.0 | 4.5 | 9.2% | 3 |
| apollokidd.ApolloKidd 0.9 | 5.5 | 8.7% | 0 |
| gimp.GimpBot 0.1 | 5.9 | 8.6% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 6.6 | 7.9% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.0 | 6.6% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 94.6 | 25 / 35 | 5880 |
| 2 | 1 | 71.5 | 95.0 | 27 / 35 | 5509 |
| 3 | 1 | 69.7 | 87.1 | 19 / 35 | 5844 |
| 4 | 1 | 70.2 | 90.0 | 27 / 35 | 5457 |
| 5 | 1 | 70.8 | 93.2 | 23 / 35 | 5663 |
| 6 | 1 | 71.4 | 94.6 | 26 / 35 | 5741 |
| 7 | 1 | 71.2 | 92.5 | 28 / 35 | 5718 |
| 8 | 1 | 72.4 | 96.8 | 30 / 35 | 6075 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 121 | 81% |
| bvh.fry.Freya 0.82 | 80 | 88% |
| stelo.SoRobotNanoMelee 1.2 | 11 | 100% |
| winamp32.micro.MicroMacro 1.0 | 9 | 89% |
| gimp.GimpBot 0.1 | 8 | 100% |
| apollokidd.ApolloKidd 0.9 | 6 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 3 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 75 of 280 rounds, at a mean tick of 1029. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 30 | 40% | 130 |
| bvh.fry.Freya 0.82 | 28 | 37% | 85 |
| winamp32.micro.MicroMacro 1.0 | 6 | 8% | 23 |
| gimp.GimpBot 0.1 | 5 | 7% | 15 |
| whitesquare.robots.SkynetAdvanced 1.1 | 3 | 4% | 6 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 3% | 6 |
| apollokidd.ApolloKidd 0.9 | 1 | 1% | 8 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 204297 melee ticks, 117821 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 69 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 69 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58620 sent, 52896 reached their opponent, 9308 virtual hits (17.6% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.3 | 198 / 280 | 1.79 | 20.6% | 44405 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 20.6% | 198 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.5% | 28 |
| kano.gamma.KanoGamma 1.8 | 3.1 | 13.0% | 25 |
| Polkwane.SmashMelee 1.0 | 4.5 | 10.6% | 10 |
| mz.AntiGrav 1.0 | 4.8 | 10.7% | 5 |
| alpha.BlackIce 1.0 | 6.3 | 8.6% | 2 |
| stelo.Randomness 1.0 | 6.4 | 8.7% | 11 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.5% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.9% | 0 |
| sample.Corners 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.3 | 27 / 35 | 5508 |
| 2 | 1 | 72.5 | 92.7 | 28 / 35 | 6202 |
| 3 | 1 | 69.6 | 88.3 | 21 / 35 | 5207 |
| 4 | 1 | 71.7 | 93.0 | 26 / 35 | 5319 |
| 5 | 1 | 71.0 | 89.5 | 24 / 35 | 5428 |
| 6 | 1 | 70.1 | 89.2 | 22 / 35 | 5240 |
| 7 | 1 | 70.8 | 89.8 | 24 / 35 | 5515 |
| 8 | 1 | 72.3 | 94.3 | 26 / 35 | 5986 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 82 | 90% |
| kano.gamma.KanoGamma 1.8 | 57 | 93% |
| mz.AntiGrav 1.0 | 27 | 100% |
| Polkwane.SmashMelee 1.0 | 26 | 81% |
| stelo.Randomness 1.0 | 14 | 64% |
| alpha.BlackIce 1.0 | 8 | 100% |
| amk.superstrike.SuperStrike 0.3 | 5 | 100% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 82 of 280 rounds, at a mean tick of 802. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 25 | 30% | 87 |
| kano.gamma.KanoGamma 1.8 | 18 | 22% | 71 |
| stelo.Randomness 1.0 | 12 | 15% | 30 |
| Polkwane.SmashMelee 1.0 | 12 | 15% | 30 |
| mz.AntiGrav 1.0 | 7 | 9% | 29 |
| amk.superstrike.SuperStrike 0.3 | 5 | 6% | 12 |
| alpha.BlackIce 1.0 | 3 | 4% | 15 |
| sample.Corners 1.0 | 0 | 0% | 3 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 191448 melee ticks, 66007 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 86 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62379 sent, 55742 reached their opponent, 11028 virtual hits (19.8% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 177 over 8 battles (22.1 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 86.5 | 157 / 280 | 2.21 | 18.4% | 35994 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 18.4% | 157 |
| eem.EvBotNG v12.8 | 2.0 | 16.1% | 87 |
| ary.Swarm 1.1 | 3.4 | 13.1% | 10 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.6% | 12 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 10.7% | 11 |
| shrub.Silver v048 | 6.0 | 9.4% | 3 |
| zyx.nano.Ant 1.1 | 7.1 | 7.4% | 0 |
| stelo.Mirror 1.1 | 8.4 | 5.1% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.3% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 87.3 | 20 / 35 | 4556 |
| 2 | 1 | 69.3 | 87.3 | 22 / 35 | 4792 |
| 3 | 1 | 68.1 | 85.4 | 19 / 35 | 4408 |
| 4 | 1 | 67.5 | 82.2 | 18 / 35 | 4262 |
| 5 | 1 | 68.1 | 85.1 | 18 / 35 | 4442 |
| 6 | 1 | 69.2 | 88.9 | 18 / 35 | 4625 |
| 7 | 1 | 68.7 | 87.9 | 20 / 35 | 4388 |
| 8 | 1 | 69.4 | 88.3 | 22 / 35 | 4521 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 96 | 71% |
| lessonz.robocode.Oz 0.5.0 | 47 | 94% |
| ary.Swarm 1.1 | 32 | 94% |
| simonton.nano.MeleeSeed 1.8 | 14 | 79% |
| zyx.nano.Ant 1.1 | 3 | 100% |
| shrub.Silver v048 | 2 | 0% |
| stelo.Mirror 1.1 | 1 | 100% |

Hadur died in 123 of 280 rounds, at a mean tick of 894. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 55 | 45% | 126 |
| ary.Swarm 1.1 | 23 | 19% | 51 |
| lessonz.robocode.Oz 0.5.0 | 21 | 17% | 45 |
| simonton.nano.MeleeSeed 1.8 | 15 | 12% | 32 |
| shrub.Silver v048 | 5 | 4% | 8 |
| stelo.Mirror 1.1 | 2 | 2% | 4 |
| zyx.nano.Ant 1.1 | 1 | 1% | 6 |
| jsal.Jsalbot 1.0 | 1 | 1% | 5 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 197851 melee ticks, 99039 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 131 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 131 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63315 sent, 56624 reached their opponent, 8307 virtual hits (14.7% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 8 battles (27.3 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.4 | 217 / 280 | 1.50 | 21.5% | 50206 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.5% | 217 |
| wompi.Wallaby 5.1 | 2.0 | 14.8% | 26 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.4% | 9 |
| ara.Shera 0.88 | 3.8 | 12.9% | 26 |
| amz.NanoClone 1.41 | 5.0 | 8.7% | 2 |
| dsw.StaticD 1.0 | 6.9 | 6.5% | 0 |
| maribo.IotaCT 1.1 | 7.3 | 6.0% | 0 |
| mme.NikeEnhanced 2.0 | 7.9 | 5.7% | 0 |
| stelo.MirrorMicro 1.0 | 8.0 | 5.7% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 95.6 | 28 / 35 | 6195 |
| 2 | 1 | 72.3 | 94.0 | 27 / 35 | 6411 |
| 3 | 1 | 70.4 | 89.2 | 24 / 35 | 5744 |
| 4 | 1 | 72.8 | 96.5 | 28 / 35 | 6514 |
| 5 | 1 | 72.3 | 94.3 | 27 / 35 | 6452 |
| 6 | 1 | 71.9 | 94.6 | 26 / 35 | 6299 |
| 7 | 1 | 72.1 | 95.9 | 29 / 35 | 6039 |
| 8 | 1 | 72.8 | 95.2 | 28 / 35 | 6552 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 114 | 97% |
| maribo.mini.MiniQuester 0.1 | 72 | 94% |
| ara.Shera 0.88 | 41 | 71% |
| dsw.StaticD 1.0 | 5 | 100% |
| mme.NikeEnhanced 2.0 | 2 | 100% |
| amz.NanoClone 1.41 | 2 | 50% |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 950. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 35 | 55% | 81 |
| maribo.mini.MiniQuester 0.1 | 12 | 19% | 62 |
| wompi.Wallaby 5.1 | 10 | 16% | 109 |
| amz.NanoClone 1.41 | 4 | 6% | 7 |
| dsw.StaticD 1.0 | 2 | 3% | 14 |
| stelo.MirrorMicro 1.0 | 1 | 2% | 1 |
| maribo.IotaCT 1.1 | 0 | 0% | 2 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 211361 melee ticks, 75795 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65330 sent, 58955 reached their opponent, 10746 virtual hits (18.2% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 190 over 8 battles (23.8 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 83.7 | 81 / 280 | 2.47 | 17.2% | 36281 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.9% | 165 |
| hadur117.Hadur 3.26mz | 2.0 | 17.2% | 81 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.2% | 22 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.8% | 9 |
| wcsv.melee.EngineerMelee 0.1 | 4.6 | 10.7% | 3 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.4% | 1 |
| mz.NanoGod 2.02 | 7.3 | 7.9% | 0 |
| jab.DiamondStealer 5 | 7.8 | 7.1% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.6% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.2 | 83.8 | 13 / 35 | 4515 |
| 2 | 2 | 67.8 | 85.7 | 8 / 35 | 4437 |
| 3 | 2 | 67.9 | 82.2 | 10 / 35 | 4589 |
| 4 | 2 | 67.1 | 81.0 | 9 / 35 | 4436 |
| 5 | 2 | 68.7 | 86.3 | 12 / 35 | 4629 |
| 6 | 2 | 67.7 | 82.9 | 11 / 35 | 4650 |
| 7 | 2 | 67.7 | 83.8 | 9 / 35 | 4536 |
| 8 | 2 | 67.7 | 83.8 | 9 / 35 | 4489 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 133 | 32% |
| brainfade.melee.Dusk 0.44 | 29 | 76% |
| dummy.micro.Sparrow 2.5 | 12 | 75% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 100% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 200 of 280 rounds, at a mean tick of 1617. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 132 | 66% | 169 |
| brainfade.melee.Dusk 0.44 | 24 | 12% | 51 |
| dummy.micro.Sparrow 2.5 | 19 | 10% | 28 |
| wcsv.melee.EngineerMelee 0.1 | 14 | 7% | 18 |
| Krabb.akim2.Akim2 1.1b | 4 | 2% | 7 |
| mz.NanoGod 2.02 | 3 | 2% | 4 |
| jab.DiamondStealer 5 | 3 | 2% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 202419 melee ticks, 262017 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 48 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 63191 sent, 56433 reached their opponent, 8825 virtual hits (15.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 93.7 | 212 / 280 | 1.56 | 21.7% | 50620 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 21.7% | 212 |
| stelo.Liblix 0.3.1 | 2.3 | 15.1% | 40 |
| tzu.TheArtOfWar 1.2 | 2.8 | 14.0% | 23 |
| jwirde.Gort 2.0 | 4.5 | 9.3% | 3 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.8 | 9.3% | 0 |
| disan.Chair 2.2.0 | 6.1 | 7.5% | 1 |
| wompi.Quokka 1.6 | 6.8 | 7.2% | 1 |
| stf.PanzerGeneral 0.1 | 8.0 | 6.3% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.0 | 5.2% | 0 |
| sample.Crazy 1.0 | 9.9 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 98.1 | 30 / 35 | 6497 |
| 2 | 1 | 72.6 | 94.0 | 29 / 35 | 6326 |
| 3 | 1 | 70.6 | 89.2 | 22 / 35 | 5799 |
| 4 | 1 | 71.8 | 92.4 | 23 / 35 | 6316 |
| 5 | 1 | 73.1 | 96.5 | 28 / 35 | 6542 |
| 6 | 1 | 72.2 | 93.7 | 25 / 35 | 6169 |
| 7 | 1 | 72.5 | 94.3 | 27 / 35 | 6395 |
| 8 | 1 | 72.3 | 91.7 | 28 / 35 | 6576 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 114 | 82% |
| tzu.TheArtOfWar 1.2 | 91 | 89% |
| jwirde.Gort 2.0 | 14 | 93% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 11 | 100% |
| disan.Chair 2.2.0 | 6 | 100% |
| wompi.Quokka 1.6 | 3 | 67% |
| stf.PanzerGeneral 0.1 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 2 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 891. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 30 | 44% | 133 |
| tzu.TheArtOfWar 1.2 | 17 | 25% | 76 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 10% | 18 |
| wompi.Quokka 1.6 | 5 | 7% | 10 |
| jwirde.Gort 2.0 | 4 | 6% | 24 |
| disan.Chair 2.2.0 | 3 | 4% | 10 |
| stf.PanzerGeneral 0.1 | 2 | 3% | 4 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 3 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 198156 melee ticks, 79787 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 66562 sent, 60139 reached their opponent, 12089 virtual hits (20.1% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 8 battles (34.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 89.1 | 153 / 280 | 1.98 | 20.1% | 45360 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mz | 1.0 | 20.1% | 153 |
| jje.BagPuss 1.2 | 2.9 | 11.7% | 14 |
| eem.IWillFireNoBullet v2.8 | 3.4 | 11.3% | 81 |
| myl.nano.Graviton 1.10 | 3.9 | 11.0% | 8 |
| sul.Lunar 1.1 | 4.1 | 10.7% | 12 |
| fm.claire 1.7 | 6.6 | 8.7% | 0 |
| hvilela.HVilela 0.9 | 6.9 | 8.7% | 3 |
| pez.mini.ChironexFleckeri 0.5 | 7.3 | 8.2% | 5 |
| wit.Deep7 2.0 | 9.3 | 5.3% | 4 |
| abud.ThirdRobo 1.0 | 9.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 89.8 | 20 / 35 | 5644 |
| 2 | 1 | 69.8 | 89.5 | 18 / 35 | 5837 |
| 3 | 1 | 71.4 | 92.7 | 22 / 35 | 5984 |
| 4 | 1 | 70.5 | 92.1 | 17 / 35 | 5671 |
| 5 | 1 | 70.0 | 88.6 | 21 / 35 | 5745 |
| 6 | 1 | 68.1 | 82.9 | 12 / 35 | 5600 |
| 7 | 1 | 68.7 | 86.7 | 19 / 35 | 5068 |
| 8 | 1 | 70.5 | 90.8 | 24 / 35 | 5811 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 83 | 53% |
| sul.Lunar 1.1 | 40 | 98% |
| myl.nano.Graviton 1.10 | 31 | 87% |
| jje.BagPuss 1.2 | 30 | 83% |
| pez.mini.ChironexFleckeri 0.5 | 12 | 67% |
| wit.Deep7 2.0 | 7 | 86% |
| hvilela.HVilela 0.9 | 3 | 67% |
| fm.claire 1.7 | 2 | 100% |

Hadur died in 128 of 280 rounds, at a mean tick of 1496. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 45 | 35% | 0 |
| jje.BagPuss 1.2 | 27 | 21% | 78 |
| sul.Lunar 1.1 | 17 | 13% | 61 |
| myl.nano.Graviton 1.10 | 16 | 13% | 47 |
| hvilela.HVilela 0.9 | 8 | 6% | 17 |
| pez.mini.ChironexFleckeri 0.5 | 7 | 5% | 34 |
| fm.claire 1.7 | 6 | 5% | 22 |
| wit.Deep7 2.0 | 2 | 2% | 13 |
| abud.ThirdRobo 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 246820 melee ticks, 141323 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 75744 sent, 69310 reached their opponent, 9722 virtual hits (14.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26mz against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 175 over 8 battles (21.9 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 83.3 | 96 / 280 | 2.50 | 16.8% | 34775 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 1.5 | 17.2% | 106 |
| hadur117.Hadur 3.26mz | 1.9 | 16.8% | 96 |
| kc.mini.Mirage 0.2 | 2.6 | 16.2% | 66 |
| mz.MicroSheep 1.0 | 4.0 | 10.5% | 4 |
| sadoner.killer 0.2 | 5.5 | 9.3% | 0 |
| cx.Princess 1.0 | 5.8 | 9.1% | 7 |
| arthord.NanoSatanMelee Beta | 7.0 | 6.8% | 1 |
| jeremyreeder.collective.Prophet 5 | 7.9 | 5.9% | 0 |
| kurios.DOSexe .9a | 8.9 | 5.2% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 84.4 | 10 / 35 | 4279 |
| 2 | 2 | 66.3 | 85.7 | 9 / 35 | 4292 |
| 3 | 1 | 66.7 | 82.9 | 15 / 35 | 4345 |
| 4 | 2 | 68.0 | 86.7 | 14 / 35 | 4426 |
| 5 | 1 | 67.5 | 86.7 | 12 / 35 | 4519 |
| 6 | 3 | 65.8 | 79.0 | 14 / 35 | 4389 |
| 7 | 1 | 66.6 | 83.8 | 15 / 35 | 4312 |
| 8 | 3 | 64.4 | 77.5 | 7 / 35 | 4213 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 73 | 48% |
| kc.mini.Mirage 0.2 | 66 | 68% |
| cx.Princess 1.0 | 7 | 71% |
| mz.MicroSheep 1.0 | 6 | 67% |
| arthord.NanoSatanMelee Beta | 5 | 100% |
| jeremyreeder.collective.Prophet 5 | 1 | 100% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 184 of 280 rounds, at a mean tick of 984. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 67 | 36% | 107 |
| kc.mini.Mirage 0.2 | 66 | 36% | 104 |
| mz.MicroSheep 1.0 | 14 | 8% | 20 |
| cx.Princess 1.0 | 12 | 7% | 17 |
| sadoner.killer 0.2 | 11 | 6% | 12 |
| arthord.NanoSatanMelee Beta | 5 | 3% | 9 |
| kurios.DOSexe .9a | 4 | 2% | 4 |
| mbro.Detektor3 0.1.1 | 3 | 2% | 4 |
| jeremyreeder.collective.Prophet 5 | 2 | 1% | 3 |

Posture (Hadur's M records, 269 rounds): 206350 melee ticks, 102867 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 57 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 58265 sent, 51519 reached their opponent, 7515 virtual hits (14.6% of those reached).

