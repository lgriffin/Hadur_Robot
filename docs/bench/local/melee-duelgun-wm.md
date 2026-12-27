# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 89.4 | 151 / 280 | 1.96 | 19.6% | 49161 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 19.6% | 151 |
| voidious.Diamond 1.8.28 | 2.0 | 18.2% | 100 |
| sgp.JollyNinja 3.53 | 3.1 | 11.6% | 17 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.3 | 10.8% | 3 |
| lorneswork.Predator 1.0 | 5.3 | 9.8% | 5 |
| mz.MicroGodMelee 1 | 5.4 | 9.7% | 4 |
| adt.Ar2 1.0 | 7.0 | 7.6% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.7% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.2% | 1 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 90.5 | 19 / 35 | 5689 |
| 2 | 1 | 70.0 | 90.5 | 15 / 35 | 6265 |
| 3 | 1 | 71.0 | 90.5 | 21 / 35 | 6463 |
| 4 | 1 | 70.0 | 87.6 | 19 / 35 | 6051 |
| 5 | 1 | 70.3 | 88.6 | 21 / 35 | 6157 |
| 6 | 1 | 69.7 | 86.0 | 21 / 35 | 6280 |
| 7 | 1 | 70.4 | 91.1 | 19 / 35 | 5859 |
| 8 | 1 | 70.3 | 90.2 | 16 / 35 | 6397 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 179 | 64% |
| sgp.JollyNinja 3.53 | 29 | 79% |
| mz.MicroGodMelee 1 | 8 | 63% |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 75% |
| lorneswork.Predator 1.0 | 4 | 75% |
| adt.Ar2 1.0 | 2 | 100% |

