# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2939637. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 35 over 2 battles (17.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 83.6 | 12 / 40 | 2.48 | 16.6% | 4919 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.1% | 16 |
| voidious.Diamond 1.8.28 | 2.5 | 16.5% | 11 |
| hadur117.Hadur 3.27pm | 2.5 | 16.6% | 12 |
| sgp.JollyNinja 3.53 | 4.5 | 9.9% | 1 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 9.6% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 8.8% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 6.3% | 0 |
| adt.Ar2 1.0 | 7.5 | 5.4% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.0 | 4.5% | 0 |
| skm.butterfly 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.6 | 85.6 | 5 / 20 | 2366 |
| 2 | 2 | 66.5 | 81.7 | 7 / 20 | 2553 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 40% |
| voidious.Diamond 1.8.28 | 7 | 57% |
| sgp.JollyNinja 3.53 | 2 | 50% |
| lorneswork.Predator 1.0 | 1 | 100% |

Hadur died in 28 of 40 rounds, at a mean tick of 1275. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 46% | 19 |
| voidious.Diamond 1.8.28 | 9 | 32% | 12 |
| lorneswork.Predator 1.0 | 2 | 7% | 3 |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 7% | 2 |
| sgp.JollyNinja 3.53 | 2 | 7% | 2 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 2 |

