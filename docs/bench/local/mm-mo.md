# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3545875. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.6 | 40 / 70 | 1.76 | 20.0% | 12744 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 20.0% | 40 |
| voidious.Diamond 1.8.28 | 2.0 | 19.1% | 25 |
| sgp.JollyNinja 3.53 | 4.0 | 11.8% | 5 |
| lorneswork.Predator 1.0 | 4.0 | 10.8% | 1 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 10.9% | 0 |
| mz.MicroGodMelee 1 | 6.0 | 8.4% | 0 |
| adt.Ar2 1.0 | 7.0 | 6.6% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.1% | 0 |
| skm.butterfly 1.0 | 9.0 | 3.9% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 89.2 | 19 / 35 | 6241 |
| 2 | 1 | 71.6 | 94.0 | 21 / 35 | 6503 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 49 | 61% |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 100% |
| sgp.JollyNinja 3.53 | 4 | 50% |
| lorneswork.Predator 1.0 | 3 | 67% |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 100% |

Hadur died in 31 of 70 rounds, at a mean tick of 1380. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 23 | 74% | 55 |
| sgp.JollyNinja 3.53 | 2 | 6% | 5 |
| lorneswork.Predator 1.0 | 2 | 6% | 4 |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 6% | 4 |
| adt.Ar2 1.0 | 1 | 3% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 46929 melee ticks, 96683 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14561 sent, 12881 reached their opponent, 2423 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2589067. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 65 over 2 battles (32.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 86.3 | 45 / 70 | 2.23 | 20.1% | 12590 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 20.1% | 45 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 13.2% | 9 |
| lrem.micro.SpikeSoldier 0.4 | 3.0 | 12.4% | 1 |
| pulsar.PulsarMax 0.8.9 | 3.0 | 12.8% | 8 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.8% | 2 |
| sch.Simone 0.3d | 6.5 | 8.3% | 4 |
| Noran.BitchingElk 0.054 | 7.0 | 7.6% | 2 |
| fnc.bandit.Bandit 5.2.0 | 7.5 | 7.5% | 0 |
| stelo.PatternRobot 1.0 | 9.0 | 5.4% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 86.0 | 23 / 35 | 6471 |
| 2 | 1 | 70.1 | 86.7 | 22 / 35 | 6119 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 16 | 75% |
| pulsar.PulsarMax 0.8.9 | 11 | 82% |
| com.cohesiva.robocode.ManOwaR 1.0 | 7 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 7 | 100% |
| sch.Simone 0.3d | 5 | 80% |
| Noran.BitchingElk 0.054 | 3 | 100% |
| fnc.bandit.Bandit 5.2.0 | 1 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 26 of 70 rounds, at a mean tick of 788. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 10 | 38% | 23 |
| lrem.micro.SpikeSoldier 0.4 | 6 | 23% | 10 |
| sch.Simone 0.3d | 4 | 15% | 9 |
| pulsar.PulsarMax 0.8.9 | 2 | 8% | 12 |
| fnc.bandit.Bandit 5.2.0 | 1 | 4% | 3 |
| fullsail.SweetTea 1.1 | 1 | 4% | 2 |
| stelo.PatternRobot 1.0 | 1 | 4% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 0 | 0% | 5 |
| Noran.BitchingElk 0.054 | 0 | 0% | 5 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 53477 melee ticks, 15228 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 25 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 18606 sent, 17038 reached their opponent, 3143 virtual hits (18.4% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2819823. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 55 over 2 battles (27.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 96.3 | 63 / 70 | 1.33 | 23.2% | 16183 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 23.2% | 63 |
| radnor.DoctorBob 1.42 | 2.5 | 13.4% | 1 |
| vuen.Cake 2.51 | 3.0 | 12.8% | 4 |
| kawigi.nano.Lib 1.0 | 3.5 | 12.5% | 2 |
| adt.Ar1 2.1 | 5.5 | 7.5% | 0 |
| urdos.URDOS 1.3 | 6.0 | 7.3% | 0 |
| oa.weak.FlyMk1 0.1 | 6.5 | 6.9% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.0 | 5.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 97.8 | 32 / 35 | 7748 |
| 2 | 1 | 73.9 | 94.9 | 31 / 35 | 8435 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 29 | 93% |
| radnor.DoctorBob 1.42 | 25 | 100% |
| kawigi.nano.Lib 1.0 | 8 | 100% |
| oa.weak.FlyMk1 0.1 | 2 | 100% |
| adt.Ar1 2.1 | 1 | 100% |

Hadur died in 7 of 70 rounds, at a mean tick of 618. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 2 | 29% | 25 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 29% | 2 |
| radnor.DoctorBob 1.42 | 1 | 14% | 24 |
| kawigi.nano.Lib 1.0 | 1 | 14% | 12 |
| urdos.URDOS 1.3 | 1 | 14% | 2 |
| adt.Ar1 2.1 | 0 | 0% | 2 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 41852 melee ticks, 14470 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 41 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 12509 sent, 10873 reached their opponent, 3327 virtual hits (30.6% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3555452. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 89.4 | 18 / 70 | 1.96 | 19.3% | 13328 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.1% | 50 |
| hadur117.Hadur 3.27.1mo | 2.0 | 19.3% | 18 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 12.8% | 1 |
| TNT.TNT 0.99.1 | 4.0 | 10.6% | 2 |
| josago.Jorgito 0.16 | 5.0 | 8.9% | 0 |
| css.Delitioner 0.11 | 6.5 | 6.9% | 0 |
| rampancy.Durandal 2.1d | 7.0 | 5.8% | 0 |
| tj.zombie1n 1.0.1 | 7.5 | 6.2% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.8% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.6 | 87.9 | 9 / 35 | 6889 |
| 2 | 2 | 70.2 | 90.8 | 9 / 35 | 6439 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 49 | 22% |
| TNT.TNT 0.99.1 | 5 | 60% |
| apc.LeeroyJenkins2 1.0 | 3 | 67% |
| tj.zombie1n 1.0.1 | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 53 of 70 rounds, at a mean tick of 2272. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 42 | 79% | 54 |
| apc.LeeroyJenkins2 1.0 | 5 | 9% | 9 |
| TNT.TNT 0.99.1 | 4 | 8% | 5 |
| josago.Jorgito 0.16 | 1 | 2% | 1 |
| css.Delitioner 0.11 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 64503 melee ticks, 90755 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 44 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19148 sent, 17492 reached their opponent, 2574 virtual hits (14.7% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3859356. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 31 over 2 battles (15.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 82.9 | 25 / 70 | 2.54 | 17.4% | 9925 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 17.4% | 25 |
| cb.fire.Firestarter 2.0f | 2.5 | 16.9% | 28 |
| justin.DemonicRage 3.4 | 2.5 | 16.8% | 12 |
| wompi.Numbat 2.1 | 4.0 | 12.4% | 2 |
| axeBots.HataMoto 3.09 | 5.0 | 9.6% | 4 |
| ms.Ares 0.19 | 6.0 | 9.0% | 0 |
| supersample.SuperBoxBot 1.0 | 7.0 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 4.9% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 4.0% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 82.5 | 13 / 35 | 5020 |
| 2 | 1 | 67.3 | 83.2 | 12 / 35 | 4905 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 15 | 67% |
| cb.fire.Firestarter 2.0f | 15 | 40% |
| wompi.Numbat 2.1 | 7 | 100% |
| axeBots.HataMoto 3.09 | 3 | 67% |

Hadur died in 46 of 70 rounds, at a mean tick of 1007. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 14 | 30% | 26 |
| cb.fire.Firestarter 2.0f | 14 | 30% | 19 |
| wompi.Numbat 2.1 | 10 | 22% | 16 |
| axeBots.HataMoto 3.09 | 3 | 7% | 5 |
| ms.Ares 0.19 | 2 | 4% | 2 |
| supersample.SuperBoxBot 1.0 | 1 | 2% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 2% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 51664 melee ticks, 29275 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 47 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15521 sent, 13839 reached their opponent, 2370 virtual hits (17.1% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3156267. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 98.3 | 64 / 70 | 1.16 | 23.3% | 14145 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 23.3% | 64 |
| jekl.StoneGhost 0.7 | 2.0 | 14.2% | 2 |
| origin.SleepSiphon 1.7b | 3.0 | 12.4% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.8% | 2 |
| mld.Wisdom 1.0 | 5.0 | 9.3% | 0 |
| gg.Wolverine 2.0 | 6.5 | 7.6% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.7% | 0 |
| spinnercat.Omen 1.0 | 7.5 | 6.1% | 0 |
| DBall.NUKE 0.1 | 9.0 | 5.8% | 0 |
| sample.Fire 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 97.5 | 31 / 35 | 6983 |
| 2 | 1 | 74.4 | 99.0 | 33 / 35 | 7162 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 28 | 93% |
| origin.SleepSiphon 1.7b | 23 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 6 | 83% |
| ers.nano.hawk.HawkLA 3.0m | 3 | 100% |
| mld.Wisdom 1.0 | 2 | 100% |
| DBall.NUKE 0.1 | 2 | 100% |
| gg.Wolverine 2.0 | 2 | 100% |
| spinnercat.Omen 1.0 | 1 | 100% |

Hadur died in 7 of 70 rounds, at a mean tick of 833. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 2 | 29% | 20 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 29% | 11 |
| gg.Wolverine 2.0 | 2 | 29% | 4 |
| jekl.StoneGhost 0.7 | 1 | 14% | 18 |
| mld.Wisdom 1.0 | 0 | 0% | 7 |
| ers.nano.hawk.HawkLA 3.0m | 0 | 0% | 6 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |
| DBall.NUKE 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 47225 melee ticks, 18144 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 26 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14391 sent, 12727 reached their opponent, 3199 virtual hits (25.1% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2721400. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 43 over 2 battles (21.5 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 95.1 | 48 / 70 | 1.44 | 22.7% | 15948 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 22.7% | 48 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 16.8% | 13 |
| rtk.Tachikoma 1.0 | 3.0 | 15.4% | 3 |
| franzor.Lizt 1.3.1 | 4.0 | 10.9% | 6 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 10.8% | 0 |
| exauge.GateKeeper 1.1.121g | 6.0 | 7.8% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 7.7% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.2% | 0 |
| sample.Target 1.0 | 9.0 | 2.0% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 94.6 | 23 / 35 | 8281 |
| 2 | 1 | 74.3 | 95.6 | 25 / 35 | 7667 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 30 | 93% |
| rsalesc.melee.Monk 0.3.6c | 20 | 40% |
| franzor.Lizt 1.3.1 | 8 | 63% |
| oog.melee.CapuletDroid 1.1 | 7 | 100% |

Hadur died in 22 of 70 rounds, at a mean tick of 1949. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 14 | 64% | 27 |
| rtk.Tachikoma 1.0 | 4 | 18% | 33 |
| franzor.Lizt 1.3.1 | 3 | 14% | 0 |
| oog.melee.CapuletDroid 1.1 | 1 | 5% | 8 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 60419 melee ticks, 52148 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17481 sent, 15910 reached their opponent, 3375 virtual hits (21.2% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2546898. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 81 over 2 battles (40.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 95.9 | 56 / 70 | 1.37 | 22.3% | 13198 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 22.3% | 56 |
| tm.Yuugao 1.0 | 3.0 | 11.3% | 5 |
| Krabb.sliNk.Garm 0.9u | 3.0 | 12.1% | 4 |
| shrub.Vapour v159 | 3.0 | 12.1% | 3 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.2% | 2 |
| m3thos.Eva00 1.1 | 6.0 | 8.5% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 8.2% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.7% | 0 |
| SHAM.WOW 1.4 | 9.0 | 5.2% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.0 | 28 / 35 | 6375 |
| 2 | 1 | 73.2 | 97.8 | 28 / 35 | 6823 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| Krabb.sliNk.Garm 0.9u | 19 | 84% |
| shrub.Vapour v159 | 17 | 82% |
| tm.Yuugao 1.0 | 12 | 75% |
| com.spp.robocode.MostlyHarmless 010 | 9 | 89% |
| m3thos.Eva00 1.1 | 5 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 100% |
| qualidafial.MajorDick 1.0.1 | 2 | 100% |

Hadur died in 14 of 70 rounds, at a mean tick of 986. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| Krabb.sliNk.Garm 0.9u | 4 | 29% | 15 |
| tm.Yuugao 1.0 | 4 | 29% | 14 |
| shrub.Vapour v159 | 3 | 21% | 16 |
| com.spp.robocode.MostlyHarmless 010 | 2 | 14% | 12 |
| m3thos.Eva00 1.1 | 1 | 7% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 6 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 49787 melee ticks, 17614 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15304 sent, 13707 reached their opponent, 2645 virtual hits (19.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2849648. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 82.7 | 31 / 70 | 2.56 | 17.8% | 9468 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 17.8% | 31 |
| positive.Portia 1.26e | 2.0 | 15.4% | 20 |
| kc.micro.Figment 1.0 | 3.0 | 13.9% | 9 |
| yagami.Tidus 0.11 | 4.5 | 10.6% | 2 |
| pedersen.Grishnakh 1.0 | 4.5 | 10.9% | 2 |
| mc2.enemy.Original 0.9 | 6.0 | 9.6% | 6 |
| dft.Calliope 5.6 | 7.0 | 7.1% | 0 |
| step.nanoPri 1.0 | 8.0 | 6.3% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.3% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.1 | 78.4 | 12 / 35 | 4724 |
| 2 | 1 | 68.5 | 87.0 | 19 / 35 | 4744 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 15 | 60% |
| kc.micro.Figment 1.0 | 12 | 83% |
| pedersen.Grishnakh 1.0 | 8 | 88% |
| mc2.enemy.Original 0.9 | 5 | 60% |
| yagami.Tidus 0.11 | 2 | 100% |

Hadur died in 39 of 70 rounds, at a mean tick of 753. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 10 | 26% | 21 |
| kc.micro.Figment 1.0 | 7 | 18% | 16 |
| mc2.enemy.Original 0.9 | 6 | 15% | 11 |
| yagami.Tidus 0.11 | 6 | 15% | 7 |
| pedersen.Grishnakh 1.0 | 5 | 13% | 7 |
| rdm.Dueler 0.4x | 2 | 5% | 3 |
| robar.nano.Assertive_Melee 0.2 | 2 | 5% | 2 |
| dft.Calliope 5.6 | 1 | 3% | 3 |

Posture (Hadur's M records, 70 rounds): 48018 melee ticks, 18627 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 34 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15437 sent, 13872 reached their opponent, 2159 virtual hits (15.6% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3374704. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 97.6 | 63 / 70 | 1.21 | 22.8% | 14383 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 22.8% | 63 |
| DTF.Kludgy 1.2b | 2.0 | 13.5% | 4 |
| ejb.Polaris 1.0.1 | 3.5 | 12.0% | 1 |
| ne.Chimera 1.2 | 3.5 | 12.4% | 1 |
| vStar.RAFzilla 2.15 | 5.5 | 9.9% | 1 |
| tvv.micro.Antares 1.1.1 | 5.5 | 10.1% | 0 |
| kurios.DOSexe .9b | 7.0 | 6.0% | 0 |
| sam.Samspin 1.0 | 8.0 | 4.9% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.5 | 4.1% | 0 |
| donjezza.Muncho 1.0 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 98.4 | 33 / 35 | 7338 |
| 2 | 1 | 73.1 | 96.8 | 30 / 35 | 7045 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 28 | 93% |
| ejb.Polaris 1.0.1 | 18 | 100% |
| ne.Chimera 1.2 | 10 | 100% |
| vStar.RAFzilla 2.15 | 5 | 100% |
| tvv.micro.Antares 1.1.1 | 2 | 100% |
| kurios.DOSexe .9b | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 7 of 70 rounds, at a mean tick of 852. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 5 | 71% | 25 |
| ne.Chimera 1.2 | 2 | 29% | 12 |
| ejb.Polaris 1.0.1 | 0 | 0% | 20 |
| vStar.RAFzilla 2.15 | 0 | 0% | 4 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 4 |
| kurios.DOSexe .9b | 0 | 0% | 4 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 48067 melee ticks, 24960 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 55 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14886 sent, 13274 reached their opponent, 2545 virtual hits (19.2% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=4038736. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 86.7 | 42 / 70 | 2.20 | 19.0% | 10166 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 19.0% | 42 |
| rz.Aleph 0.34 | 2.0 | 16.2% | 16 |
| cx.mini.Nimrod 0.55 | 3.0 | 11.9% | 4 |
| djc.DynaBot 0.1.1 | 4.0 | 10.7% | 2 |
| rdt199.Warlord 0.73 | 5.0 | 9.5% | 6 |
| br2.MobyDickBot 1.6 | 6.0 | 8.9% | 0 |
| uji.YellohFellah 1.0 | 7.0 | 8.0% | 0 |
| KiraNL.Chupacabra 0.4 | 8.0 | 7.1% | 0 |
| stelo.MirrorNano 1.3 | 9.5 | 4.4% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 87.0 | 20 / 35 | 5041 |
| 2 | 1 | 68.8 | 86.3 | 22 / 35 | 5125 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 24 | 79% |
| djc.DynaBot 0.1.1 | 7 | 71% |
| cx.mini.Nimrod 0.55 | 6 | 67% |
| uji.YellohFellah 1.0 | 5 | 100% |
| br2.MobyDickBot 1.6 | 5 | 100% |
| rdt199.Warlord 0.73 | 3 | 100% |
| KiraNL.Chupacabra 0.4 | 1 | 100% |

Hadur died in 28 of 70 rounds, at a mean tick of 804. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 16 | 57% | 41 |
| cx.mini.Nimrod 0.55 | 6 | 21% | 8 |
| djc.DynaBot 0.1.1 | 3 | 11% | 6 |
| uji.YellohFellah 1.0 | 1 | 4% | 4 |
| rdt199.Warlord 0.73 | 1 | 4% | 4 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 4% | 2 |
| br2.MobyDickBot 1.6 | 0 | 0% | 3 |
| stelo.MirrorNano 1.3 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 55280 melee ticks, 17849 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 32 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16910 sent, 15313 reached their opponent, 2227 virtual hits (14.5% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1mo against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3383192. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 36 over 2 battles (18.0 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 91.1 | 51 / 70 | 1.80 | 20.3% | 10334 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1mo | 1.0 | 20.3% | 51 |
| bts.wiki.RipCurl 0.9b | 2.0 | 13.7% | 6 |
| nat.PallasHawk 1.0 | 3.0 | 13.0% | 8 |
| darkcanuck.Leon 1.01 | 4.0 | 10.9% | 3 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.1% | 2 |
| jrm.Test0 1.0 | 6.0 | 8.6% | 0 |
| cs.sheldor.Talon 1.1 | 7.0 | 7.4% | 0 |
| jp.Perpy 16.0 | 8.0 | 6.0% | 0 |
| jaybot.bots.Oddball 4.0 | 9.0 | 5.2% | 0 |
| stuff.Vlad 0.1 | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 94.0 | 27 / 35 | 5315 |
| 2 | 1 | 69.3 | 88.3 | 24 / 35 | 5019 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 24 | 92% |
| nat.PallasHawk 1.0 | 14 | 64% |
| darkcanuck.Leon 1.01 | 11 | 91% |
| brainfade.melee.Genghis 0.36 | 5 | 80% |
| jrm.Test0 1.0 | 4 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |

Hadur died in 19 of 70 rounds, at a mean tick of 715. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 8 | 42% | 21 |
| bts.wiki.RipCurl 0.9b | 4 | 21% | 18 |
| darkcanuck.Leon 1.01 | 2 | 11% | 13 |
| brainfade.melee.Genghis 0.36 | 2 | 11% | 6 |
| cs.sheldor.Talon 1.1 | 1 | 5% | 5 |
| jrm.Test0 1.0 | 1 | 5% | 3 |
| stuff.Vlad 0.1 | 1 | 5% | 1 |
| jp.Perpy 16.0 | 0 | 0% | 2 |
| jaybot.bots.Oddball 4.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 43450 melee ticks, 12575 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14285 sent, 12594 reached their opponent, 2171 virtual hits (17.2% of those reached).