Hadur died in 131 of 280 rounds, at a mean tick of 1258. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 84 | 64% | 203 |
| sgp.JollyNinja 3.53 | 15 | 11% | 26 |
| simonton.nano.WeekendObsession_Melee 1.0 | 14 | 11% | 18 |
| lorneswork.Predator 1.0 | 6 | 5% | 10 |
| adt.Ar2 1.0 | 6 | 5% | 9 |
| mz.MicroGodMelee 1 | 4 | 3% | 11 |
| skm.butterfly 1.0 | 1 | 1% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 178776 melee ticks, 351839 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 71 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 54804 sent, 48607 reached their opponent, 9630 virtual hits (19.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 304 over 8 battles (38.0 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 88.7 | 179 / 280 | 2.02 | 20.6% | 50578 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 20.6% | 179 |
| pulsar.PulsarMax 0.8.9 | 2.1 | 13.9% | 41 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.9 | 12.6% | 22 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.1% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 9.9% | 12 |
| fnc.bandit.Bandit 5.2.0 | 6.6 | 8.2% | 0 |
| Noran.BitchingElk 0.054 | 7.0 | 8.0% | 13 |
| sch.Simone 0.3d | 7.4 | 7.8% | 10 |
| stelo.PatternRobot 1.0 | 9.3 | 4.4% | 0 |
| fullsail.SweetTea 1.1 | 9.8 | 3.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 87.9 | 20 / 35 | 6016 |
| 2 | 1 | 70.7 | 86.0 | 22 / 35 | 6461 |
| 3 | 1 | 71.2 | 90.2 | 27 / 35 | 6194 |
| 4 | 1 | 71.0 | 88.6 | 21 / 35 | 6634 |
| 5 | 1 | 70.4 | 87.3 | 20 / 35 | 6325 |
| 6 | 1 | 70.1 | 87.9 | 18 / 35 | 6118 |
| 7 | 1 | 71.7 | 91.1 | 26 / 35 | 6275 |
| 8 | 1 | 71.7 | 90.5 | 25 / 35 | 6555 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 80 | 70% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 53 | 81% |
| com.cohesiva.robocode.ManOwaR 1.0 | 30 | 100% |
| sch.Simone 0.3d | 17 | 76% |
| Noran.BitchingElk 0.054 | 17 | 94% |
| lrem.micro.SpikeSoldier 0.4 | 15 | 87% |
| fnc.bandit.Bandit 5.2.0 | 5 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 44 | 42% | 96 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 14 | 13% | 59 |
| sch.Simone 0.3d | 14 | 13% | 29 |
| com.cohesiva.robocode.ManOwaR 1.0 | 13 | 13% | 40 |
| fnc.bandit.Bandit 5.2.0 | 8 | 8% | 16 |
| Noran.BitchingElk 0.054 | 5 | 5% | 20 |
| lrem.micro.SpikeSoldier 0.4 | 4 | 4% | 14 |
| stelo.PatternRobot 1.0 | 1 | 1% | 4 |
| fullsail.SweetTea 1.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 210027 melee ticks, 70430 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 63 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 71710 sent, 65705 reached their opponent, 11437 virtual hits (17.4% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 94.4 | 250 / 280 | 1.50 | 22.6% | 62913 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 22.6% | 250 |
| radnor.DoctorBob 1.42 | 2.3 | 13.6% | 13 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.3% | 5 |
| vuen.Cake 2.51 | 3.5 | 12.4% | 11 |
| urdos.URDOS 1.3 | 5.5 | 8.1% | 1 |
| adt.Ar1 2.1 | 5.5 | 8.2% | 0 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.8% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.4 | 5.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.8 | 5.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.6 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 96.2 | 32 / 35 | 7799 |
| 2 | 1 | 72.4 | 91.7 | 31 / 35 | 7636 |
| 3 | 1 | 71.3 | 86.7 | 27 / 35 | 7365 |
| 4 | 1 | 72.8 | 93.3 | 31 / 35 | 7650 |
| 5 | 1 | 74.8 | 98.1 | 34 / 35 | 8766 |
| 6 | 1 | 73.2 | 95.6 | 31 / 35 | 7650 |
| 7 | 1 | 73.1 | 95.2 | 31 / 35 | 7771 |
| 8 | 1 | 74.5 | 98.7 | 33 / 35 | 8276 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| radnor.DoctorBob 1.42 | 103 | 99% |
| vuen.Cake 2.51 | 99 | 96% |
| kawigi.nano.Lib 1.0 | 32 | 97% |
| oa.weak.FlyMk1 0.1 | 10 | 100% |
| adt.Ar1 2.1 | 6 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 2 | 100% |
| urdos.URDOS 1.3 | 2 | 100% |

Hadur died in 30 of 280 rounds, at a mean tick of 549. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bwbaugh.nano.Tirunculus 0.0.0a | 8 | 27% | 11 |
| vuen.Cake 2.51 | 6 | 20% | 103 |
| radnor.DoctorBob 1.42 | 6 | 20% | 68 |
| urdos.URDOS 1.3 | 4 | 13% | 10 |
| kawigi.nano.Lib 1.0 | 2 | 7% | 46 |
| adt.Ar1 2.1 | 2 | 7% | 10 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 15 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 3% | 9 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 152836 melee ticks, 50755 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45452 sent, 39247 reached their opponent, 12077 virtual hits (30.8% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 196 over 8 battles (24.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 90.4 | 112 / 280 | 1.86 | 20.1% | 55586 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.3 | 20.7% | 150 |
| hadur117.Hadur 3.27.1wm | 1.8 | 20.1% | 112 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.5% | 11 |
| TNT.TNT 0.99.1 | 4.1 | 10.6% | 6 |
| josago.Jorgito 0.16 | 5.0 | 9.2% | 3 |
| css.Delitioner 0.11 | 6.3 | 6.9% | 0 |
| tj.zombie1n 1.0.1 | 6.8 | 6.2% | 0 |
| rampancy.Durandal 2.1d | 7.9 | 5.4% | 0 |
| sp.Nanos.Ember 1.1 | 9.4 | 3.8% | 0 |
| spin.Bugstard 0.012b | 9.6 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.2 | 89.2 | 12 / 35 | 7171 |
| 2 | 2 | 70.2 | 88.6 | 12 / 35 | 6388 |
| 3 | 2 | 71.6 | 92.1 | 14 / 35 | 6920 |
| 4 | 1 | 71.6 | 88.9 | 16 / 35 | 7008 |
| 5 | 1 | 71.8 | 92.1 | 15 / 35 | 7186 |
| 6 | 2 | 71.1 | 91.1 | 15 / 35 | 6517 |
| 7 | 2 | 71.9 | 92.4 | 15 / 35 | 7022 |
| 8 | 2 | 71.5 | 89.2 | 13 / 35 | 7374 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 182 | 40% |
| apc.LeeroyJenkins2 1.0 | 25 | 72% |
| TNT.TNT 0.99.1 | 21 | 81% |
| josago.Jorgito 0.16 | 3 | 67% |
| tj.zombie1n 1.0.1 | 2 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 171 of 280 rounds, at a mean tick of 2640. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 127 | 74% | 200 |
| apc.LeeroyJenkins2 1.0 | 23 | 13% | 40 |
| TNT.TNT 0.99.1 | 10 | 6% | 26 |
| josago.Jorgito 0.16 | 8 | 5% | 8 |
| rampancy.Durandal 2.1d | 1 | 1% | 1 |
| tj.zombie1n 1.0.1 | 0 | 0% | 2 |
| css.Delitioner 0.11 | 0 | 0% | 2 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 246125 melee ticks, 443398 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 44 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 72759 sent, 66530 reached their opponent, 10468 virtual hits (15.7% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 207 over 8 battles (25.9 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 84.6 | 91 / 280 | 2.39 | 17.7% | 41938 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.5 | 17.7% | 91 |
| cb.fire.Firestarter 2.0f | 2.1 | 16.9% | 114 |
| justin.DemonicRage 3.4 | 2.4 | 16.6% | 57 |
| wompi.Numbat 2.1 | 4.0 | 12.3% | 14 |
| axeBots.HataMoto 3.09 | 5.5 | 8.9% | 4 |
| ms.Ares 0.19 | 5.5 | 9.2% | 0 |
| supersample.SuperBoxBot 1.0 | 7.1 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.1 | 4.9% | 0 |
| GarmBox.Oranges 1.0 | 9.1 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 87.3 | 14 / 35 | 5557 |
| 2 | 2 | 66.7 | 80.3 | 9 / 35 | 5057 |
| 3 | 1 | 68.3 | 84.8 | 11 / 35 | 5341 |
| 4 | 1 | 68.8 | 85.1 | 15 / 35 | 5341 |
| 5 | 3 | 67.3 | 82.9 | 6 / 35 | 5198 |
| 6 | 1 | 68.1 | 84.4 | 12 / 35 | 5128 |
| 7 | 1 | 68.1 | 85.7 | 14 / 35 | 5157 |
| 8 | 2 | 68.1 | 86.0 | 10 / 35 | 5159 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 71 | 69% |
| cb.fire.Firestarter 2.0f | 63 | 25% |
| wompi.Numbat 2.1 | 21 | 76% |
| axeBots.HataMoto 3.09 | 10 | 90% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 191 of 280 rounds, at a mean tick of 1180. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 77 | 40% | 97 |
| justin.DemonicRage 3.4 | 65 | 34% | 111 |
| wompi.Numbat 2.1 | 28 | 15% | 39 |
| axeBots.HataMoto 3.09 | 9 | 5% | 16 |
| ms.Ares 0.19 | 9 | 5% | 13 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 2 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 206134 melee ticks, 125906 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 79 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59972 sent, 53329 reached their opponent, 9032 virtual hits (16.9% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.9 | 227 / 280 | 1.46 | 22.3% | 54441 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 22.3% | 227 |
| jekl.StoneGhost 0.7 | 2.3 | 14.2% | 15 |
| origin.SleepSiphon 1.7b | 2.8 | 13.3% | 25 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.4 | 11.4% | 7 |
| mld.Wisdom 1.0 | 4.6 | 10.1% | 2 |
| gg.Wolverine 2.0 | 6.1 | 8.0% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 6.4% | 3 |
| DBall.NUKE 0.1 | 8.0 | 6.0% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.6% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 94.9 | 28 / 35 | 6881 |
| 2 | 1 | 74.1 | 96.8 | 32 / 35 | 7193 |
| 3 | 1 | 72.4 | 93.3 | 25 / 35 | 6640 |
| 4 | 1 | 73.5 | 95.2 | 26 / 35 | 7121 |
| 5 | 1 | 73.1 | 96.2 | 29 / 35 | 6580 |
| 6 | 1 | 74.6 | 99.4 | 34 / 35 | 7109 |
| 7 | 1 | 71.6 | 90.5 | 26 / 35 | 6430 |
| 8 | 1 | 72.6 | 93.0 | 27 / 35 | 6487 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 111 | 96% |
| origin.SleepSiphon 1.7b | 87 | 97% |
| pe.minimelee.SandboxMiniMelee 1.1 | 19 | 84% |
| gg.Wolverine 2.0 | 11 | 100% |
| mld.Wisdom 1.0 | 7 | 71% |
| ers.nano.hawk.HawkLA 3.0m | 6 | 50% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 880. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 17 | 31% | 100 |
| jekl.StoneGhost 0.7 | 10 | 19% | 87 |
| mld.Wisdom 1.0 | 10 | 19% | 29 |
| pe.minimelee.SandboxMiniMelee 1.1 | 8 | 15% | 38 |
| ers.nano.hawk.HawkLA 3.0m | 5 | 9% | 12 |
| gg.Wolverine 2.0 | 3 | 6% | 10 |
| DBall.NUKE 0.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 187703 melee ticks, 59321 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55792 sent, 49700 reached their opponent, 11912 virtual hits (24.0% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 183 over 8 battles (22.9 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.9 | 96.7 | 222 / 280 | 1.30 | 23.2% | 63000 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 23.2% | 222 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 15.8% | 30 |
| rtk.Tachikoma 1.0 | 2.6 | 15.8% | 19 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 10.7% | 4 |
| franzor.Lizt 1.3.1 | 4.6 | 10.5% | 5 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.4% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.5 | 97.1 | 27 / 35 | 8312 |
| 2 | 1 | 75.6 | 98.4 | 31 / 35 | 8054 |
| 3 | 1 | 74.9 | 97.5 | 30 / 35 | 7820 |
| 4 | 1 | 74.9 | 97.5 | 30 / 35 | 7781 |
| 5 | 1 | 74.7 | 95.9 | 27 / 35 | 7756 |
| 6 | 1 | 74.6 | 95.9 | 24 / 35 | 7822 |
| 7 | 1 | 74.4 | 94.0 | 25 / 35 | 7945 |
| 8 | 1 | 74.8 | 97.1 | 28 / 35 | 7510 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 140 | 91% |
| rsalesc.melee.Monk 0.3.6c | 66 | 71% |
| franzor.Lizt 1.3.1 | 27 | 81% |
| oog.melee.CapuletDroid 1.1 | 23 | 91% |
| exauge.GateKeeper 1.1.121g | 3 | 100% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 1548. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 25 | 43% | 150 |
| rsalesc.melee.Monk 0.3.6c | 24 | 41% | 82 |
| franzor.Lizt 1.3.1 | 5 | 9% | 6 |
| oog.melee.CapuletDroid 1.1 | 4 | 7% | 32 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 5 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 231712 melee ticks, 161661 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 63 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66324 sent, 60287 reached their opponent, 12686 virtual hits (21.0% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 323 over 8 battles (40.4 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 94.0 | 211 / 280 | 1.54 | 21.4% | 49582 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 21.4% | 211 |
| shrub.Vapour v159 | 2.9 | 11.9% | 15 |
| tm.Yuugao 1.0 | 2.9 | 12.4% | 21 |
| Krabb.sliNk.Garm 0.9u | 3.5 | 11.4% | 16 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.7% | 10 |
| m3thos.Eva00 1.1 | 6.4 | 8.6% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 6.6 | 7.9% | 4 |
| qualidafial.MajorDick 1.0.1 | 8.1 | 6.6% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.0 | 5.2% | 0 |
| SHAM.WOW 1.4 | 9.6 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 97.1 | 29 / 35 | 6308 |
| 2 | 1 | 71.8 | 92.7 | 29 / 35 | 6226 |
| 3 | 1 | 70.6 | 92.1 | 25 / 35 | 5879 |
| 4 | 1 | 72.0 | 94.6 | 26 / 35 | 6125 |
| 5 | 1 | 71.1 | 92.7 | 24 / 35 | 6234 |
| 6 | 1 | 71.3 | 94.3 | 25 / 35 | 6296 |
| 7 | 1 | 73.1 | 97.5 | 29 / 35 | 6520 |
| 8 | 1 | 70.6 | 90.8 | 24 / 35 | 5994 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 64 | 88% |
| tm.Yuugao 1.0 | 58 | 78% |
| Krabb.sliNk.Garm 0.9u | 51 | 84% |
| com.spp.robocode.MostlyHarmless 010 | 35 | 94% |
| m3thos.Eva00 1.1 | 18 | 89% |
| jwst.DAD.DarkAndDarker 1.1 | 14 | 79% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |
| SHAM.WOW 1.4 | 2 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 859. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 20 | 29% | 79 |
| Krabb.sliNk.Garm 0.9u | 15 | 22% | 33 |
| com.spp.robocode.MostlyHarmless 010 | 11 | 16% | 42 |
| shrub.Vapour v159 | 10 | 14% | 61 |
| jwst.DAD.DarkAndDarker 1.1 | 7 | 10% | 34 |
| m3thos.Eva00 1.1 | 5 | 7% | 19 |
| zyx.nano.BacillusComma 1.0 | 1 | 1% | 5 |
| SHAM.WOW 1.4 | 0 | 0% | 4 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 188360 melee ticks, 56065 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59049 sent, 52756 reached their opponent, 10201 virtual hits (19.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 83.5 | 125 / 280 | 2.49 | 17.9% | 38320 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.1 | 17.9% | 125 |
| positive.Portia 1.26e | 1.9 | 16.8% | 98 |
| kc.micro.Figment 1.0 | 3.0 | 13.4% | 27 |
| yagami.Tidus 0.11 | 4.3 | 10.7% | 1 |
| pedersen.Grishnakh 1.0 | 4.9 | 9.9% | 14 |
| mc2.enemy.Original 0.9 | 6.0 | 9.0% | 7 |
| dft.Calliope 5.6 | 6.9 | 7.6% | 6 |
| step.nanoPri 1.0 | 8.4 | 5.7% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.9 | 4.7% | 2 |
| rdm.Dueler 0.4x | 9.8 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 81.9 | 14 / 35 | 4734 |
| 2 | 1 | 68.4 | 83.8 | 16 / 35 | 5152 |
| 3 | 1 | 66.5 | 79.7 | 18 / 35 | 4452 |
| 4 | 1 | 67.0 | 84.1 | 16 / 35 | 4289 |
| 5 | 2 | 67.4 | 82.9 | 13 / 35 | 4492 |
| 6 | 1 | 69.2 | 89.2 | 19 / 35 | 4838 |
| 7 | 1 | 68.1 | 81.9 | 15 / 35 | 5254 |
| 8 | 1 | 67.9 | 84.1 | 14 / 35 | 5109 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 94 | 64% |
| kc.micro.Figment 1.0 | 41 | 80% |
| pedersen.Grishnakh 1.0 | 13 | 62% |
| yagami.Tidus 0.11 | 13 | 100% |
| mc2.enemy.Original 0.9 | 10 | 80% |
| dft.Calliope 5.6 | 3 | 67% |
| step.nanoPri 1.0 | 1 | 100% |
| robar.nano.Assertive_Melee 0.2 | 1 | 0% |

Hadur died in 156 of 280 rounds, at a mean tick of 866. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 61 | 39% | 122 |
| kc.micro.Figment 1.0 | 33 | 21% | 66 |
| yagami.Tidus 0.11 | 20 | 13% | 30 |
| mc2.enemy.Original 0.9 | 13 | 8% | 23 |
| pedersen.Grishnakh 1.0 | 12 | 8% | 18 |
| dft.Calliope 5.6 | 8 | 5% | 9 |
| robar.nano.Assertive_Melee 0.2 | 4 | 3% | 4 |
| step.nanoPri 1.0 | 3 | 2% | 7 |
| rdm.Dueler 0.4x | 2 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 193403 melee ticks, 78655 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 137 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 137 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 60429 sent, 54613 reached their opponent, 8714 virtual hits (16.0% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 301 over 8 battles (37.6 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 96.5 | 238 / 280 | 1.31 | 22.2% | 55164 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 22.2% | 238 |
| DTF.Kludgy 1.2b | 2.1 | 14.4% | 20 |
| ne.Chimera 1.2 | 3.4 | 12.7% | 8 |
| ejb.Polaris 1.0.1 | 3.5 | 12.3% | 9 |
| vStar.RAFzilla 2.15 | 5.4 | 9.7% | 2 |
| tvv.micro.Antares 1.1.1 | 5.6 | 9.6% | 2 |
| kurios.DOSexe .9b | 7.5 | 5.4% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.2% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.1 | 4.5% | 0 |
| donjezza.Muncho 1.0 | 9.4 | 4.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 98.7 | 32 / 35 | 7154 |
| 2 | 1 | 72.9 | 94.9 | 29 / 35 | 6877 |
| 3 | 1 | 72.9 | 94.6 | 29 / 35 | 6812 |
| 4 | 1 | 72.7 | 95.2 | 27 / 35 | 7017 |
| 5 | 1 | 72.8 | 96.5 | 29 / 35 | 6861 |
| 6 | 1 | 73.2 | 98.4 | 32 / 35 | 6876 |
| 7 | 1 | 73.2 | 98.1 | 32 / 35 | 6802 |
| 8 | 1 | 72.6 | 95.6 | 28 / 35 | 6765 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 103 | 89% |
| ejb.Polaris 1.0.1 | 62 | 94% |
| ne.Chimera 1.2 | 53 | 96% |
| vStar.RAFzilla 2.15 | 22 | 95% |
| tvv.micro.Antares 1.1.1 | 12 | 100% |
| kurios.DOSexe .9b | 3 | 100% |
| donjezza.Muncho 1.0 | 2 | 50% |

Hadur died in 42 of 280 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 19 | 45% | 82 |
| ne.Chimera 1.2 | 9 | 21% | 54 |
| ejb.Polaris 1.0.1 | 8 | 19% | 68 |
| vStar.RAFzilla 2.15 | 3 | 7% | 35 |
| donjezza.Muncho 1.0 | 2 | 5% | 4 |
| tvv.micro.Antares 1.1.1 | 1 | 2% | 15 |
| kurios.DOSexe .9b | 0 | 0% | 11 |
| sam.Samspin 1.0 | 0 | 0% | 7 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 184864 melee ticks, 73181 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 47 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57557 sent, 51506 reached their opponent, 10026 virtual hits (19.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 85.7 | 138 / 280 | 2.29 | 18.5% | 40655 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 18.5% | 138 |
| rz.Aleph 0.34 | 2.1 | 16.1% | 67 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.6% | 29 |
| djc.DynaBot 0.1.1 | 3.8 | 11.0% | 20 |
| rdt199.Warlord 0.73 | 5.4 | 8.6% | 16 |
| br2.MobyDickBot 1.6 | 5.9 | 8.5% | 7 |
| uji.YellohFellah 1.0 | 7.4 | 7.3% | 5 |
| KiraNL.Chupacabra 0.4 | 7.5 | 7.2% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.6 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.0 | 86.0 | 18 / 35 | 4885 |
| 2 | 1 | 67.3 | 81.9 | 18 / 35 | 5004 |
| 3 | 1 | 67.1 | 84.8 | 14 / 35 | 4891 |
| 4 | 1 | 69.1 | 88.6 | 19 / 35 | 5098 |
| 5 | 1 | 68.8 | 86.3 | 21 / 35 | 5200 |
| 6 | 1 | 69.2 | 87.6 | 18 / 35 | 5191 |
| 7 | 1 | 68.6 | 88.9 | 16 / 35 | 5105 |
| 8 | 1 | 67.1 | 81.3 | 14 / 35 | 5281 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 92 | 73% |
| cx.mini.Nimrod 0.55 | 35 | 60% |
| djc.DynaBot 0.1.1 | 31 | 77% |
| br2.MobyDickBot 1.6 | 15 | 73% |
| rdt199.Warlord 0.73 | 10 | 70% |
| uji.YellohFellah 1.0 | 9 | 89% |
| KiraNL.Chupacabra 0.4 | 1 | 0% |

Hadur died in 142 of 280 rounds, at a mean tick of 844. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 58 | 41% | 122 |
| cx.mini.Nimrod 0.55 | 28 | 20% | 46 |
| rdt199.Warlord 0.73 | 16 | 11% | 28 |
| djc.DynaBot 0.1.1 | 15 | 11% | 37 |
| KiraNL.Chupacabra 0.4 | 8 | 6% | 10 |
| br2.MobyDickBot 1.6 | 7 | 5% | 20 |
| uji.YellohFellah 1.0 | 5 | 4% | 10 |
| jeremyreeder.Vincent 2011.12.09 | 4 | 3% | 6 |
| stelo.MirrorNano 1.3 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 200576 melee ticks, 61246 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62053 sent, 55800 reached their opponent, 8279 virtual hits (14.8% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 88.9 | 183 / 280 | 2.00 | 19.3% | 38712 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 19.3% | 183 |
| nat.PallasHawk 1.0 | 2.4 | 13.4% | 38 |
| bts.wiki.RipCurl 0.9b | 2.6 | 13.1% | 30 |
| darkcanuck.Leon 1.01 | 4.0 | 11.8% | 11 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.1% | 11 |
| jrm.Test0 1.0 | 6.5 | 7.8% | 2 |
| cs.sheldor.Talon 1.1 | 6.6 | 7.5% | 1 |
| jp.Perpy 16.0 | 8.1 | 6.4% | 2 |
| stuff.Vlad 0.1 | 9.0 | 5.6% | 0 |
| jaybot.bots.Oddball 4.0 | 9.8 | 5.0% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 89.2 | 22 / 35 | 5038 |
| 2 | 1 | 70.4 | 94.3 | 28 / 35 | 4542 |
| 3 | 1 | 68.5 | 86.7 | 22 / 35 | 4729 |
| 4 | 1 | 69.4 | 87.3 | 23 / 35 | 5183 |
| 5 | 1 | 68.8 | 87.9 | 24 / 35 | 4580 |
| 6 | 1 | 69.7 | 88.9 | 25 / 35 | 5135 |
| 7 | 1 | 68.7 | 90.2 | 20 / 35 | 4600 |
| 8 | 1 | 68.4 | 86.7 | 19 / 35 | 4905 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 66 | 74% |
| bts.wiki.RipCurl 0.9b | 60 | 87% |
| darkcanuck.Leon 1.01 | 49 | 92% |
| brainfade.melee.Genghis 0.36 | 26 | 85% |
| cs.sheldor.Talon 1.1 | 8 | 100% |
| jrm.Test0 1.0 | 6 | 83% |
| jaybot.bots.Oddball 4.0 | 3 | 67% |

Hadur died in 97 of 280 rounds, at a mean tick of 675. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 29 | 30% | 82 |
| bts.wiki.RipCurl 0.9b | 26 | 27% | 59 |
| jrm.Test0 1.0 | 14 | 14% | 15 |
| brainfade.melee.Genghis 0.36 | 10 | 10% | 25 |
| darkcanuck.Leon 1.01 | 8 | 8% | 65 |
| cs.sheldor.Talon 1.1 | 3 | 3% | 12 |
| jp.Perpy 16.0 | 3 | 3% | 6 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 8 |
| stuff.Vlad 0.1 | 2 | 2% | 6 |

Posture (Hadur's M records, 265 rounds): 162874 melee ticks, 51665 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54193 sent, 47825 reached their opponent, 8391 virtual hits (17.5% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 81.1 | 111 / 280 | 2.70 | 16.9% | 39366 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.8 | 16.9% | 111 |
| mn.Combat 3.25.0 | 1.9 | 16.3% | 97 |
| ags.Glacier 0.2.11 | 2.4 | 16.1% | 46 |
| gh.micro.Gruweltje 0.7 | 4.4 | 11.5% | 11 |
| shinh.Entangled 0.3 | 4.6 | 11.8% | 16 |
| apc.Colossus2 0.17 | 6.1 | 7.8% | 0 |
| stelo.Wang 1.0 | 6.9 | 7.2% | 0 |
| maribo.FollowFire 1 | 8.4 | 4.7% | 0 |
| ayk.WallHugger 1.0 | 8.6 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 84.8 | 15 / 35 | 5655 |
| 2 | 3 | 64.8 | 75.9 | 12 / 35 | 4470 |
| 3 | 1 | 67.5 | 84.4 | 16 / 35 | 5032 |
| 4 | 1 | 67.4 | 84.4 | 17 / 35 | 4976 |
| 5 | 2 | 66.9 | 80.0 | 15 / 35 | 5082 |
| 6 | 1 | 67.1 | 82.2 | 17 / 35 | 4859 |
| 7 | 3 | 64.9 | 77.5 | 10 / 35 | 4543 |
| 8 | 2 | 65.7 | 79.4 | 9 / 35 | 4749 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 65 | 68% |
| ags.Glacier 0.2.11 | 55 | 75% |
| shinh.Entangled 0.3 | 17 | 82% |
| gh.micro.Gruweltje 0.7 | 12 | 67% |
| stelo.Wang 1.0 | 4 | 100% |

Hadur died in 170 of 280 rounds, at a mean tick of 762. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 53 | 31% | 99 |
| ags.Glacier 0.2.11 | 52 | 31% | 85 |
| shinh.Entangled 0.3 | 21 | 12% | 32 |
| gh.micro.Gruweltje 0.7 | 20 | 12% | 33 |
| stelo.Wang 1.0 | 10 | 6% | 16 |
| maribo.FollowFire 1 | 7 | 4% | 7 |
| apc.Colossus2 0.17 | 5 | 3% | 6 |
| ayk.WallHugger 1.0 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 182812 melee ticks, 70431 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 51905 sent, 45419 reached their opponent, 7414 virtual hits (16.3% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1wm against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 97.3 | 264 / 280 | 1.21 | 26.0% | 60433 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 26.0% | 264 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.5% | 8 |
| sanyi.mikrobi.Roberto 1.0 | 3.5 | 11.4% | 5 |
| Lo_Ian.Gandalf_V4 4.0 | 4.6 | 10.0% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 5.0 | 9.8% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.9 | 9.0% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.1 | 8.8% | 0 |
| pa.Improved 1.0 | 7.9 | 6.8% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 96.8 | 33 / 35 | 7344 |
| 2 | 1 | 75.3 | 100.0 | 35 / 35 | 7665 |
| 3 | 1 | 74.9 | 100.0 | 35 / 35 | 7364 |
| 4 | 1 | 74.3 | 94.3 | 31 / 35 | 7378 |
| 5 | 1 | 74.8 | 96.8 | 33 / 35 | 7818 |
| 6 | 1 | 75.7 | 98.9 | 34 / 35 | 8227 |
| 7 | 1 | 73.9 | 96.1 | 31 / 35 | 7115 |
| 8 | 1 | 74.5 | 95.7 | 32 / 35 | 7522 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 157 | 99% |
| sanyi.mikrobi.Roberto 1.0 | 50 | 96% |
| sheldor.micro.PointInLineRRAL 1.0 | 32 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 11 | 100% |
| pa.Improved 1.0 | 9 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 100% |
| sample.TrackFire 1.0 | 1 | 100% |

Hadur died in 16 of 280 rounds, at a mean tick of 589. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 8 | 50% | 136 |
| sanyi.mikrobi.Roberto 1.0 | 5 | 31% | 56 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 6% | 41 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 6% | 12 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 6% | 9 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 17 |
| pa.Improved 1.0 | 0 | 0% | 5 |
| sample.TrackFire 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 152707 melee ticks, 62465 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 43766 sent, 38456 reached their opponent, 11239 virtual hits (29.2% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 91.2 | 205 / 280 | 1.80 | 21.3% | 52793 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 21.3% | 205 |
| kawigi.micro.Shiz 1.1 | 2.3 | 13.6% | 26 |
| mld.DustBunny 3.8 | 3.1 | 12.7% | 12 |
| emp.Yngwie 1.11 | 3.6 | 12.1% | 25 |
| cb.nano.Insomnia 1.0 | 5.5 | 9.3% | 3 |
| kawigi.robot.Girl 1.2 | 5.6 | 9.0% | 9 |
| Grystrion.TrackerWO 1.0 | 7.4 | 6.6% | 1 |
| lambdaxy.TBot 0.1 | 7.5 | 6.7% | 0 |
| divineomega.TrialBot 0.003 | 9.4 | 4.5% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 92.7 | 22 / 35 | 6601 |
| 2 | 1 | 71.6 | 90.8 | 25 / 35 | 6587 |
| 3 | 1 | 72.3 | 91.4 | 27 / 35 | 6911 |
| 4 | 1 | 73.2 | 94.0 | 27 / 35 | 7157 |
| 5 | 1 | 71.6 | 91.4 | 26 / 35 | 6307 |
| 6 | 1 | 72.4 | 94.0 | 29 / 35 | 6497 |
| 7 | 1 | 70.4 | 86.0 | 24 / 35 | 6306 |
| 8 | 1 | 71.1 | 88.9 | 25 / 35 | 6427 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 84 | 89% |
| kawigi.micro.Shiz 1.1 | 61 | 90% |
| mld.DustBunny 3.8 | 44 | 98% |
| kawigi.robot.Girl 1.2 | 24 | 92% |
| divineomega.TrialBot 0.003 | 8 | 100% |
| cb.nano.Insomnia 1.0 | 2 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 819. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 21 | 27% | 115 |
| kawigi.micro.Shiz 1.1 | 14 | 18% | 44 |
| mld.DustBunny 3.8 | 10 | 13% | 52 |
| kawigi.robot.Girl 1.2 | 9 | 12% | 25 |
| cb.nano.Insomnia 1.0 | 8 | 10% | 11 |
| lambdaxy.TBot 0.1 | 7 | 9% | 8 |
| Grystrion.TrackerWO 1.0 | 4 | 5% | 7 |
| divineomega.TrialBot 0.003 | 3 | 4% | 15 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 202879 melee ticks, 63830 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 87 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 87 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63630 sent, 57596 reached their opponent, 10670 virtual hits (18.5% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 93.4 | 215 / 280 | 1.59 | 22.4% | 57747 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 22.4% | 215 |
| gh.Griezel 0.5.2 | 2.1 | 15.1% | 41 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 13.9% | 4 |
| techdude.forest.FlamingForest 1.1 | 4.4 | 10.3% | 14 |
| bvh.fnr.Fenrir 0.36l | 4.6 | 9.9% | 1 |
| tvv.nano.Polaris 1.2 | 6.4 | 7.7% | 2 |
| stelo.IntrinsicVolatility 1.4 | 6.6 | 7.3% | 3 |
| asd.Cthulhu 1.3 | 8.8 | 4.6% | 0 |
| repositorio.NanoStep 1.0 | 8.9 | 4.5% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.4 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 93.0 | 26 / 35 | 7028 |
| 2 | 1 | 73.6 | 94.3 | 28 / 35 | 7273 |
| 3 | 1 | 74.2 | 95.6 | 29 / 35 | 7760 |
| 4 | 1 | 73.2 | 93.7 | 25 / 35 | 6902 |
| 5 | 1 | 73.4 | 93.3 | 29 / 35 | 7157 |
| 6 | 1 | 73.2 | 94.9 | 27 / 35 | 7315 |
| 7 | 1 | 72.7 | 91.1 | 26 / 35 | 7257 |
| 8 | 1 | 72.5 | 91.4 | 25 / 35 | 7055 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 112 | 85% |
| techdude.forest.FlamingForest 1.1 | 57 | 96% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 34 | 97% |
| bvh.fnr.Fenrir 0.36l | 19 | 100% |
| tvv.nano.Polaris 1.2 | 6 | 100% |
| divineomega.DivineBot 1.9.4.5 | 5 | 100% |
| stelo.IntrinsicVolatility 1.4 | 3 | 67% |

Hadur died in 65 of 280 rounds, at a mean tick of 1013. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 25 | 38% | 119 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 16 | 25% | 44 |
| techdude.forest.FlamingForest 1.1 | 11 | 17% | 65 |
| bvh.fnr.Fenrir 0.36l | 4 | 6% | 21 |
| stelo.IntrinsicVolatility 1.4 | 4 | 6% | 8 |
| divineomega.DivineBot 1.9.4.5 | 2 | 3% | 13 |
| asd.Cthulhu 1.3 | 2 | 3% | 3 |
| tvv.nano.Polaris 1.2 | 1 | 2% | 6 |
| repositorio.NanoStep 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 221172 melee ticks, 93014 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 51 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68844 sent, 62931 reached their opponent, 11691 virtual hits (18.6% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 262 over 8 battles (32.8 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 92.7 | 212 / 280 | 1.65 | 22.2% | 58732 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 22.2% | 212 |
| et.Predator 1.8 | 2.3 | 13.2% | 12 |
| oog.melee.Mercutio 1.0 | 3.4 | 12.0% | 29 |
| cx.BlestPain 1.41 | 3.5 | 11.9% | 21 |
| ahf.NanoAndrew .4 | 5.5 | 9.4% | 1 |
| maribo.melee.BMV 0.1 | 5.8 | 9.2% | 2 |
| nic.Nicator 2.4 | 6.6 | 8.2% | 4 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 6.0% | 0 |
| tex.Longbot 0.4 | 8.6 | 5.4% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 94.0 | 26 / 35 | 7099 |
| 2 | 1 | 71.8 | 89.5 | 24 / 35 | 6941 |
| 3 | 1 | 73.0 | 94.0 | 26 / 35 | 7253 |
| 4 | 1 | 72.9 | 92.7 | 25 / 35 | 7535 |
| 5 | 1 | 73.3 | 95.6 | 27 / 35 | 7194 |
| 6 | 1 | 73.0 | 90.2 | 28 / 35 | 7808 |
| 7 | 1 | 73.3 | 93.7 | 28 / 35 | 7509 |
| 8 | 1 | 72.9 | 92.4 | 28 / 35 | 7393 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 96 | 95% |
| cx.BlestPain 1.41 | 57 | 82% |
| oog.melee.Mercutio 1.0 | 54 | 80% |
| ahf.NanoAndrew .4 | 13 | 100% |
| maribo.melee.BMV 0.1 | 11 | 91% |
| edu.otg.spr.TheTeacher 1.2 | 5 | 100% |
| nic.Nicator 2.4 | 3 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 987. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 21 | 30% | 93 |
| cx.BlestPain 1.41 | 21 | 30% | 74 |
| oog.melee.Mercutio 1.0 | 16 | 23% | 63 |
| maribo.melee.BMV 0.1 | 3 | 4% | 15 |
| ahf.NanoAndrew .4 | 2 | 3% | 16 |
| nic.Nicator 2.4 | 2 | 3% | 6 |
| tex.Longbot 0.4 | 2 | 3% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 8 |
| goblin.Bender 2.4 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 204502 melee ticks, 125593 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 64 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64773 sent, 58674 reached their opponent, 12700 virtual hits (21.6% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1wm against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.6 | 238 / 280 | 1.43 | 24.4% | 48403 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 24.4% | 238 |
| agd.Mooserwirt2 2.7 | 2.4 | 13.0% | 13 |
| uji.DBH 1.1 | 2.6 | 13.1% | 9 |
| sigterm.Sigterm 1.0 | 4.6 | 10.3% | 9 |
| kawigi.mini.Fhqwhgads 1.1 | 5.4 | 9.6% | 3 |
| ratosh.Nobo 0.21 | 5.5 | 9.0% | 2 |
| spinnercat.Robovirus 2.718 | 6.6 | 8.4% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.4 | 6.2% | 2 |
| stelo.WangRobot 1.0 | 8.5 | 6.0% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 95.4 | 30 / 35 | 6716 |
| 2 | 1 | 71.5 | 93.2 | 26 / 35 | 5956 |
| 3 | 1 | 73.6 | 98.6 | 33 / 35 | 6072 |
| 4 | 1 | 72.4 | 93.6 | 30 / 35 | 6001 |
| 5 | 1 | 71.7 | 92.1 | 29 / 35 | 5784 |
| 6 | 1 | 71.8 | 89.6 | 28 / 35 | 6014 |
| 7 | 1 | 72.9 | 96.4 | 31 / 35 | 6109 |
| 8 | 1 | 72.9 | 98.2 | 31 / 35 | 5751 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 70 | 93% |
| agd.Mooserwirt2 2.7 | 70 | 94% |
| sigterm.Sigterm 1.0 | 61 | 98% |
| kawigi.mini.Fhqwhgads 1.1 | 20 | 90% |
| ratosh.Nobo 0.21 | 13 | 92% |
| stelo.WangRobot 1.0 | 8 | 100% |
| spinnercat.Robovirus 2.718 | 7 | 86% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 75% |

Hadur died in 42 of 280 rounds, at a mean tick of 722. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 12 | 29% | 59 |
| agd.Mooserwirt2 2.7 | 9 | 21% | 69 |
| kawigi.mini.Fhqwhgads 1.1 | 7 | 17% | 37 |
| ratosh.Nobo 0.21 | 4 | 10% | 29 |
| sigterm.Sigterm 1.0 | 3 | 7% | 42 |
| spinnercat.Robovirus 2.718 | 3 | 7% | 19 |
| stelo.WangRobot 1.0 | 2 | 5% | 12 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 5% | 9 |

Posture (Hadur's M records, 265 rounds): 164316 melee ticks, 65111 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 49552 sent, 44084 reached their opponent, 10658 virtual hits (24.2% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 98.8 | 268 / 280 | 1.10 | 23.6% | 58589 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 23.6% | 268 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.4% | 5 |
| mld.Infinity 2.2 | 3.5 | 11.6% | 1 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.2% | 2 |
| erdnis.Rover 0.3 | 4.5 | 10.7% | 2 |
| patson.PatsonTestBot 1.0 | 6.1 | 8.6% | 1 |
| mbh.Mbh 0.1 | 6.9 | 7.6% | 0 |
| pac.ABC 2.1 | 8.3 | 6.1% | 1 |
| pbg.R2D2 1.0 | 8.8 | 5.2% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 100.0 | 35 / 35 | 7432 |
| 2 | 1 | 73.6 | 96.2 | 30 / 35 | 7236 |
| 3 | 1 | 74.8 | 98.1 | 33 / 35 | 7480 |
| 4 | 1 | 74.6 | 98.1 | 32 / 35 | 7478 |
| 5 | 1 | 74.7 | 98.7 | 34 / 35 | 7309 |
| 6 | 1 | 74.9 | 100.0 | 35 / 35 | 6898 |
| 7 | 1 | 74.8 | 99.7 | 34 / 35 | 7226 |
| 8 | 1 | 75.2 | 100.0 | 35 / 35 | 7530 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 161 | 99% |
| krillr.mini.JointStrike 2.0.0 | 46 | 96% |
| erdnis.Rover 0.3 | 26 | 96% |
| patson.PatsonTestBot 1.0 | 16 | 100% |
| mld.Infinity 2.2 | 12 | 100% |
| pac.ABC 2.1 | 4 | 100% |
| mbh.Mbh 0.1 | 4 | 100% |
| pbg.R2D2 1.0 | 3 | 100% |

Hadur died in 12 of 280 rounds, at a mean tick of 663. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 5 | 42% | 94 |
| krillr.mini.JointStrike 2.0.0 | 3 | 25% | 35 |
| erdnis.Rover 0.3 | 2 | 17% | 40 |
| patson.PatsonTestBot 1.0 | 2 | 17% | 22 |
| mld.Infinity 2.2 | 0 | 0% | 41 |
| mbh.Mbh 0.1 | 0 | 0% | 21 |
| pbg.R2D2 1.0 | 0 | 0% | 11 |
| pac.ABC 2.1 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 158713 melee ticks, 47938 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51811 sent, 45756 reached their opponent, 10724 virtual hits (23.4% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 202 over 8 battles (25.3 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.1 | 224 / 280 | 1.44 | 23.0% | 59795 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 23.0% | 224 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.0% | 27 |
| catcat20.Rabbit 0.001 | 3.9 | 10.7% | 10 |
| nz.jdc.nano.GridFu 1.0 | 4.0 | 10.4% | 2 |
| fwb.Nine 1.0.1 | 4.1 | 10.5% | 13 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.6% | 1 |
| ntc.ControlledChaos 1.1.4 | 7.6 | 6.0% | 0 |
| bayen.nut.Squirrel 1.615 | 7.8 | 6.4% | 2 |
| djdjdj.NanoSkunk10 1.0 | 8.8 | 5.4% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 4.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 93.7 | 28 / 35 | 7841 |
| 2 | 1 | 73.7 | 95.6 | 29 / 35 | 7440 |
| 3 | 1 | 73.4 | 96.2 | 27 / 35 | 7043 |
| 4 | 1 | 73.2 | 93.3 | 25 / 35 | 7569 |
| 5 | 1 | 73.2 | 92.4 | 28 / 35 | 7368 |
| 6 | 1 | 73.8 | 96.8 | 29 / 35 | 7451 |
| 7 | 1 | 73.8 | 96.2 | 30 / 35 | 7362 |
| 8 | 1 | 74.4 | 96.8 | 28 / 35 | 7721 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 136 | 88% |
| catcat20.Rabbit 0.001 | 54 | 89% |
| fwb.Nine 1.0.1 | 46 | 91% |
| m3thos.mini.Eva01 0.5.5 | 8 | 88% |
| nz.jdc.nano.GridFu 1.0 | 6 | 83% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 0% |
| bayen.nut.Squirrel 1.615 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 1019. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 27 | 47% | 125 |
| fwb.Nine 1.0.1 | 14 | 25% | 35 |
| catcat20.Rabbit 0.001 | 8 | 14% | 55 |
| nz.jdc.nano.GridFu 1.0 | 2 | 4% | 25 |
| m3thos.mini.Eva01 0.5.5 | 2 | 4% | 20 |
| bayen.nut.Squirrel 1.615 | 2 | 4% | 6 |
| sample.MyFirstJuniorRobot 1.0 | 1 | 2% | 7 |
| djdjdj.NanoSkunk10 1.0 | 1 | 2% | 4 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 206704 melee ticks, 75118 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61958 sent, 55981 reached their opponent, 12793 virtual hits (22.9% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 200 over 8 battles (25.0 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 94.0 | 225 / 280 | 1.54 | 22.1% | 54250 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 22.1% | 225 |
| eem.EvBot v4.6.16 | 2.0 | 15.5% | 44 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.8% | 4 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.9% | 5 |
| eld.Hmm 1.0 | 5.1 | 8.1% | 2 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.6% | 1 |
| fire219.CatBot 1.0 | 7.5 | 6.2% | 0 |
| PSW.Relentless 0.1 | 8.4 | 5.5% | 0 |
| el.JumpShoot 0.2 | 8.6 | 5.2% | 0 |
| arthord.MannyPacquiao Beta | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 95.9 | 27 / 35 | 6772 |
| 2 | 1 | 72.5 | 90.5 | 28 / 35 | 6563 |
| 3 | 1 | 73.9 | 98.1 | 30 / 35 | 6844 |
| 4 | 1 | 71.4 | 87.3 | 24 / 35 | 6679 |
| 5 | 1 | 72.1 | 92.1 | 27 / 35 | 6575 |
| 6 | 1 | 74.1 | 97.1 | 31 / 35 | 7164 |
| 7 | 1 | 72.8 | 93.3 | 29 / 35 | 6876 |
| 8 | 1 | 73.6 | 97.8 | 29 / 35 | 6777 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 150 | 88% |
| dummy.mini.Scimitar 1.01 | 38 | 97% |
| cf.RiO.RiOx 4.2.1 | 36 | 100% |
| eld.Hmm 1.0 | 20 | 90% |
| arthord.MannyPacquiao Beta | 1 | 100% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 1082. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 31 | 55% | 132 |
| dummy.mini.Scimitar 1.01 | 9 | 16% | 64 |
| PSW.Relentless 0.1 | 8 | 14% | 8 |
| cf.RiO.RiOx 4.2.1 | 4 | 7% | 30 |
| eld.Hmm 1.0 | 3 | 5% | 38 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 5 |
| arthord.MannyPacquiao Beta | 0 | 0% | 2 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 223937 melee ticks, 111268 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 72 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62494 sent, 56568 reached their opponent, 10115 virtual hits (17.9% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1wm against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 270 over 8 battles (33.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 92.0 | 188 / 280 | 1.64 | 22.4% | 43292 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 22.4% | 188 |
| pe.SandboxDT 2.71m | 2.3 | 15.8% | 42 |
| kvk.HebusLeTroll 0.35 | 2.8 | 15.2% | 27 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.0% | 13 |
| bigpete.Stewie 1.0 | 5.0 | 11.6% | 9 |
| yk.JahRoslav 1.1 | 6.5 | 6.3% | 2 |
| tad.Dalek98 0.98 | 7.0 | 6.1% | 0 |
| gg.Squaraus 0.6 | 7.6 | 5.5% | 0 |
| pbg.NinjaX 1.2 | 8.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 95.4 | 26 / 35 | 5818 |
| 2 | 1 | 69.2 | 88.9 | 19 / 35 | 4828 |
| 3 | 1 | 70.1 | 88.6 | 20 / 35 | 5366 |
| 4 | 1 | 70.4 | 91.8 | 22 / 35 | 5119 |
| 5 | 1 | 71.4 | 92.5 | 24 / 35 | 5483 |
| 6 | 1 | 72.0 | 93.6 | 26 / 35 | 5466 |
| 7 | 1 | 70.5 | 89.6 | 23 / 35 | 5220 |
| 8 | 1 | 72.8 | 95.4 | 28 / 35 | 5992 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 89 | 79% |
| kvk.HebusLeTroll 0.35 | 53 | 81% |
| jlm.javaDisturbance 0.59 | 53 | 91% |
| bigpete.Stewie 1.0 | 26 | 77% |
| yk.JahRoslav 1.1 | 5 | 80% |
| pbg.NinjaX 1.2 | 2 | 100% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 92 of 280 rounds, at a mean tick of 890. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 34 | 37% | 111 |
| kvk.HebusLeTroll 0.35 | 25 | 27% | 56 |
| jlm.javaDisturbance 0.59 | 16 | 17% | 56 |
| bigpete.Stewie 1.0 | 13 | 14% | 34 |
| yk.JahRoslav 1.1 | 2 | 2% | 10 |
| gg.Squaraus 0.6 | 2 | 2% | 3 |
| pbg.NinjaX 1.2 | 0 | 0% | 6 |
| tad.Dalek98 0.98 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 201524 melee ticks, 65897 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 35 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56882 sent, 51419 reached their opponent, 7725 virtual hits (15.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 8 battles (28.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.5 | 98.6 | 261 / 280 | 1.13 | 24.2% | 61949 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 24.2% | 261 |
| pe.SandboxLump 1.52 | 2.0 | 15.5% | 14 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 4 |
| stelo.RamTrackSurfer 1.2 | 4.8 | 9.4% | 1 |
| stelo.AreaTargetingBot 1.1 | 5.3 | 9.3% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.9 | 8.8% | 0 |
| cw.megas.Blade 0.8 | 6.3 | 8.4% | 0 |
| sample.Walls 1.0 | 7.9 | 7.3% | 0 |
| cli.WasteOfAmmo 1.0 | 9.0 | 2.4% | 0 |
| rrh.Iwillfindyou 2.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.6 | 97.8 | 31 / 35 | 8137 |
| 2 | 1 | 74.9 | 97.5 | 32 / 35 | 7333 |
| 3 | 1 | 75.8 | 98.4 | 33 / 35 | 8040 |
| 4 | 1 | 75.7 | 98.7 | 32 / 35 | 7897 |
| 5 | 1 | 75.8 | 98.7 | 33 / 35 | 7790 |
| 6 | 1 | 75.4 | 99.4 | 34 / 35 | 7357 |
| 7 | 1 | 75.6 | 99.7 | 34 / 35 | 7681 |
| 8 | 1 | 75.4 | 98.7 | 32 / 35 | 7714 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 117 | 96% |
| cre.Karolos 0.32 | 101 | 100% |
| stelo.RamTrackSurfer 1.2 | 17 | 94% |
| sample.Walls 1.0 | 9 | 100% |
| cw.megas.Blade 0.8 | 8 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 8 | 100% |
| stelo.AreaTargetingBot 1.1 | 6 | 100% |

Hadur died in 19 of 280 rounds, at a mean tick of 760. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 11 | 58% | 111 |
| cre.Karolos 0.32 | 3 | 16% | 84 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 3 | 16% | 11 |
| stelo.RamTrackSurfer 1.2 | 2 | 11% | 31 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 19 |
| sample.Walls 1.0 | 0 | 0% | 10 |
| cw.megas.Blade 0.8 | 0 | 0% | 8 |

Posture (Hadur's M records, 264 rounds): 151892 melee ticks, 55928 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45429 sent, 39310 reached their opponent, 12693 virtual hits (32.3% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 209 over 8 battles (26.1 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 87.9 | 161 / 280 | 2.09 | 19.4% | 43273 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 19.4% | 161 |
| rz.GlowBlowMelee 1.4 | 2.3 | 13.9% | 42 |
| davidalves.Phoenix 0.54 | 3.4 | 12.6% | 37 |
| florent.XSeries.X2 0.12 | 3.6 | 12.6% | 22 |
| pedersen.Ugluk 1.1.1 | 4.9 | 11.2% | 13 |
| oog.melee.Corsair 1.0 | 5.9 | 9.7% | 5 |
| lunchie.Lunchbox 0.93 | 7.5 | 5.7% | 0 |
| stelo.SoJNanoMelee 1.1 | 8.0 | 5.5% | 1 |
| as.FrankTheTank 1.3 | 8.9 | 4.9% | 0 |
| evd.X1 0.01 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 90.2 | 21 / 35 | 5388 |
| 2 | 1 | 70.6 | 92.4 | 22 / 35 | 5471 |
| 3 | 1 | 68.5 | 85.4 | 17 / 35 | 5326 |
| 4 | 1 | 70.6 | 90.2 | 24 / 35 | 5277 |
| 5 | 1 | 68.5 | 85.4 | 17 / 35 | 5312 |
| 6 | 1 | 70.0 | 88.9 | 22 / 35 | 5527 |
| 7 | 1 | 67.6 | 81.6 | 17 / 35 | 5039 |
| 8 | 1 | 70.7 | 88.9 | 21 / 35 | 5933 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 72 | 79% |
| davidalves.Phoenix 0.54 | 43 | 72% |
| florent.XSeries.X2 0.12 | 41 | 80% |
| pedersen.Ugluk 1.1.1 | 30 | 77% |
| oog.melee.Corsair 1.0 | 16 | 94% |
| as.FrankTheTank 1.3 | 2 | 100% |

Hadur died in 120 of 280 rounds, at a mean tick of 788. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 31 | 26% | 59 |
| davidalves.Phoenix 0.54 | 28 | 23% | 64 |
| rz.GlowBlowMelee 1.4 | 27 | 23% | 80 |
| pedersen.Ugluk 1.1.1 | 17 | 14% | 30 |
| oog.melee.Corsair 1.0 | 6 | 5% | 28 |
| as.FrankTheTank 1.3 | 3 | 3% | 8 |
| evd.X1 0.01 | 3 | 3% | 3 |
| lunchie.Lunchbox 0.93 | 2 | 2% | 3 |
| stelo.SoJNanoMelee 1.1 | 2 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 183278 melee ticks, 65625 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56954 sent, 50658 reached their opponent, 9345 virtual hits (18.4% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 248 over 8 battles (31.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.7 | 194 / 280 | 2.02 | 20.0% | 41395 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 20.0% | 194 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.9% | 25 |
| voidious.micro.BlitzBat 1.05 | 2.8 | 12.7% | 16 |
| jdw.Hurricane 1.4 | 4.0 | 11.2% | 20 |
| ds.Oo 2.2 | 5.5 | 9.0% | 12 |
| gre.svman4.Morfeas 1.4.1 | 5.6 | 9.1% | 5 |
| awesomeness.Elite 1.0 | 7.3 | 7.3% | 2 |
| adt.Ar2 1.1 | 7.8 | 6.6% | 3 |
| gjr.Cephalosporin 0.1 | 9.0 | 5.7% | 3 |
| amk.ChumbaMini 0.2 | 9.9 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 82.9 | 22 / 35 | 4966 |
| 2 | 1 | 69.0 | 86.3 | 22 / 35 | 4772 |
| 3 | 1 | 71.3 | 92.7 | 27 / 35 | 5432 |
| 4 | 1 | 72.1 | 94.9 | 26 / 35 | 5852 |
| 5 | 1 | 70.3 | 89.5 | 24 / 35 | 5254 |
| 6 | 1 | 69.1 | 88.3 | 24 / 35 | 4677 |
| 7 | 1 | 70.5 | 90.8 | 26 / 35 | 5263 |
| 8 | 1 | 68.8 | 84.1 | 23 / 35 | 5179 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 73 | 93% |
| voidious.micro.BlitzBat 1.05 | 51 | 94% |
| jdw.Hurricane 1.4 | 38 | 84% |
| ds.Oo 2.2 | 17 | 82% |
| awesomeness.Elite 1.0 | 17 | 94% |
| gre.svman4.Morfeas 1.4.1 | 12 | 92% |
| amk.ChumbaMini 0.2 | 2 | 100% |
| gjr.Cephalosporin 0.1 | 2 | 100% |
| adt.Ar2 1.1 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 598. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 21 | 24% | 74 |
| jdw.Hurricane 1.4 | 20 | 23% | 51 |
| voidious.micro.BlitzBat 1.05 | 16 | 19% | 54 |
| ds.Oo 2.2 | 12 | 14% | 34 |
| gre.svman4.Morfeas 1.4.1 | 7 | 8% | 26 |
| awesomeness.Elite 1.0 | 4 | 5% | 20 |
| adt.Ar2 1.1 | 3 | 3% | 8 |
| gjr.Cephalosporin 0.1 | 2 | 2% | 6 |
| amk.ChumbaMini 0.2 | 1 | 1% | 5 |

Posture (Hadur's M records, 265 rounds): 160921 melee ticks, 35908 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54744 sent, 48627 reached their opponent, 8533 virtual hits (17.5% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 314 over 8 battles (39.3 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 96.3 | 234 / 280 | 1.33 | 23.4% | 64080 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 23.4% | 234 |
| ak.Fermat 2.0 | 2.0 | 14.3% | 25 |
| shu.nitro.LENIN .T34 | 3.3 | 12.2% | 13 |
| lrem.Spectre 0.4.4 | 3.8 | 11.8% | 5 |
| js.PinBall 1.6 | 5.1 | 10.1% | 3 |
| jaybot.adv.bots.JayBot 2.0 | 5.9 | 9.0% | 0 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.8% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.7% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.5% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 94.0 | 26 / 35 | 8098 |
| 2 | 1 | 73.9 | 94.3 | 28 / 35 | 7763 |
| 3 | 1 | 74.4 | 94.0 | 29 / 35 | 7910 |
| 4 | 1 | 75.1 | 99.0 | 32 / 35 | 8110 |
| 5 | 1 | 75.3 | 98.1 | 31 / 35 | 8504 |
| 6 | 1 | 75.0 | 97.5 | 30 / 35 | 7953 |
| 7 | 1 | 74.4 | 96.5 | 28 / 35 | 8001 |
| 8 | 1 | 74.8 | 97.5 | 30 / 35 | 7741 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 112 | 89% |
| shu.nitro.LENIN .T34 | 66 | 89% |
| lrem.Spectre 0.4.4 | 44 | 95% |
| jaybot.adv.bots.JayBot 2.0 | 17 | 100% |
| js.PinBall 1.6 | 13 | 85% |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 100% |

Hadur died in 46 of 280 rounds, at a mean tick of 972. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 20 | 43% | 105 |
| shu.nitro.LENIN .T34 | 13 | 28% | 84 |
| lrem.Spectre 0.4.4 | 3 | 7% | 45 |
| js.PinBall 1.6 | 3 | 7% | 21 |
| jaybot.adv.bots.JayBot 2.0 | 3 | 7% | 9 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 4% | 10 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 4 |
| sample.SpinBot 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 263 rounds): 202085 melee ticks, 64800 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 35 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 61431 sent, 55334 reached their opponent, 13314 virtual hits (24.1% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 255 over 8 battles (31.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 95.6 | 240 / 280 | 1.39 | 21.9% | 49597 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 21.9% | 240 |
| mk.Alpha 0.2.1 | 2.6 | 13.2% | 25 |
| EH.Eagle 1.0.6 | 3.1 | 11.2% | 3 |
| techdude.kombat.FlamingKombat 1.5 | 4.1 | 9.5% | 1 |
| throxbot.ThroxBot 0.1 | 6.0 | 8.5% | 3 |
| joe.ADinosaur 1.0 | 6.1 | 8.7% | 2 |
| wee.Gem 1.8.4 | 6.4 | 8.4% | 4 |
| sheldor.melee.nano.TestMelee 0.1 | 6.9 | 8.2% | 3 |
| caimano.Furia_Ceca 0.22 | 9.1 | 5.6% | 0 |
| cs.Grudge 1.0 | 9.6 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 96.8 | 32 / 35 | 6418 |
| 2 | 1 | 72.3 | 94.9 | 30 / 35 | 6369 |
| 3 | 1 | 72.7 | 95.9 | 30 / 35 | 6438 |
| 4 | 1 | 72.1 | 96.8 | 28 / 35 | 5998 |
| 5 | 1 | 72.7 | 97.5 | 32 / 35 | 6450 |
| 6 | 1 | 72.4 | 95.2 | 30 / 35 | 6528 |
| 7 | 1 | 70.9 | 94.0 | 27 / 35 | 5525 |
| 8 | 1 | 71.7 | 94.0 | 31 / 35 | 5871 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 141 | 93% |
| EH.Eagle 1.0.6 | 53 | 100% |
| throxbot.ThroxBot 0.1 | 22 | 91% |
| techdude.kombat.FlamingKombat 1.5 | 12 | 100% |
| caimano.Furia_Ceca 0.22 | 10 | 100% |
| joe.ADinosaur 1.0 | 5 | 100% |
| wee.Gem 1.8.4 | 5 | 80% |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 80% |
| cs.Grudge 1.0 | 1 | 100% |

Hadur died in 40 of 280 rounds, at a mean tick of 694. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 19 | 48% | 124 |
| joe.ADinosaur 1.0 | 7 | 18% | 17 |
| throxbot.ThroxBot 0.1 | 6 | 15% | 21 |
| EH.Eagle 1.0.6 | 2 | 5% | 52 |
| sheldor.melee.nano.TestMelee 0.1 | 2 | 5% | 16 |
| caimano.Furia_Ceca 0.22 | 2 | 5% | 9 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 3% | 30 |
| wee.Gem 1.8.4 | 1 | 3% | 9 |

Posture (Hadur's M records, 264 rounds): 170286 melee ticks, 48321 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52560 sent, 46412 reached their opponent, 10443 virtual hits (22.5% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 91.7 | 208 / 280 | 1.74 | 20.1% | 40812 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 20.1% | 208 |
| kid.test.NightFox .2 | 2.0 | 14.9% | 36 |
| uji.Antique 1.0 | 3.4 | 11.7% | 22 |
| qohnil.blot.BlotBot 3.61 | 4.4 | 10.3% | 8 |
| pfvicm.Sobieski 7.2.3b | 4.6 | 9.9% | 3 |
| amk.ChumbaWumba 0.3 | 5.8 | 8.6% | 2 |
| ahr.ice.Ice 1.0.2 | 7.3 | 7.2% | 1 |
| matt.advanced.Katana 1.0 | 8.4 | 6.0% | 0 |
| stelo.PianistNano 1.2 | 8.8 | 5.8% | 0 |
| stelo.Lifestealer 1.0 | 9.5 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 84.1 | 21 / 35 | 4960 |
| 2 | 1 | 70.1 | 92.4 | 27 / 35 | 4878 |
| 3 | 1 | 70.9 | 94.0 | 29 / 35 | 5110 |
| 4 | 1 | 71.1 | 95.2 | 28 / 35 | 5267 |
| 5 | 1 | 69.6 | 90.8 | 23 / 35 | 5026 |
| 6 | 1 | 70.3 | 91.4 | 26 / 35 | 4982 |
| 7 | 1 | 70.8 | 92.7 | 26 / 35 | 5339 |
| 8 | 1 | 70.6 | 93.3 | 28 / 35 | 5250 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 124 | 90% |
| uji.Antique 1.0 | 56 | 86% |
| qohnil.blot.BlotBot 3.61 | 25 | 76% |
| pfvicm.Sobieski 7.2.3b | 9 | 100% |
| amk.ChumbaWumba 0.3 | 9 | 100% |
| matt.advanced.Katana 1.0 | 6 | 100% |
| stelo.PianistNano 1.2 | 2 | 100% |
| ahr.ice.Ice 1.0.2 | 2 | 100% |

Hadur died in 73 of 280 rounds, at a mean tick of 694. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 20 | 27% | 70 |
| uji.Antique 1.0 | 19 | 26% | 72 |
| amk.ChumbaWumba 0.3 | 11 | 15% | 30 |
| qohnil.blot.BlotBot 3.61 | 10 | 14% | 36 |
| pfvicm.Sobieski 7.2.3b | 10 | 14% | 27 |
| ahr.ice.Ice 1.0.2 | 1 | 1% | 15 |
| stelo.Lifestealer 1.0 | 1 | 1% | 10 |
| stelo.PianistNano 1.2 | 1 | 1% | 2 |
| matt.advanced.Katana 1.0 | 0 | 0% | 16 |

Posture (Hadur's M records, 266 rounds): 162904 melee ticks, 47265 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 65 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 53415 sent, 47271 reached their opponent, 7759 virtual hits (16.4% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 219 over 8 battles (27.4 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 91.1 | 192 / 280 | 1.80 | 20.9% | 46861 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 20.9% | 192 |
| zyx.mega.YersiniaPestis 3.1 | 2.1 | 15.0% | 39 |
| deewiant.Anomaly 0.2 | 2.9 | 14.5% | 38 |
| myl.micro.Troodon 1.10 | 4.0 | 11.6% | 4 |
| jok.PheonixM 0.1.2 | 5.0 | 10.1% | 5 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.2% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.1 | 6.2% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.4% | 1 |
| ap.Frederick 1.1 | 9.3 | 4.1% | 0 |
| jangs.ns51 1.0 | 9.6 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 88.9 | 20 / 35 | 5559 |
| 2 | 1 | 72.0 | 92.4 | 25 / 35 | 5963 |
| 3 | 1 | 70.9 | 87.0 | 22 / 35 | 5703 |
| 4 | 1 | 72.2 | 93.7 | 27 / 35 | 5803 |
| 5 | 1 | 72.2 | 92.4 | 25 / 35 | 5959 |
| 6 | 1 | 71.1 | 88.9 | 22 / 35 | 5772 |
| 7 | 1 | 71.5 | 90.5 | 23 / 35 | 5781 |
| 8 | 1 | 73.3 | 95.2 | 28 / 35 | 6321 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 94 | 80% |
| zyx.mega.YersiniaPestis 3.1 | 89 | 87% |
| myl.micro.Troodon 1.10 | 21 | 95% |
| jok.PheonixM 0.1.2 | 17 | 94% |
| ph.melee.ArcherME 0.3 | 3 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 885. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 37 | 42% | 109 |
| zyx.mega.YersiniaPestis 3.1 | 26 | 30% | 101 |
| myl.micro.Troodon 1.10 | 12 | 14% | 30 |
| jok.PheonixM 0.1.2 | 9 | 10% | 28 |
| ph.melee.ArcherME 0.3 | 3 | 3% | 8 |
| jangs.ns51 1.0 | 1 | 1% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 1 |
| DBall.Anarchy 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 213110 melee ticks, 94535 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65535 sent, 59547 reached their opponent, 9787 virtual hits (16.4% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1wm against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 227 over 8 battles (28.4 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 85.8 | 149 / 280 | 2.13 | 20.9% | 42859 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 20.9% | 149 |
| darkcanuck.B26354 1.06 | 2.4 | 15.3% | 51 |
| stelo.PastFuture 2.3.2 | 3.0 | 14.1% | 31 |
| oog.melee.Capulet 1.2 | 3.6 | 13.6% | 31 |
| intruder.PrairieWolf 2.61 | 5.4 | 9.6% | 10 |
| tripphippy.Alice 1.1 | 6.0 | 8.8% | 4 |
| ntc.Opposite 1.5 | 7.1 | 7.5% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.5 | 7.2% | 4 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 85.7 | 17 / 35 | 5311 |
| 2 | 1 | 69.4 | 86.8 | 19 / 35 | 5480 |
| 3 | 1 | 70.1 | 88.2 | 19 / 35 | 5732 |
| 4 | 1 | 67.7 | 82.1 | 18 / 35 | 5186 |
| 5 | 1 | 67.2 | 80.7 | 15 / 35 | 4992 |
| 6 | 1 | 71.4 | 91.8 | 23 / 35 | 5763 |
| 7 | 1 | 69.3 | 86.1 | 20 / 35 | 5270 |
| 8 | 1 | 68.4 | 85.4 | 18 / 35 | 5125 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 79 | 71% |
| oog.melee.Capulet 1.2 | 41 | 76% |
| stelo.PastFuture 2.3.2 | 33 | 67% |
| tripphippy.Alice 1.1 | 21 | 90% |
| intruder.PrairieWolf 2.61 | 19 | 74% |
| fowl3628800.LightningBolt 2.6.0 | 8 | 88% |

Hadur died in 133 of 280 rounds, at a mean tick of 890. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 42 | 32% | 97 |
| oog.melee.Capulet 1.2 | 27 | 20% | 58 |
| stelo.PastFuture 2.3.2 | 27 | 20% | 52 |
| tripphippy.Alice 1.1 | 13 | 10% | 28 |
| intruder.PrairieWolf 2.61 | 11 | 8% | 22 |
| ntc.Opposite 1.5 | 8 | 6% | 11 |
| fowl3628800.LightningBolt 2.6.0 | 5 | 4% | 12 |

Posture (Hadur's M records, 265 rounds): 202902 melee ticks, 72048 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 79 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57209 sent, 51639 reached their opponent, 9300 virtual hits (18.0% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 251 over 8 battles (31.4 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 86.0 | 137 / 280 | 2.26 | 18.6% | 39931 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.1 | 18.6% | 137 |
| abc.Shadow 3.84i | 1.9 | 17.1% | 87 |
| gh.mini.Griezel 0.2 | 3.1 | 12.3% | 40 |
| d414.nano.Quantum 1.0.0 | 4.1 | 11.2% | 6 |
| spinnercat.micro.Tyger 0.1 | 4.9 | 10.3% | 3 |
| gh.nano.Grofvuil 0.2 | 6.3 | 8.4% | 4 |
| timmit.nano.TimDog 0.33 | 6.6 | 7.3% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 8.4 | 5.5% | 0 |
| fm.mammillarias 1.3 | 9.3 | 4.6% | 0 |
| tlp.ThreeLeggedPig 1 | 9.4 | 4.6% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 87.9 | 21 / 35 | 5213 |
| 2 | 1 | 68.1 | 86.0 | 17 / 35 | 4670 |
| 3 | 1 | 69.6 | 88.9 | 14 / 35 | 5317 |
| 4 | 2 | 66.1 | 80.6 | 12 / 35 | 4463 |
| 5 | 1 | 67.9 | 84.1 | 20 / 35 | 4575 |
| 6 | 1 | 68.6 | 84.8 | 16 / 35 | 5163 |
| 7 | 1 | 69.2 | 87.9 | 17 / 35 | 5103 |
| 8 | 1 | 69.9 | 87.9 | 20 / 35 | 5427 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 109 | 65% |
| gh.mini.Griezel 0.2 | 53 | 68% |
| d414.nano.Quantum 1.0.0 | 18 | 83% |
| spinnercat.micro.Tyger 0.1 | 10 | 100% |
| gh.nano.Grofvuil 0.2 | 3 | 67% |
| tlp.ThreeLeggedPig 1 | 2 | 0% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 100% |
| fm.mammillarias 1.3 | 1 | 100% |

Hadur died in 143 of 280 rounds, at a mean tick of 879. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 68 | 48% | 135 |
| gh.mini.Griezel 0.2 | 37 | 26% | 81 |
| d414.nano.Quantum 1.0.0 | 12 | 8% | 22 |
| spinnercat.micro.Tyger 0.1 | 9 | 6% | 19 |
| gh.nano.Grofvuil 0.2 | 4 | 3% | 8 |
| timmit.nano.TimDog 0.33 | 4 | 3% | 7 |
| tlp.ThreeLeggedPig 1 | 4 | 3% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 2% | 3 |
| fm.mammillarias 1.3 | 2 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 198645 melee ticks, 66175 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 61007 sent, 54776 reached their opponent, 9271 virtual hits (16.9% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 282 over 8 battles (35.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 92.3 | 219 / 280 | 1.69 | 20.7% | 46020 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 20.7% | 219 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.5% | 32 |
| apc.botM 3.0 | 3.3 | 11.4% | 16 |
| lxx.ConceptA 0.8 | 3.9 | 10.6% | 7 |
| vjik.UnViolation 1.1 | 5.3 | 9.2% | 3 |
| bayen.UbaMicro 1.4 | 5.6 | 8.9% | 2 |
| panzer.Panzer 0.2 | 7.4 | 7.4% | 0 |
| conscience.Electron 1.3g | 8.3 | 6.3% | 0 |
| yk.JahMicro 1.0 | 8.8 | 5.9% | 1 |
| donjezza.Jezza 1.0 | 9.6 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 88.3 | 24 / 35 | 5673 |
| 2 | 1 | 70.4 | 90.5 | 25 / 35 | 5728 |
| 3 | 1 | 70.6 | 91.7 | 25 / 35 | 5630 |
| 4 | 1 | 70.9 | 90.5 | 29 / 35 | 5976 |
| 5 | 1 | 72.0 | 96.2 | 30 / 35 | 6015 |
| 6 | 1 | 70.9 | 93.3 | 27 / 35 | 5755 |
| 7 | 1 | 72.0 | 96.8 | 32 / 35 | 5680 |
| 8 | 1 | 70.1 | 91.1 | 27 / 35 | 5563 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 142 | 91% |
| apc.botM 3.0 | 36 | 86% |
| lxx.ConceptA 0.8 | 23 | 91% |
| bayen.UbaMicro 1.4 | 11 | 100% |
| vjik.UnViolation 1.1 | 11 | 100% |
| donjezza.Jezza 1.0 | 5 | 100% |
| panzer.Panzer 0.2 | 5 | 100% |
| yk.JahMicro 1.0 | 5 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 667. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 22 | 36% | 144 |
| lxx.ConceptA 0.8 | 16 | 26% | 31 |
| apc.botM 3.0 | 10 | 16% | 51 |
| panzer.Panzer 0.2 | 4 | 7% | 6 |
| bayen.UbaMicro 1.4 | 3 | 5% | 11 |
| conscience.Electron 1.3g | 3 | 5% | 3 |
| vjik.UnViolation 1.1 | 2 | 3% | 22 |
| yk.JahMicro 1.0 | 1 | 2% | 7 |
| donjezza.Jezza 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 156254 melee ticks, 76491 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51112 sent, 44955 reached their opponent, 8812 virtual hits (19.6% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 266 over 8 battles (33.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.8 | 198 / 280 | 1.65 | 21.3% | 47696 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 21.3% | 198 |
| maribo.Quester 0.3 | 2.0 | 15.1% | 32 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.4 | 12.0% | 17 |
| gre.svman4.Leonidas 1.3.2 | 4.5 | 10.9% | 14 |
| labg.Cataclysm 2.05 | 4.5 | 10.6% | 14 |
| baal.nano.N 1.42 | 6.3 | 8.5% | 2 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.4 | 8.5% | 3 |
| zyx.micro.Ant 1.1 | 8.3 | 5.2% | 0 |
| sanja.First 0.1 | 8.8 | 5.1% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 91.7 | 24 / 35 | 5738 |
| 2 | 1 | 72.0 | 92.1 | 23 / 35 | 6163 |
| 3 | 1 | 72.4 | 94.6 | 28 / 35 | 5820 |
| 4 | 1 | 73.4 | 96.5 | 27 / 35 | 6307 |
| 5 | 1 | 72.2 | 94.0 | 27 / 35 | 5792 |
| 6 | 1 | 71.6 | 91.1 | 25 / 35 | 6113 |
| 7 | 1 | 71.2 | 90.8 | 22 / 35 | 5850 |
| 8 | 1 | 71.6 | 91.7 | 22 / 35 | 5913 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 88 | 85% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 60 | 83% |
| gre.svman4.Leonidas 1.3.2 | 37 | 89% |
| labg.Cataclysm 2.05 | 32 | 81% |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 100% |
| baal.nano.N 1.42 | 3 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 82 of 280 rounds, at a mean tick of 991. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 29 | 35% | 91 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 13 | 16% | 57 |
| gre.svman4.Leonidas 1.3.2 | 13 | 16% | 44 |
| labg.Cataclysm 2.05 | 12 | 15% | 41 |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 9% | 20 |
| baal.nano.N 1.42 | 3 | 4% | 13 |
| sanja.First 0.1 | 3 | 4% | 7 |
| zyx.micro.Ant 1.1 | 2 | 2% | 6 |

Posture (Hadur's M records, 264 rounds): 218631 melee ticks, 75188 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 71 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 68021 sent, 61812 reached their opponent, 9589 virtual hits (15.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 215 over 8 battles (26.9 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 91.9 | 176 / 280 | 1.73 | 20.7% | 51268 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 20.7% | 176 |
| kid.Gladiator .7.2 | 2.3 | 16.0% | 47 |
| stelo.Spread 0.9 | 2.8 | 15.0% | 36 |
| jcs.Seth 1.8 | 4.3 | 11.3% | 15 |
| tcf.Reach 3 | 4.9 | 10.4% | 5 |
| cli.Dancer 1.1 | 6.1 | 8.8% | 0 |
| ratosh.Wesco 1.4 | 6.8 | 7.4% | 2 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.8% | 0 |
| sample.VelociRobot 1.0 | 9.3 | 3.2% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 92.4 | 23 / 35 | 6621 |
| 2 | 1 | 71.7 | 92.7 | 23 / 35 | 6370 |
| 3 | 1 | 71.5 | 89.2 | 21 / 35 | 6505 |
| 4 | 1 | 72.1 | 94.6 | 24 / 35 | 6132 |
| 5 | 1 | 72.1 | 91.4 | 19 / 35 | 6683 |
| 6 | 1 | 71.2 | 89.8 | 18 / 35 | 6305 |
| 7 | 1 | 73.0 | 94.9 | 27 / 35 | 6633 |
| 8 | 1 | 71.2 | 90.2 | 21 / 35 | 6019 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 104 | 74% |
| stelo.Spread 0.9 | 73 | 82% |
| jcs.Seth 1.8 | 29 | 83% |
| tcf.Reach 3 | 11 | 73% |
| cli.Dancer 1.1 | 5 | 100% |
| ratosh.Wesco 1.4 | 1 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 106 of 280 rounds, at a mean tick of 1112. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 47 | 44% | 106 |
| stelo.Spread 0.9 | 31 | 29% | 86 |
| jcs.Seth 1.8 | 15 | 14% | 44 |
| tcf.Reach 3 | 9 | 8% | 23 |
| ratosh.Wesco 1.4 | 2 | 2% | 8 |
| cli.Dancer 1.1 | 1 | 1% | 11 |
| sample.VelociRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 213351 melee ticks, 121111 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 32 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 64340 sent, 58218 reached their opponent, 9825 virtual hits (16.9% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 200 over 8 battles (25.0 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 87.5 | 107 / 280 | 2.13 | 18.2% | 38982 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.4 | 18.7% | 149 |
| hadur117.Hadur 3.27.1wm | 1.6 | 18.2% | 107 |
| gh.mini.Gruwel 0.9 | 3.6 | 12.4% | 13 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.0 | 12.0% | 9 |
| rz.HawkOnFire 0.1 | 4.4 | 11.0% | 3 |
| wit.Chuliath 1.0 | 6.5 | 6.9% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.0% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.9 | 5.5% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.2 | 81.6 | 13 / 35 | 4797 |
| 2 | 2 | 68.5 | 86.7 | 12 / 35 | 5052 |
| 3 | 1 | 69.8 | 92.7 | 17 / 35 | 4859 |
| 4 | 1 | 69.7 | 89.8 | 15 / 35 | 5209 |
| 5 | 1 | 68.5 | 86.3 | 14 / 35 | 5201 |
| 6 | 2 | 68.0 | 87.6 | 11 / 35 | 4744 |
| 7 | 2 | 67.5 | 87.9 | 12 / 35 | 4357 |
| 8 | 2 | 68.1 | 87.0 | 13 / 35 | 4763 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 134 | 38% |
| gh.mini.Gruwel 0.9 | 35 | 80% |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 72% |
| rz.HawkOnFire 0.1 | 14 | 100% |
| stelo.MyAgileRobot 0.2 | 1 | 100% |

Hadur died in 174 of 280 rounds, at a mean tick of 1111. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 105 | 60% | 154 |
| gh.mini.Gruwel 0.9 | 24 | 14% | 54 |
| dmh.robocode.robot.BlackDeath 9.2 | 23 | 13% | 38 |
| rz.HawkOnFire 0.1 | 12 | 7% | 24 |
| wit.Chuliath 1.0 | 4 | 2% | 5 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 2% | 3 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 195611 melee ticks, 132733 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57197 sent, 50919 reached their opponent, 8196 virtual hits (16.1% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.3 | 243 / 280 | 1.34 | 23.2% | 56406 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 23.2% | 243 |
| bzdp.Pansy 2.1 | 2.8 | 12.2% | 8 |
| bvh.micro.Freya 0.3 | 3.1 | 11.6% | 10 |
| alpha.RainingFire 1.0 | 3.4 | 11.9% | 8 |
| mz.Cork 0.1 | 5.3 | 10.4% | 2 |
| m3thos.Eva02 0.7.1 | 5.9 | 9.9% | 6 |
| bvh.mini.Fenrir 0.39 | 6.6 | 8.9% | 2 |
| dl.BetterWalls 1.0 | 8.0 | 4.8% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.3 | 3.7% | 0 |
| sample.MyFirstRobot 1.0 | 9.8 | 3.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 96.2 | 33 / 35 | 6572 |
| 2 | 1 | 74.2 | 95.9 | 29 / 35 | 7242 |
| 3 | 1 | 73.6 | 96.2 | 27 / 35 | 7180 |
| 4 | 1 | 73.0 | 94.3 | 30 / 35 | 6397 |
| 5 | 1 | 75.1 | 100.0 | 35 / 35 | 7380 |
| 6 | 1 | 74.3 | 96.8 | 30 / 35 | 7278 |
| 7 | 1 | 73.4 | 94.9 | 29 / 35 | 6903 |
| 8 | 1 | 74.4 | 95.9 | 30 / 35 | 7454 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 72 | 94% |
| bzdp.Pansy 2.1 | 60 | 95% |
| alpha.RainingFire 1.0 | 57 | 91% |
| mz.Cork 0.1 | 32 | 97% |
| m3thos.Eva02 0.7.1 | 25 | 88% |
| bvh.mini.Fenrir 0.39 | 11 | 100% |
| dl.BetterWalls 1.0 | 2 | 100% |

Hadur died in 37 of 280 rounds, at a mean tick of 842. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 10 | 27% | 59 |
| bzdp.Pansy 2.1 | 7 | 19% | 58 |
| mz.Cork 0.1 | 7 | 19% | 47 |
| bvh.micro.Freya 0.3 | 6 | 16% | 56 |
| m3thos.Eva02 0.7.1 | 4 | 11% | 38 |
| bvh.mini.Fenrir 0.39 | 3 | 8% | 11 |
| dl.BetterWalls 1.0 | 0 | 0% | 8 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 2 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 182095 melee ticks, 60864 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59218 sent, 53241 reached their opponent, 11521 virtual hits (21.6% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 352 over 8 battles (44.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.2 | 225 / 280 | 1.97 | 20.2% | 51264 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 20.2% | 225 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.3 | 10.8% | 9 |
| EBBU.Sim2 1.02 | 4.0 | 9.8% | 4 |
| germ.TheMind .2 | 4.1 | 9.8% | 10 |
| agrach.Dalek 1.0 | 4.5 | 9.6% | 14 |
| stelo.UntouchableNano 1.3 | 5.8 | 8.8% | 6 |
| lmk.ACPFinal 0.1 | 6.8 | 8.4% | 3 |
| mn.nano.perceptual.Impact 1.3.0 | 7.9 | 8.0% | 2 |
| mb.Beast 0.1 | 8.1 | 8.0% | 4 |
| skm.Ryubot 1.0 | 9.6 | 6.6% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 89.2 | 30 / 35 | 6073 |
| 2 | 1 | 69.9 | 89.5 | 27 / 35 | 6611 |
| 3 | 1 | 70.0 | 89.5 | 28 / 35 | 6683 |
| 4 | 1 | 70.6 | 91.1 | 29 / 35 | 6681 |
| 5 | 1 | 70.7 | 92.4 | 31 / 35 | 6559 |
| 6 | 1 | 68.5 | 85.4 | 26 / 35 | 6172 |
| 7 | 1 | 67.9 | 84.8 | 24 / 35 | 6072 |
| 8 | 1 | 70.4 | 91.7 | 30 / 35 | 6413 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agrach.Dalek 1.0 | 45 | 96% |
| stelo.UntouchableNano 1.3 | 39 | 92% |
| EBBU.Sim2 1.02 | 33 | 97% |
| germ.TheMind .2 | 31 | 97% |
| com.syncleus.robocode.Dreadnaught 0.1 | 28 | 93% |
| mb.Beast 0.1 | 24 | 100% |
| lmk.ACPFinal 0.1 | 22 | 95% |
| skm.Ryubot 1.0 | 11 | 91% |
| mn.nano.perceptual.Impact 1.3.0 | 3 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 399. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 17 | 30% | 22 |
| agrach.Dalek 1.0 | 8 | 14% | 56 |
| mb.Beast 0.1 | 7 | 12% | 33 |
| com.syncleus.robocode.Dreadnaught 0.1 | 6 | 11% | 42 |
| lmk.ACPFinal 0.1 | 6 | 11% | 31 |
| EBBU.Sim2 1.02 | 5 | 9% | 28 |
| germ.TheMind .2 | 3 | 5% | 21 |
| skm.Ryubot 1.0 | 3 | 5% | 9 |
| stelo.UntouchableNano 1.3 | 2 | 4% | 33 |

Posture (Hadur's M records, 266 rounds): 121161 melee ticks, 30224 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 39616 sent, 33598 reached their opponent, 9978 virtual hits (29.7% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 93.0 | 199 / 280 | 1.63 | 21.1% | 50202 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 21.1% | 199 |
| justin.Mallais 14.0 | 2.0 | 15.1% | 45 |
| bvh.mini.Freya 0.55 | 3.1 | 12.3% | 7 |
| bts.mega.Gnarly 1.4 | 4.4 | 11.1% | 14 |
| cs.Wren 1.0 | 5.1 | 10.0% | 3 |
| kdf.KoulDestroyer 1.0 | 5.4 | 10.0% | 10 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.4 | 6.6% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.6 | 5.8% | 1 |
| matt.UnderDark3 2.4.34 | 9.3 | 4.3% | 0 |
| bzdp.BoxCar 2.0 | 9.8 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 95.6 | 26 / 35 | 6532 |
| 2 | 1 | 69.6 | 86.0 | 20 / 35 | 5918 |
| 3 | 1 | 72.2 | 94.9 | 25 / 35 | 6398 |
| 4 | 1 | 71.9 | 93.3 | 23 / 35 | 6261 |
| 5 | 1 | 71.7 | 94.6 | 26 / 35 | 6092 |
| 6 | 1 | 71.6 | 91.4 | 25 / 35 | 6219 |
| 7 | 1 | 71.8 | 92.7 | 27 / 35 | 6160 |
| 8 | 1 | 72.6 | 95.2 | 27 / 35 | 6622 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 118 | 82% |
| bts.mega.Gnarly 1.4 | 41 | 85% |
| bvh.mini.Freya 0.55 | 35 | 91% |
| kdf.KoulDestroyer 1.0 | 26 | 88% |
| cs.Wren 1.0 | 10 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 50% |
| matt.UnderDark3 2.4.34 | 1 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 0% |

Hadur died in 83 of 280 rounds, at a mean tick of 799. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 28 | 34% | 118 |
| bts.mega.Gnarly 1.4 | 18 | 22% | 50 |
| bvh.mini.Freya 0.55 | 13 | 16% | 39 |
| kdf.KoulDestroyer 1.0 | 10 | 12% | 26 |
| cs.Wren 1.0 | 6 | 7% | 26 |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 5% | 8 |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 4% | 6 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 4 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 263 rounds): 174382 melee ticks, 62927 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 41 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 54640 sent, 48172 reached their opponent, 10726 virtual hits (22.3% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1wm against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.0 | 227 / 280 | 1.40 | 24.7% | 55506 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 24.7% | 227 |
| bvh.fry.Freya 0.82 | 2.0 | 16.0% | 11 |
| az.Ololobot 0.2.4 | 3.0 | 14.1% | 39 |
| winamp32.micro.MicroMacro 1.0 | 4.4 | 9.6% | 1 |
| gimp.GimpBot 0.1 | 4.9 | 9.0% | 0 |
| apollokidd.ApolloKidd 0.9 | 6.1 | 7.8% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.8 | 6.9% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.1% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 95.0 | 29 / 35 | 7370 |
| 2 | 1 | 72.2 | 93.9 | 24 / 35 | 6694 |
| 3 | 1 | 74.0 | 97.5 | 33 / 35 | 7047 |
| 4 | 1 | 74.2 | 98.2 | 32 / 35 | 6914 |
| 5 | 1 | 72.6 | 93.2 | 26 / 35 | 6927 |
| 6 | 1 | 72.3 | 93.6 | 26 / 35 | 6633 |
| 7 | 1 | 73.1 | 93.2 | 27 / 35 | 7254 |
| 8 | 1 | 73.1 | 95.0 | 30 / 35 | 6667 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 117 | 84% |
| bvh.fry.Freya 0.82 | 102 | 94% |
| winamp32.micro.MicroMacro 1.0 | 17 | 100% |
| gimp.GimpBot 0.1 | 12 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |
| apollokidd.ApolloKidd 0.9 | 2 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 1154. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 28 | 53% | 129 |
| bvh.fry.Freya 0.82 | 15 | 28% | 83 |
| winamp32.micro.MicroMacro 1.0 | 4 | 8% | 26 |
| apollokidd.ApolloKidd 0.9 | 2 | 4% | 8 |
| gimp.GimpBot 0.1 | 1 | 2% | 18 |
| stelo.SoRobotNanoMelee 1.2 | 1 | 2% | 9 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 2% | 5 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 2% | 2 |

Posture (Hadur's M records, 265 rounds): 192882 melee ticks, 117917 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 88 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54856 sent, 49358 reached their opponent, 9744 virtual hits (19.7% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 281 over 8 battles (35.1 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 92.9 | 216 / 280 | 1.64 | 21.8% | 51583 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 21.8% | 216 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.3% | 29 |
| kano.gamma.KanoGamma 1.8 | 3.1 | 12.3% | 13 |
| mz.AntiGrav 1.0 | 4.3 | 11.1% | 6 |
| Polkwane.SmashMelee 1.0 | 5.1 | 10.3% | 6 |
| stelo.Randomness 1.0 | 6.1 | 9.0% | 7 |
| alpha.BlackIce 1.0 | 6.4 | 8.7% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.2% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.8% | 0 |
| sample.Corners 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 87.9 | 23 / 35 | 6065 |
| 2 | 1 | 72.1 | 90.5 | 24 / 35 | 6522 |
| 3 | 1 | 73.2 | 95.2 | 28 / 35 | 6559 |
| 4 | 1 | 73.1 | 92.7 | 29 / 35 | 6749 |
| 5 | 1 | 73.9 | 96.2 | 30 / 35 | 6866 |
| 6 | 1 | 71.4 | 92.4 | 26 / 35 | 5564 |
| 7 | 1 | 73.4 | 94.9 | 30 / 35 | 6604 |
| 8 | 1 | 72.9 | 93.7 | 26 / 35 | 6654 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 95 | 87% |
| kano.gamma.KanoGamma 1.8 | 55 | 96% |
| mz.AntiGrav 1.0 | 30 | 100% |
| stelo.Randomness 1.0 | 23 | 83% |
| Polkwane.SmashMelee 1.0 | 23 | 91% |
| alpha.BlackIce 1.0 | 8 | 75% |
| amk.superstrike.SuperStrike 0.3 | 3 | 100% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 817. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 22 | 34% | 76 |
| kano.gamma.KanoGamma 1.8 | 13 | 20% | 80 |
| Polkwane.SmashMelee 1.0 | 10 | 16% | 26 |
| mz.AntiGrav 1.0 | 7 | 11% | 37 |
| stelo.Randomness 1.0 | 7 | 11% | 36 |
| alpha.BlackIce 1.0 | 3 | 5% | 16 |
| amk.superstrike.SuperStrike 0.3 | 2 | 3% | 6 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 189526 melee ticks, 55878 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 90 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59303 sent, 53143 reached their opponent, 11284 virtual hits (21.2% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 189 over 8 battles (23.6 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.1 | 177 / 280 | 1.89 | 19.8% | 42589 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 19.8% | 177 |
| eem.EvBotNG v12.8 | 2.0 | 15.7% | 65 |
| ary.Swarm 1.1 | 3.4 | 12.7% | 11 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 12.5% | 15 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.8% | 8 |
| shrub.Silver v048 | 6.0 | 9.1% | 2 |
| zyx.nano.Ant 1.1 | 7.1 | 7.4% | 0 |
| stelo.Mirror 1.1 | 8.0 | 5.4% | 2 |
| jsal.Jsalbot 1.0 | 8.9 | 4.6% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 89.5 | 19 / 35 | 5348 |
| 2 | 1 | 72.3 | 94.3 | 27 / 35 | 5703 |
| 3 | 1 | 69.3 | 88.3 | 16 / 35 | 5217 |
| 4 | 1 | 71.2 | 93.0 | 24 / 35 | 5356 |
| 5 | 1 | 71.7 | 93.3 | 25 / 35 | 5648 |
| 6 | 1 | 69.1 | 82.9 | 23 / 35 | 5092 |
| 7 | 1 | 70.6 | 91.1 | 24 / 35 | 5221 |
| 8 | 1 | 69.5 | 88.3 | 19 / 35 | 5004 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 109 | 75% |
| lessonz.robocode.Oz 0.5.0 | 40 | 93% |
| ary.Swarm 1.1 | 36 | 92% |
| simonton.nano.MeleeSeed 1.8 | 18 | 100% |
| shrub.Silver v048 | 5 | 100% |
| stelo.Mirror 1.1 | 2 | 100% |

Hadur died in 103 of 280 rounds, at a mean tick of 918. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 52 | 50% | 130 |
| lessonz.robocode.Oz 0.5.0 | 19 | 18% | 42 |
| ary.Swarm 1.1 | 12 | 12% | 48 |
| simonton.nano.MeleeSeed 1.8 | 11 | 11% | 31 |
| shrub.Silver v048 | 6 | 6% | 17 |
| stelo.Mirror 1.1 | 3 | 3% | 5 |
| zyx.nano.Ant 1.1 | 0 | 0% | 5 |
| jsal.Jsalbot 1.0 | 0 | 0% | 1 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 193694 melee ticks, 90821 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 62 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 60907 sent, 54620 reached their opponent, 8558 virtual hits (15.7% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 216 over 8 battles (27.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 97.3 | 253 / 280 | 1.25 | 23.6% | 63038 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 23.6% | 253 |
| wompi.Wallaby 5.1 | 2.0 | 14.6% | 16 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.1% | 4 |
| ara.Shera 0.88 | 4.0 | 11.3% | 5 |
| amz.NanoClone 1.41 | 5.1 | 9.0% | 1 |
| dsw.StaticD 1.0 | 6.6 | 6.6% | 1 |
| stelo.MirrorMicro 1.0 | 7.4 | 6.0% | 0 |
| maribo.IotaCT 1.1 | 7.8 | 6.0% | 0 |
| mme.NikeEnhanced 2.0 | 8.6 | 5.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 98.4 | 33 / 35 | 8267 |
| 2 | 1 | 75.1 | 100.0 | 35 / 35 | 8009 |
| 3 | 1 | 74.4 | 95.9 | 31 / 35 | 7806 |
| 4 | 1 | 73.3 | 95.6 | 29 / 35 | 7299 |
| 5 | 1 | 74.9 | 98.4 | 33 / 35 | 8179 |
| 6 | 1 | 74.5 | 98.4 | 33 / 35 | 7825 |
| 7 | 1 | 73.8 | 95.9 | 28 / 35 | 7761 |
| 8 | 1 | 74.0 | 95.6 | 31 / 35 | 7892 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 158 | 98% |
| maribo.mini.MiniQuester 0.1 | 74 | 100% |
| ara.Shera 0.88 | 19 | 89% |
| dsw.StaticD 1.0 | 3 | 100% |
| amz.NanoClone 1.41 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 100% |
| mme.NikeEnhanced 2.0 | 1 | 100% |

Hadur died in 27 of 280 rounds, at a mean tick of 869. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 12 | 44% | 133 |
| ara.Shera 0.88 | 8 | 30% | 36 |
| maribo.mini.MiniQuester 0.1 | 3 | 11% | 80 |
| amz.NanoClone 1.41 | 2 | 7% | 7 |
| dsw.StaticD 1.0 | 1 | 4% | 14 |
| maribo.IotaCT 1.1 | 1 | 4% | 3 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 4 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 195620 melee ticks, 68287 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 95 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 95 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 60135 sent, 54096 reached their opponent, 12510 virtual hits (23.1% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 220 over 8 battles (27.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 84.8 | 104 / 280 | 2.36 | 18.3% | 42392 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 19.3% | 141 |
| hadur117.Hadur 3.27.1wm | 1.9 | 18.3% | 104 |
| brainfade.melee.Dusk 0.44 | 3.5 | 12.4% | 26 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.3% | 7 |
| wcsv.melee.EngineerMelee 0.1 | 4.8 | 10.6% | 0 |
| Krabb.akim2.Akim2 1.1b | 5.6 | 9.3% | 2 |
| jab.DiamondStealer 5 | 7.4 | 7.3% | 1 |
| mz.NanoGod 2.02 | 7.6 | 7.3% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.9% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.8 | 80.6 | 11 / 35 | 5047 |
| 2 | 2 | 68.9 | 84.4 | 14 / 35 | 5020 |
| 3 | 2 | 70.0 | 87.9 | 15 / 35 | 5495 |
| 4 | 2 | 68.1 | 81.3 | 11 / 35 | 4912 |
| 5 | 1 | 70.8 | 89.2 | 17 / 35 | 5564 |
| 6 | 2 | 69.8 | 87.0 | 12 / 35 | 5508 |
| 7 | 2 | 69.0 | 83.2 | 11 / 35 | 5396 |
| 8 | 2 | 69.6 | 85.1 | 13 / 35 | 5450 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 120 | 41% |
| brainfade.melee.Dusk 0.44 | 36 | 86% |
| dummy.micro.Sparrow 2.5 | 14 | 86% |
| Krabb.akim2.Akim2 1.1b | 4 | 75% |
| wcsv.melee.EngineerMelee 0.1 | 4 | 100% |
| jab.DiamondStealer 5 | 3 | 100% |
| mz.NanoGod 2.02 | 2 | 100% |

Hadur died in 176 of 280 rounds, at a mean tick of 1579. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 110 | 63% | 162 |
| brainfade.melee.Dusk 0.44 | 19 | 11% | 46 |
| dummy.micro.Sparrow 2.5 | 19 | 11% | 31 |
| wcsv.melee.EngineerMelee 0.1 | 10 | 6% | 13 |
| mz.NanoGod 2.02 | 7 | 4% | 9 |
| Krabb.akim2.Akim2 1.1b | 6 | 3% | 11 |
| jab.DiamondStealer 5 | 5 | 3% | 8 |

Posture (Hadur's M records, 266 rounds): 198462 melee ticks, 214015 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60216 sent, 53863 reached their opponent, 9457 virtual hits (17.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 96.3 | 234 / 280 | 1.34 | 23.2% | 59204 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 23.2% | 234 |
| stelo.Liblix 0.3.1 | 2.1 | 14.9% | 31 |
| tzu.TheArtOfWar 1.2 | 2.9 | 13.6% | 13 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.8% | 2 |
| stf.PanzerGeneral 0.1 | 6.4 | 7.4% | 0 |
| jwirde.Gort 2.0 | 6.5 | 7.2% | 0 |
| wompi.Quokka 1.6 | 6.6 | 7.0% | 0 |
| disan.Chair 2.2.0 | 6.6 | 7.3% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 4.9% | 0 |
| sample.Crazy 1.0 | 9.6 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 96.5 | 29 / 35 | 7274 |
| 2 | 1 | 74.2 | 96.8 | 30 / 35 | 7357 |
| 3 | 1 | 74.8 | 98.7 | 31 / 35 | 7630 |
| 4 | 1 | 74.4 | 96.8 | 30 / 35 | 7645 |
| 5 | 1 | 73.7 | 94.9 | 28 / 35 | 7219 |
| 6 | 1 | 73.0 | 94.3 | 27 / 35 | 7069 |
| 7 | 1 | 74.4 | 99.0 | 33 / 35 | 7611 |
| 8 | 1 | 73.0 | 93.0 | 26 / 35 | 7399 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 124 | 90% |
| tzu.TheArtOfWar 1.2 | 95 | 93% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 14 | 86% |
| disan.Chair 2.2.0 | 10 | 100% |
| sample.Crazy 1.0 | 4 | 100% |
| jwirde.Gort 2.0 | 4 | 100% |
| stf.PanzerGeneral 0.1 | 3 | 100% |
| wompi.Quokka 1.6 | 2 | 100% |

Hadur died in 46 of 280 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 19 | 41% | 139 |
| tzu.TheArtOfWar 1.2 | 15 | 33% | 82 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 10 | 22% | 25 |
| jwirde.Gort 2.0 | 2 | 4% | 6 |
| disan.Chair 2.2.0 | 0 | 0% | 9 |
| stf.PanzerGeneral 0.1 | 0 | 0% | 7 |
| wompi.Quokka 1.6 | 0 | 0% | 5 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 4 |
| sample.Crazy 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 192541 melee ticks, 65369 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 71 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62742 sent, 56806 reached their opponent, 12553 virtual hits (22.1% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.2 | 187 / 280 | 1.70 | 21.7% | 52959 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 21.7% | 187 |
| jje.BagPuss 1.2 | 2.0 | 12.7% | 9 |
| eem.IWillFireNoBullet v2.8 | 3.3 | 11.0% | 69 |
| myl.nano.Graviton 1.10 | 4.1 | 10.6% | 3 |
| fm.claire 1.7 | 5.6 | 9.2% | 2 |
| sul.Lunar 1.1 | 5.8 | 9.3% | 3 |
| pez.mini.ChironexFleckeri 0.5 | 7.0 | 8.5% | 4 |
| hvilela.HVilela 0.9 | 7.4 | 8.0% | 0 |
| wit.Deep7 2.0 | 9.0 | 5.2% | 3 |
| abud.ThirdRobo 1.0 | 9.9 | 3.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 93.7 | 20 / 35 | 7041 |
| 2 | 1 | 69.8 | 85.1 | 21 / 35 | 6141 |
| 3 | 1 | 73.3 | 95.9 | 29 / 35 | 6758 |
| 4 | 1 | 72.6 | 92.7 | 24 / 35 | 7191 |
| 5 | 1 | 72.3 | 95.2 | 24 / 35 | 6409 |
| 6 | 1 | 70.7 | 91.1 | 19 / 35 | 5944 |
| 7 | 1 | 73.1 | 94.0 | 27 / 35 | 6953 |
| 8 | 1 | 71.5 | 90.2 | 23 / 35 | 6522 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 100 | 56% |
| jje.BagPuss 1.2 | 49 | 90% |
| myl.nano.Graviton 1.10 | 29 | 97% |
| sul.Lunar 1.1 | 22 | 100% |
| pez.mini.ChironexFleckeri 0.5 | 21 | 95% |
| fm.claire 1.7 | 10 | 90% |
| wit.Deep7 2.0 | 6 | 83% |
| hvilela.HVilela 0.9 | 2 | 100% |
| abud.ThirdRobo 1.0 | 1 | 0% |

Hadur died in 93 of 280 rounds, at a mean tick of 1501. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 45 | 48% | 0 |
| jje.BagPuss 1.2 | 16 | 17% | 111 |
| sul.Lunar 1.1 | 8 | 9% | 49 |
| pez.mini.ChironexFleckeri 0.5 | 8 | 9% | 35 |
| myl.nano.Graviton 1.10 | 5 | 5% | 42 |
| hvilela.HVilela 0.9 | 5 | 5% | 15 |
| wit.Deep7 2.0 | 3 | 3% | 6 |
| fm.claire 1.7 | 2 | 2% | 20 |
| abud.ThirdRobo 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 234560 melee ticks, 113470 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 59 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70164 sent, 64264 reached their opponent, 10870 virtual hits (16.9% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1wm against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 207 over 8 battles (25.9 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.4 | 138 / 280 | 2.04 | 18.8% | 42346 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wm | 1.0 | 18.8% | 138 |
| kc.mini.Mirage 0.2 | 2.1 | 16.5% | 65 |
| rsalesc.melee.Medina 0.4.5 | 2.9 | 15.9% | 66 |
| mz.MicroSheep 1.0 | 4.1 | 10.6% | 2 |
| cx.Princess 1.0 | 5.1 | 9.5% | 6 |
| sadoner.killer 0.2 | 5.8 | 8.8% | 2 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.1% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.3% | 0 |
| kurios.DOSexe .9a | 8.8 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 84.8 | 14 / 35 | 5214 |
| 2 | 1 | 68.3 | 86.3 | 13 / 35 | 5202 |
| 3 | 1 | 68.3 | 85.4 | 14 / 35 | 5240 |
| 4 | 1 | 68.6 | 88.3 | 15 / 35 | 5194 |
| 5 | 1 | 69.9 | 89.8 | 21 / 35 | 5252 |
| 6 | 1 | 69.2 | 89.8 | 18 / 35 | 5094 |
| 7 | 1 | 71.3 | 93.0 | 23 / 35 | 5928 |
| 8 | 1 | 69.9 | 89.8 | 20 / 35 | 5222 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 111 | 70% |
| rsalesc.melee.Medina 0.4.5 | 67 | 61% |
| mz.MicroSheep 1.0 | 10 | 80% |
| cx.Princess 1.0 | 10 | 70% |
| sadoner.killer 0.2 | 3 | 100% |
| arthord.NanoSatanMelee Beta | 1 | 100% |

Hadur died in 143 of 280 rounds, at a mean tick of 965. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 61 | 43% | 131 |
| rsalesc.melee.Medina 0.4.5 | 49 | 34% | 93 |
| sadoner.killer 0.2 | 10 | 7% | 12 |
| arthord.NanoSatanMelee Beta | 9 | 6% | 14 |
| mz.MicroSheep 1.0 | 8 | 6% | 13 |
| cx.Princess 1.0 | 5 | 3% | 10 |
| kurios.DOSexe .9a | 1 | 1% | 2 |
| mbro.Detektor3 0.1.1 | 0 | 0% | 3 |
| jeremyreeder.collective.Prophet 5 | 0 | 0% | 2 |

Posture (Hadur's M records, 270 rounds): 196842 melee ticks, 126591 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 55 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 55659 sent, 49200 reached their opponent, 7960 virtual hits (16.2% of those reached).