Posture (Hadur's M records, 40 rounds): 30101 melee ticks, 34227 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 50 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9154 sent, 8052 reached their opponent, 1239 virtual hits (15.4% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2813054. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 83.9 | 11 / 40 | 2.45 | 17.2% | 5128 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.8% | 24 |
| hadur117.Hadur 3.27pm | 2.0 | 17.2% | 11 |
| pulsar.PulsarMax 0.8.9 | 3.0 | 11.1% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.6% | 1 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5.5 | 9.0% | 0 |
| lrem.micro.SpikeSoldier 0.4 | 5.5 | 9.1% | 0 |
| fnc.bandit.Bandit 5.2.0 | 6.5 | 7.7% | 0 |
| Noran.BitchingElk 0.054 | 7.5 | 7.2% | 1 |
| sch.Simone 0.3d | 9.0 | 5.4% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.5 | 86.7 | 7 / 20 | 2770 |
| 2 | 2 | 65.4 | 81.1 | 4 / 20 | 2358 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 29% |
| pulsar.PulsarMax 0.8.9 | 4 | 50% |
| fnc.bandit.Bandit 5.2.0 | 1 | 100% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 100% |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 100% |

Hadur died in 29 of 40 rounds, at a mean tick of 1352. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 62% | 26 |
| pulsar.PulsarMax 0.8.9 | 3 | 10% | 4 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 7% | 4 |
| sch.Simone 0.3d | 2 | 7% | 2 |
| fnc.bandit.Bandit 5.2.0 | 1 | 3% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 3% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 1 | 3% | 1 |
| Noran.BitchingElk 0.054 | 1 | 3% | 0 |

Posture (Hadur's M records, 40 rounds): 32596 melee ticks, 30765 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 47 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 11352 sent, 10310 reached their opponent, 1422 virtual hits (13.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3006971. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 88.6 | 6 / 40 | 2.03 | 17.5% | 5948 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.7% | 33 |
| hadur117.Hadur 3.27pm | 2.0 | 17.5% | 6 |
| radnor.DoctorBob 1.42 | 3.0 | 12.1% | 0 |
| vuen.Cake 2.51 | 4.0 | 11.1% | 1 |
| kawigi.nano.Lib 1.0 | 5.0 | 10.2% | 0 |
| adt.Ar1 2.1 | 6.0 | 6.9% | 0 |
| urdos.URDOS 1.3 | 7.5 | 6.1% | 0 |
| oa.weak.FlyMk1 0.1 | 8.0 | 5.6% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.0 | 4.6% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.2 | 86.1 | 2 / 20 | 2943 |
| 2 | 2 | 68.3 | 91.1 | 4 / 20 | 3005 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 34 | 12% |
| vuen.Cake 2.51 | 1 | 0% |
| radnor.DoctorBob 1.42 | 1 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 34 of 40 rounds, at a mean tick of 3207. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 91% | 35 |
| vuen.Cake 2.51 | 1 | 3% | 1 |
| kawigi.nano.Lib 1.0 | 1 | 3% | 1 |
| adt.Ar1 2.1 | 1 | 3% | 1 |
| radnor.DoctorBob 1.42 | 0 | 0% | 1 |
| urdos.URDOS 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 27486 melee ticks, 104878 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 55 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7912 sent, 6883 reached their opponent, 1230 virtual hits (17.9% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2813824. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.8 | 73.3 | 7 / 40 | 3.40 | 14.2% | 4119 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.6% | 16 |
| cb.fire.Firestarter 2.0f | 2.0 | 14.8% | 10 |
| hadur117.Hadur 3.27pm | 3.0 | 14.2% | 7 |
| justin.DemonicRage 3.4 | 4.0 | 14.0% | 4 |
| wompi.Numbat 2.1 | 5.0 | 12.3% | 3 |
| ms.Ares 0.19 | 6.5 | 8.6% | 1 |
| axeBots.HataMoto 3.09 | 6.5 | 8.2% | 1 |
| supersample.SuperBoxBot 1.0 | 8.5 | 4.1% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.0 | 3.6% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.3 | 72.2 | 3 / 20 | 2039 |
| 2 | 3 | 63.2 | 74.4 | 4 / 20 | 2080 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 30% |
| cb.fire.Firestarter 2.0f | 3 | 67% |
| wompi.Numbat 2.1 | 2 | 50% |
| justin.DemonicRage 3.4 | 1 | 100% |

Hadur died in 35 of 40 rounds, at a mean tick of 1139. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 43% | 18 |
| wompi.Numbat 2.1 | 6 | 17% | 7 |
| justin.DemonicRage 3.4 | 6 | 17% | 7 |
| cb.fire.Firestarter 2.0f | 3 | 9% | 5 |
| axeBots.HataMoto 3.09 | 2 | 6% | 2 |
| ms.Ares 0.19 | 1 | 3% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 27787 melee ticks, 26039 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 50 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9018 sent, 7917 reached their opponent, 1053 virtual hits (13.3% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2922902. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.0 | 80.0 | 3 / 40 | 2.80 | 15.5% | 4517 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.9% | 34 |
| hadur117.Hadur 3.27pm | 2.0 | 15.5% | 3 |
| jekl.StoneGhost 0.7 | 3.5 | 12.9% | 1 |
| origin.SleepSiphon 1.7b | 3.5 | 12.9% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 8.9% | 0 |
| gg.Wolverine 2.0 | 6.5 | 7.1% | 0 |
| mld.Wisdom 1.0 | 6.5 | 7.8% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.5 | 6.2% | 0 |
| DBall.NUKE 0.1 | 9.0 | 3.7% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.6 | 75.6 | 1 / 20 | 2099 |
| 2 | 2 | 66.4 | 84.4 | 2 / 20 | 2418 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 13% |

Hadur died in 37 of 40 rounds, at a mean tick of 1704. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 70% | 29 |
| origin.SleepSiphon 1.7b | 4 | 11% | 4 |
| jekl.StoneGhost 0.7 | 3 | 8% | 3 |
| mld.Wisdom 1.0 | 2 | 5% | 2 |
| gg.Wolverine 2.0 | 1 | 3% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 28665 melee ticks, 42300 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 20 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 17 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8599 sent, 7564 reached their opponent, 1125 virtual hits (14.9% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3034979. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 88.6 | 13 / 40 | 2.03 | 18.4% | 6020 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.6% | 19 |
| hadur117.Hadur 3.27pm | 2.0 | 18.4% | 13 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 13.4% | 1 |
| rtk.Tachikoma 1.0 | 3.5 | 14.1% | 4 |
| franzor.Lizt 1.3.1 | 5.0 | 10.0% | 3 |
| oog.melee.CapuletDroid 1.1 | 6.0 | 8.7% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 6.1% | 0 |
| exauge.GateKeeper 1.1.121g | 8.0 | 5.5% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.5% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.4 | 89.4 | 7 / 20 | 2823 |
| 2 | 2 | 70.0 | 87.8 | 6 / 20 | 3197 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 33% |
| rtk.Tachikoma 1.0 | 6 | 50% |
| franzor.Lizt 1.3.1 | 2 | 50% |
| rsalesc.melee.Monk 0.3.6c | 2 | 100% |

Hadur died in 27 of 40 rounds, at a mean tick of 1884. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 56% | 24 |
| rtk.Tachikoma 1.0 | 8 | 30% | 10 |
| rsalesc.melee.Monk 0.3.6c | 2 | 7% | 5 |
| oog.melee.CapuletDroid 1.1 | 1 | 4% | 1 |
| franzor.Lizt 1.3.1 | 1 | 4% | 0 |

Posture (Hadur's M records, 40 rounds): 35307 melee ticks, 40160 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 32 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10317 sent, 9269 reached their opponent, 1373 virtual hits (14.8% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3169871. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.9 | 80.0 | 9 / 40 | 2.80 | 16.0% | 4660 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.5% | 25 |
| hadur117.Hadur 3.27pm | 2.0 | 16.0% | 9 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.6% | 1 |
| shrub.Vapour v159 | 4.5 | 11.5% | 3 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.2% | 0 |
| tm.Yuugao 1.0 | 5.0 | 9.6% | 1 |
| m3thos.Eva00 1.1 | 6.5 | 7.9% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 8.0 | 6.5% | 0 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 5.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.1 | 76.1 | 3 / 20 | 2343 |
| 2 | 2 | 66.6 | 83.9 | 6 / 20 | 2317 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 16% |
| com.spp.robocode.MostlyHarmless 010 | 5 | 100% |
| shrub.Vapour v159 | 2 | 0% |
| m3thos.Eva00 1.1 | 1 | 0% |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1507. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 52% | 19 |
| Krabb.sliNk.Garm 0.9u | 6 | 19% | 6 |
| shrub.Vapour v159 | 5 | 16% | 7 |
| m3thos.Eva00 1.1 | 2 | 6% | 2 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 3% | 2 |
| tm.Yuugao 1.0 | 1 | 3% | 2 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 26310 melee ticks, 40234 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 42 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8858 sent, 7754 reached their opponent, 1137 virtual hits (14.7% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3160794. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.1 | 74.7 | 7 / 40 | 3.28 | 15.4% | 4671 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.2% | 23 |
| positive.Portia 1.26e | 2.5 | 14.9% | 8 |
| hadur117.Hadur 3.27pm | 2.5 | 15.4% | 7 |
| kc.micro.Figment 1.0 | 4.0 | 13.3% | 2 |
| yagami.Tidus 0.11 | 5.0 | 10.5% | 0 |
| mc2.enemy.Original 0.9 | 6.0 | 8.4% | 0 |
| dft.Calliope 5.6 | 7.0 | 7.0% | 0 |
| step.nanoPri 1.0 | 8.0 | 5.9% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.4% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.1 | 75.0 | 2 / 20 | 2366 |
| 2 | 2 | 65.2 | 74.4 | 5 / 20 | 2305 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 25% |
| positive.Portia 1.26e | 8 | 50% |
| kc.micro.Figment 1.0 | 2 | 50% |

Hadur died in 33 of 40 rounds, at a mean tick of 1078. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 30% | 13 |
| positive.Portia 1.26e | 9 | 27% | 11 |
| kc.micro.Figment 1.0 | 8 | 24% | 10 |
| mc2.enemy.Original 0.9 | 4 | 12% | 4 |
| yagami.Tidus 0.11 | 2 | 6% | 2 |

Posture (Hadur's M records, 40 rounds): 30324 melee ticks, 18223 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 55 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9373 sent, 8373 reached their opponent, 1201 virtual hits (14.3% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3065307. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 89.4 | 15 / 40 | 1.95 | 18.2% | 5698 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.4% | 26 |
| hadur117.Hadur 3.27pm | 2.0 | 18.2% | 15 |
| ejb.Polaris 1.0.1 | 3.5 | 10.8% | 0 |
| DTF.Kludgy 1.2b | 4.0 | 11.4% | 0 |
| ne.Chimera 1.2 | 4.5 | 10.3% | 0 |
| tvv.micro.Antares 1.1.1 | 6.5 | 8.2% | 0 |
| vStar.RAFzilla 2.15 | 6.5 | 8.3% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.4% | 0 |
| sam.Samspin 1.0 | 9.0 | 4.0% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.6 | 90.0 | 7 / 20 | 2657 |
| 2 | 2 | 68.9 | 88.9 | 8 / 20 | 3041 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 28 | 36% |
| DTF.Kludgy 1.2b | 3 | 100% |
| ejb.Polaris 1.0.1 | 1 | 100% |
| kurios.DOSexe .9b | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 2057. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 77% | 30 |
| ejb.Polaris 1.0.1 | 3 | 12% | 4 |
| ne.Chimera 1.2 | 1 | 4% | 1 |
| vStar.RAFzilla 2.15 | 1 | 4% | 1 |
| DTF.Kludgy 1.2b | 0 | 0% | 3 |
| kurios.DOSexe .9b | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 28706 melee ticks, 66931 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 63 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9185 sent, 8185 reached their opponent, 1262 virtual hits (15.4% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3043790. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 18 over 2 battles (9.0 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.5 | 76.4 | 11 / 40 | 3.13 | 15.2% | 4065 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.5% | 17 |
| hadur117.Hadur 3.27pm | 2.5 | 15.2% | 11 |
| rz.Aleph 0.34 | 2.5 | 15.0% | 6 |
| cx.mini.Nimrod 0.55 | 4.0 | 11.2% | 3 |
| djc.DynaBot 0.1.1 | 5.5 | 9.8% | 2 |
| br2.MobyDickBot 1.6 | 5.5 | 8.3% | 1 |
| rdt199.Warlord 0.73 | 7.5 | 6.8% | 1 |
| uji.YellohFellah 1.0 | 8.0 | 7.1% | 0 |
| KiraNL.Chupacabra 0.4 | 8.5 | 5.3% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.3 | 73.9 | 7 / 20 | 2172 |
| 2 | 3 | 63.7 | 78.9 | 4 / 20 | 1893 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 50% |
| rz.Aleph 0.34 | 7 | 57% |
| cx.mini.Nimrod 0.55 | 2 | 100% |
| djc.DynaBot 0.1.1 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1097. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 43% | 17 |
| rz.Aleph 0.34 | 7 | 23% | 10 |
| cx.mini.Nimrod 0.55 | 4 | 13% | 5 |
| djc.DynaBot 0.1.1 | 2 | 7% | 4 |
| rdt199.Warlord 0.73 | 1 | 3% | 2 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 1 |
| uji.YellohFellah 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 29543 melee ticks, 19542 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 33 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9839 sent, 8751 reached their opponent, 1083 virtual hits (12.4% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3053411. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 86.4 | 16 / 40 | 2.23 | 17.9% | 4697 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pm | 1.0 | 17.9% | 16 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 16.9% | 19 |
| darkcanuck.Leon 1.01 | 3.0 | 12.5% | 2 |
| bts.wiki.RipCurl 0.9b | 4.0 | 11.6% | 2 |
| nat.PallasHawk 1.0 | 5.0 | 9.3% | 1 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.5% | 0 |
| jrm.Test0 1.0 | 7.0 | 7.7% | 0 |
| stuff.Vlad 0.1 | 8.0 | 5.7% | 0 |
| jp.Perpy 16.0 | 9.0 | 5.1% | 0 |
| cs.sheldor.Talon 1.1 | 10.0 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 91.1 | 8 / 20 | 2531 |
| 2 | 1 | 65.8 | 81.7 | 8 / 20 | 2166 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 17% |
| darkcanuck.Leon 1.01 | 10 | 90% |
| nat.PallasHawk 1.0 | 2 | 100% |
| bts.wiki.RipCurl 0.9b | 2 | 100% |

Hadur died in 24 of 40 rounds, at a mean tick of 1588. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 67% | 20 |
| darkcanuck.Leon 1.01 | 2 | 8% | 12 |
| bts.wiki.RipCurl 0.9b | 2 | 8% | 3 |
| nat.PallasHawk 1.0 | 2 | 8% | 3 |
| brainfade.melee.Genghis 0.36 | 1 | 4% | 1 |
| jrm.Test0 1.0 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 26446 melee ticks, 30312 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 39 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8680 sent, 7592 reached their opponent, 1050 virtual hits (13.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27pm against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3027251. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 58 over 2 battles (29.0 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.7 | 74.4 | 8 / 40 | 3.30 | 14.4% | 4047 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 16.1% | 18 |
| ags.Glacier 0.2.11 | 1.5 | 15.7% | 4 |
| hadur117.Hadur 3.27pm | 3.5 | 14.4% | 8 |
| mn.Combat 3.25.0 | 3.5 | 14.0% | 8 |
| shinh.Entangled 0.3 | 5.5 | 10.2% | 2 |
| gh.micro.Gruweltje 0.7 | 5.5 | 9.9% | 0 |
| apc.Colossus2 0.17 | 7.5 | 7.0% | 0 |
| stelo.Wang 1.0 | 7.5 | 5.8% | 0 |
| maribo.FollowFire 1 | 9.0 | 4.0% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.0 | 78.3 | 5 / 20 | 2072 |
| 2 | 4 | 61.4 | 70.6 | 3 / 20 | 1975 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 25% |
| mn.Combat 3.25.0 | 5 | 80% |
| ags.Glacier 0.2.11 | 4 | 50% |

Hadur died in 32 of 40 rounds, at a mean tick of 821. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 34% | 13 |
| ags.Glacier 0.2.11 | 10 | 31% | 12 |
| mn.Combat 3.25.0 | 5 | 16% | 9 |
| shinh.Entangled 0.3 | 2 | 6% | 2 |
| apc.Colossus2 0.17 | 2 | 6% | 2 |
| gh.micro.Gruweltje 0.7 | 2 | 6% | 2 |

Posture (Hadur's M records, 40 rounds): 26949 melee ticks, 12511 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 63 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7910 sent, 6886 reached their opponent, 913 virtual hits (13.3% of those reached).

