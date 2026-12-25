# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2942154. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 68 over 2 battles (34.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 90.3 | 44 / 70 | 1.87 | 20.0% | 12752 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.0 | 20.0% | 44 |
| voidious.Diamond 1.8.28 | 2.0 | 18.0% | 22 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 10.7% | 0 |
| sgp.JollyNinja 3.53 | 4.0 | 10.8% | 3 |
| lorneswork.Predator 1.0 | 4.0 | 10.4% | 0 |
| mz.MicroGodMelee 1 | 6.0 | 9.2% | 1 |
| adt.Ar2 1.0 | 7.0 | 8.1% | 0 |
| skm.butterfly 1.0 | 8.5 | 4.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.5 | 5.7% | 1 |
| mym.EdgeStalker 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 93.3 | 22 / 35 | 6934 |
| 2 | 1 | 69.6 | 87.3 | 22 / 35 | 5818 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 44 | 70% |
| sgp.JollyNinja 3.53 | 5 | 80% |
| lorneswork.Predator 1.0 | 4 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 100% |
| mz.MicroGodMelee 1 | 2 | 100% |
| adt.Ar2 1.0 | 1 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 0% |

Hadur died in 28 of 70 rounds, at a mean tick of 1344. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 16 | 57% | 46 |
| sgp.JollyNinja 3.53 | 4 | 14% | 7 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 11% | 5 |
| adt.Ar2 1.0 | 3 | 11% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 4% | 1 |
| lorneswork.Predator 1.0 | 0 | 0% | 5 |
| mz.MicroGodMelee 1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 46640 melee ticks, 96281 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 56 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14459 sent, 12746 reached their opponent, 2536 virtual hits (19.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3728925. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 92.1 | 50 / 70 | 1.71 | 21.3% | 12788 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.0 | 21.3% | 50 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 14.3% | 5 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 12.4% | 8 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.4% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 10.1% | 4 |
| Noran.BitchingElk 0.054 | 6.0 | 8.2% | 2 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.8% | 0 |
| sch.Simone 0.3d | 8.0 | 7.0% | 0 |
| stelo.PatternRobot 1.0 | 9.0 | 4.3% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 95.6 | 28 / 35 | 6828 |
| 2 | 1 | 70.4 | 88.6 | 22 / 35 | 5960 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 24 | 96% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 11 | 64% |
| com.cohesiva.robocode.ManOwaR 1.0 | 8 | 63% |
| lrem.micro.SpikeSoldier 0.4 | 7 | 100% |
| Noran.BitchingElk 0.054 | 6 | 83% |
| sch.Simone 0.3d | 3 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 894. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 6 | 30% | 17 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4 | 20% | 15 |
| pulsar.PulsarMax 0.8.9 | 3 | 15% | 20 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 15% | 7 |
| sch.Simone 0.3d | 3 | 15% | 4 |
| Noran.BitchingElk 0.054 | 1 | 5% | 5 |
| fnc.bandit.Bandit 5.2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 59544 melee ticks, 18280 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 47 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19625 sent, 18062 reached their opponent, 3069 virtual hits (17.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3394998. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 43 over 2 battles (21.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 95.9 | 64 / 70 | 1.37 | 22.7% | 15385 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.0 | 22.7% | 64 |
| radnor.DoctorBob 1.42 | 2.0 | 14.4% | 3 |
| vuen.Cake 2.51 | 3.0 | 13.0% | 1 |
| kawigi.nano.Lib 1.0 | 4.0 | 11.1% | 1 |
| adt.Ar1 2.1 | 5.5 | 8.0% | 0 |
| urdos.URDOS 1.3 | 5.5 | 8.0% | 1 |
| oa.weak.FlyMk1 0.1 | 7.0 | 7.2% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.0 | 4.8% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 98.7 | 34 / 35 | 7935 |
| 2 | 1 | 72.4 | 93.0 | 30 / 35 | 7450 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 32 | 100% |
| radnor.DoctorBob 1.42 | 25 | 100% |
| kawigi.nano.Lib 1.0 | 2 | 100% |
| urdos.URDOS 1.3 | 2 | 50% |
| oa.weak.FlyMk1 0.1 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |
| adt.Ar1 2.1 | 1 | 100% |

Hadur died in 6 of 70 rounds, at a mean tick of 439. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 2 | 33% | 20 |
| urdos.URDOS 1.3 | 2 | 33% | 5 |
| vuen.Cake 2.51 | 1 | 17% | 30 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 17% | 2 |
| kawigi.nano.Lib 1.0 | 0 | 0% | 6 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 5 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |
| adt.Ar1 2.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 41162 melee ticks, 13765 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 45 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 12298 sent, 10672 reached their opponent, 3232 virtual hits (30.3% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2931235. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 57 over 2 battles (28.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 90.6 | 30 / 70 | 1.84 | 20.0% | 13403 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.5 | 20.0% | 30 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 20.9% | 35 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.4% | 2 |
| TNT.TNT 0.99.1 | 4.0 | 11.1% | 3 |
| josago.Jorgito 0.16 | 5.0 | 8.9% | 1 |
| tj.zombie1n 1.0.1 | 6.5 | 6.3% | 0 |
| css.Delitioner 0.11 | 6.5 | 7.1% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.0% | 0 |
| sp.Nanos.Ember 1.1 | 9.0 | 3.9% | 0 |
| spin.Bugstard 0.012b | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 91.7 | 19 / 35 | 6968 |
| 2 | 2 | 70.3 | 89.5 | 11 / 35 | 6435 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 45 | 47% |
| apc.LeeroyJenkins2 1.0 | 7 | 86% |
| TNT.TNT 0.99.1 | 4 | 50% |

Hadur died in 41 of 70 rounds, at a mean tick of 2607. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 61% | 47 |
| apc.LeeroyJenkins2 1.0 | 8 | 20% | 13 |
| TNT.TNT 0.99.1 | 4 | 10% | 5 |
| josago.Jorgito 0.16 | 2 | 5% | 2 |
| tj.zombie1n 1.0.1 | 1 | 2% | 1 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |
| css.Delitioner 0.11 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 63784 melee ticks, 125454 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 88 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19122 sent, 17498 reached their opponent, 2717 virtual hits (15.5% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3942557. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 31 over 2 battles (15.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 83.5 | 26 / 70 | 2.49 | 17.9% | 10533 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.5 | 17.2% | 26 |
| hadur117.Hadur 3.27.1kp | 1.5 | 17.9% | 26 |
| justin.DemonicRage 3.4 | 3.0 | 16.1% | 14 |
| wompi.Numbat 2.1 | 4.0 | 12.3% | 2 |
| axeBots.HataMoto 3.09 | 5.5 | 8.9% | 2 |
| ms.Ares 0.19 | 5.5 | 9.0% | 0 |
| supersample.SuperBoxBot 1.0 | 7.0 | 5.2% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 4.2% | 0 |
| GarmBox.Oranges 1.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.4 | 81.0 | 10 / 35 | 5266 |
| 2 | 1 | 68.9 | 86.0 | 16 / 35 | 5267 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 16 | 88% |
| cb.fire.Firestarter 2.0f | 14 | 43% |
| wompi.Numbat 2.1 | 6 | 83% |
| axeBots.HataMoto 3.09 | 2 | 50% |

Hadur died in 44 of 70 rounds, at a mean tick of 1068. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 20 | 45% | 29 |
| justin.DemonicRage 3.4 | 12 | 27% | 25 |
| wompi.Numbat 2.1 | 7 | 16% | 9 |
| ms.Ares 0.19 | 3 | 7% | 3 |
| axeBots.HataMoto 3.09 | 2 | 5% | 3 |
| Queens_teamrobot.UltraRazor 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 54926 melee ticks, 26804 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 42 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15897 sent, 14158 reached their opponent, 2455 virtual hits (17.3% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2818642. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 69 over 2 battles (34.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 94.6 | 60 / 70 | 1.49 | 22.6% | 13919 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.0 | 22.6% | 60 |
| origin.SleepSiphon 1.7b | 2.5 | 13.0% | 5 |
| jekl.StoneGhost 0.7 | 2.5 | 13.4% | 3 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.6% | 2 |
| mld.Wisdom 1.0 | 5.0 | 10.6% | 0 |
| gg.Wolverine 2.0 | 6.0 | 8.2% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.5 | 6.4% | 0 |
| DBall.NUKE 0.1 | 8.0 | 5.6% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 6.2% | 0 |
| sample.Fire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 95.9 | 32 / 35 | 7250 |
| 2 | 1 | 72.8 | 93.3 | 28 / 35 | 6669 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| origin.SleepSiphon 1.7b | 30 | 93% |
| jekl.StoneGhost 0.7 | 24 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 5 | 80% |
| gg.Wolverine 2.0 | 3 | 100% |
| mld.Wisdom 1.0 | 1 | 100% |

Hadur died in 10 of 70 rounds, at a mean tick of 674. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 4 | 40% | 22 |
| jekl.StoneGhost 0.7 | 1 | 10% | 19 |
| mld.Wisdom 1.0 | 1 | 10% | 9 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 10% | 8 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 10% | 5 |
| spinnercat.Omen 1.0 | 1 | 10% | 3 |
| DBall.NUKE 0.1 | 1 | 10% | 1 |
| gg.Wolverine 2.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 70 rounds): 47405 melee ticks, 17597 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 41 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14302 sent, 12696 reached their opponent, 3006 virtual hits (23.7% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3250166. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 36 over 2 battles (18.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.0 | 97.0 | 54 / 70 | 1.27 | 23.2% | 15960 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.0 | 23.2% | 54 |
| rtk.Tachikoma 1.0 | 2.5 | 16.3% | 8 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.2% | 7 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.5% | 0 |
| franzor.Lizt 1.3.1 | 5.0 | 9.7% | 2 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.5% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.5% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.2% | 0 |
| sample.Target 1.0 | 9.0 | 2.5% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 97.5 | 28 / 35 | 7966 |
| 2 | 1 | 74.9 | 96.5 | 26 / 35 | 7994 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 37 | 84% |
| rsalesc.melee.Monk 0.3.6c | 19 | 68% |
| oog.melee.CapuletDroid 1.1 | 6 | 100% |
| franzor.Lizt 1.3.1 | 5 | 80% |

Hadur died in 17 of 70 rounds, at a mean tick of 1636. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 8 | 47% | 23 |
| rtk.Tachikoma 1.0 | 7 | 41% | 32 |
| franzor.Lizt 1.3.1 | 1 | 6% | 3 |
| oog.melee.CapuletDroid 1.1 | 0 | 0% | 9 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 2 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 58693 melee ticks, 49253 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17280 sent, 15729 reached their opponent, 3336 virtual hits (21.2% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3472525. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 45 over 2 battles (22.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 93.2 | 54 / 70 | 1.61 | 21.3% | 12264 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.0 | 21.3% | 54 |
| tm.Yuugao 1.0 | 2.5 | 13.4% | 4 |
| Krabb.sliNk.Garm 0.9u | 3.0 | 11.9% | 7 |
| shrub.Vapour v159 | 3.5 | 11.7% | 4 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 9.1% | 1 |
| m3thos.Eva00 1.1 | 5.5 | 8.9% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 7.2% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.4% | 0 |
| SHAM.WOW 1.4 | 9.0 | 5.3% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 90.2 | 23 / 35 | 5872 |
| 2 | 1 | 72.7 | 96.2 | 31 / 35 | 6392 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 17 | 100% |
| tm.Yuugao 1.0 | 15 | 93% |
| Krabb.sliNk.Garm 0.9u | 12 | 58% |
| com.spp.robocode.MostlyHarmless 010 | 9 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 3 | 100% |
| qualidafial.MajorDick 1.0.1 | 2 | 100% |
| m3thos.Eva00 1.1 | 2 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 839. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| Krabb.sliNk.Garm 0.9u | 7 | 44% | 13 |
| com.spp.robocode.MostlyHarmless 010 | 3 | 19% | 9 |
| shrub.Vapour v159 | 2 | 13% | 17 |
| tm.Yuugao 1.0 | 2 | 13% | 16 |
| m3thos.Eva00 1.1 | 1 | 6% | 6 |
| SHAM.WOW 1.4 | 1 | 6% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 4 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 48216 melee ticks, 14234 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 39 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15545 sent, 13932 reached their opponent, 2743 virtual hits (19.7% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2563626. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 74 over 2 battles (37.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 85.7 | 36 / 70 | 2.29 | 18.7% | 10273 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.5 | 18.7% | 36 |
| positive.Portia 1.26e | 1.5 | 16.4% | 21 |
| kc.micro.Figment 1.0 | 3.0 | 13.7% | 6 |
| yagami.Tidus 0.11 | 4.0 | 11.4% | 0 |
| pedersen.Grishnakh 1.0 | 5.5 | 9.3% | 5 |
| mc2.enemy.Original 0.9 | 5.5 | 8.9% | 1 |
| dft.Calliope 5.6 | 7.0 | 7.3% | 1 |
| step.nanoPri 1.0 | 8.0 | 5.3% | 0 |
| rdm.Dueler 0.4x | 9.0 | 4.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 89.2 | 20 / 35 | 5471 |
| 2 | 2 | 67.7 | 82.2 | 16 / 35 | 4802 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 22 | 64% |
| kc.micro.Figment 1.0 | 10 | 90% |
| pedersen.Grishnakh 1.0 | 6 | 50% |
| yagami.Tidus 0.11 | 6 | 100% |
| mc2.enemy.Original 0.9 | 4 | 100% |
| dft.Calliope 5.6 | 1 | 0% |

Hadur died in 34 of 70 rounds, at a mean tick of 875. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 11 | 32% | 28 |
| kc.micro.Figment 1.0 | 8 | 24% | 14 |
| yagami.Tidus 0.11 | 7 | 21% | 10 |
| pedersen.Grishnakh 1.0 | 4 | 12% | 6 |
| dft.Calliope 5.6 | 2 | 6% | 3 |
| mc2.enemy.Original 0.9 | 1 | 3% | 7 |
| rdm.Dueler 0.4x | 1 | 3% | 1 |
| step.nanoPri 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 50717 melee ticks, 26489 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 66 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15968 sent, 14419 reached their opponent, 2308 virtual hits (16.0% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2967995. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 64 over 2 battles (32.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 98.4 | 63 / 70 | 1.14 | 22.7% | 13886 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.0 | 22.7% | 63 |
| DTF.Kludgy 1.2b | 2.0 | 13.9% | 5 |
| ne.Chimera 1.2 | 3.5 | 12.0% | 0 |
| ejb.Polaris 1.0.1 | 3.5 | 11.6% | 1 |
| vStar.RAFzilla 2.15 | 5.0 | 11.0% | 1 |
| tvv.micro.Antares 1.1.1 | 6.0 | 8.9% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.0 | 5.2% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.3% | 0 |
| kurios.DOSexe .9b | 8.5 | 4.7% | 0 |
| donjezza.Muncho 1.0 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 98.1 | 31 / 35 | 7091 |
| 2 | 1 | 73.3 | 98.7 | 32 / 35 | 6795 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 26 | 85% |
| ejb.Polaris 1.0.1 | 15 | 100% |
| ne.Chimera 1.2 | 12 | 100% |
| vStar.RAFzilla 2.15 | 10 | 100% |
| tvv.micro.Antares 1.1.1 | 2 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |

Hadur died in 7 of 70 rounds, at a mean tick of 1222. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 7 | 100% | 27 |
| ne.Chimera 1.2 | 0 | 0% | 11 |
| vStar.RAFzilla 2.15 | 0 | 0% | 11 |
| ejb.Polaris 1.0.1 | 0 | 0% | 10 |
| sam.Samspin 1.0 | 0 | 0% | 3 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 3 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |
| kurios.DOSexe .9b | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 49837 melee ticks, 21268 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 57 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15470 sent, 13826 reached their opponent, 2587 virtual hits (18.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3369898. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 81.7 | 30 / 70 | 2.64 | 17.8% | 10145 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.0 | 17.8% | 30 |
| rz.Aleph 0.34 | 2.0 | 15.5% | 17 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.7% | 4 |
| rdt199.Warlord 0.73 | 4.5 | 10.1% | 10 |
| djc.DynaBot 0.1.1 | 4.5 | 10.8% | 4 |
| KiraNL.Chupacabra 0.4 | 7.0 | 7.6% | 1 |
| uji.YellohFellah 1.0 | 7.0 | 7.6% | 2 |
| br2.MobyDickBot 1.6 | 7.0 | 7.4% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.8% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.6 | 79.7 | 12 / 35 | 5280 |
| 2 | 1 | 67.4 | 83.8 | 18 / 35 | 4865 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 18 | 78% |
| djc.DynaBot 0.1.1 | 6 | 67% |
| cx.mini.Nimrod 0.55 | 5 | 80% |
| rdt199.Warlord 0.73 | 5 | 40% |
| br2.MobyDickBot 1.6 | 3 | 67% |
| uji.YellohFellah 1.0 | 3 | 100% |
| KiraNL.Chupacabra 0.4 | 1 | 100% |

Hadur died in 40 of 70 rounds, at a mean tick of 842. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 11 | 28% | 28 |
| cx.mini.Nimrod 0.55 | 8 | 20% | 11 |
| rdt199.Warlord 0.73 | 8 | 20% | 11 |
| djc.DynaBot 0.1.1 | 7 | 18% | 10 |
| KiraNL.Chupacabra 0.4 | 3 | 8% | 3 |
| br2.MobyDickBot 1.6 | 2 | 5% | 2 |
| uji.YellohFellah 1.0 | 1 | 3% | 4 |
| jeremyreeder.Vincent 2011.12.09 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 50853 melee ticks, 17646 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 30 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16238 sent, 14619 reached their opponent, 2230 virtual hits (15.3% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1kp against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3738422. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.6 | 46 / 70 | 2.03 | 19.4% | 9705 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kp | 1.0 | 19.4% | 46 |
| nat.PallasHawk 1.0 | 2.5 | 13.3% | 8 |
| bts.wiki.RipCurl 0.9b | 3.0 | 13.0% | 6 |
| darkcanuck.Leon 1.01 | 3.5 | 12.0% | 6 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.0% | 2 |
| jrm.Test0 1.0 | 6.0 | 8.3% | 1 |
| cs.sheldor.Talon 1.1 | 7.5 | 7.4% | 1 |
| jp.Perpy 16.0 | 8.0 | 6.7% | 0 |
| jaybot.bots.Oddball 4.0 | 9.0 | 5.1% | 0 |
| stuff.Vlad 0.1 | 9.5 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 88.9 | 22 / 35 | 4853 |
| 2 | 1 | 69.3 | 88.3 | 24 / 35 | 4852 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 15 | 87% |
| darkcanuck.Leon 1.01 | 14 | 79% |
| nat.PallasHawk 1.0 | 9 | 89% |
| brainfade.melee.Genghis 0.36 | 6 | 83% |
| jaybot.bots.Oddball 4.0 | 4 | 100% |
| jrm.Test0 1.0 | 3 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 0% |
| stuff.Vlad 0.1 | 1 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 24 of 70 rounds, at a mean tick of 630. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.Leon 1.01 | 5 | 21% | 19 |
| bts.wiki.RipCurl 0.9b | 5 | 21% | 14 |
| nat.PallasHawk 1.0 | 3 | 13% | 17 |
| brainfade.melee.Genghis 0.36 | 3 | 13% | 7 |
| cs.sheldor.Talon 1.1 | 3 | 13% | 3 |
| jrm.Test0 1.0 | 2 | 8% | 3 |
| jp.Perpy 16.0 | 2 | 8% | 2 |
| jaybot.bots.Oddball 4.0 | 1 | 4% | 5 |

Posture (Hadur's M records, 70 rounds): 44409 melee ticks, 13269 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 39 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14439 sent, 12832 reached their opponent, 2369 virtual hits (18.5% of those reached).

