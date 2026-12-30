# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3439547. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 86.7 | 8 / 40 | 2.20 | 17.5% | 5696 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.8% | 25 |
| hadur117.Hadur 3.27pe | 2.0 | 17.5% | 8 |
| voidious.Diamond 1.8.28 | 3.0 | 14.6% | 7 |
| sgp.JollyNinja 3.53 | 4.0 | 10.0% | 1 |
| lorneswork.Predator 1.0 | 5.5 | 9.1% | 0 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5.5 | 9.4% | 0 |
| mz.MicroGodMelee 1 | 7.0 | 6.7% | 0 |
| adt.Ar2 1.0 | 8.0 | 5.8% | 0 |
| skm.butterfly 1.0 | 9.5 | 3.4% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.5 | 83.9 | 3 / 20 | 2770 |
| 2 | 2 | 68.8 | 89.4 | 5 / 20 | 2926 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 24% |
| voidious.Diamond 1.8.28 | 5 | 40% |
| sgp.JollyNinja 3.53 | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 2370. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 69% | 27 |
| voidious.Diamond 1.8.28 | 6 | 19% | 8 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 9% | 3 |
| sgp.JollyNinja 3.53 | 1 | 3% | 2 |

Posture (Hadur's M records, 40 rounds): 30004 melee ticks, 72487 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8876 sent, 7769 reached their opponent, 1219 virtual hits (15.7% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3122266. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 38 over 2 battles (19.0 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 84.2 | 13 / 40 | 2.43 | 17.8% | 5447 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.3% | 23 |
| hadur117.Hadur 3.27pe | 2.0 | 17.8% | 13 |
| pulsar.PulsarMax 0.8.9 | 3.0 | 12.3% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 9.7% | 0 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5.5 | 8.5% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6.5 | 8.5% | 0 |
| Noran.BitchingElk 0.054 | 7.0 | 7.5% | 1 |
| fnc.bandit.Bandit 5.2.0 | 7.5 | 6.7% | 0 |
| sch.Simone 0.3d | 8.5 | 6.1% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.5 | 82.8 | 6 / 20 | 2696 |
| 2 | 2 | 68.2 | 85.6 | 7 / 20 | 2751 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 29% |
| pulsar.PulsarMax 0.8.9 | 7 | 71% |
| sch.Simone 0.3d | 1 | 100% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 100% |

Hadur died in 27 of 40 rounds, at a mean tick of 1584. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 74% | 26 |
| pulsar.PulsarMax 0.8.9 | 3 | 11% | 6 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 11% | 3 |
| fnc.bandit.Bandit 5.2.0 | 1 | 4% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 0 | 0% | 2 |
| sch.Simone 0.3d | 0 | 0% | 1 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 31052 melee ticks, 38712 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 47 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10871 sent, 9867 reached their opponent, 1348 virtual hits (13.7% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=4213893. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 83.6 | 9 / 40 | 2.48 | 16.8% | 5686 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.6% | 29 |
| hadur117.Hadur 3.27pe | 2.0 | 16.8% | 9 |
| radnor.DoctorBob 1.42 | 3.0 | 12.1% | 1 |
| vuen.Cake 2.51 | 4.5 | 10.3% | 1 |
| kawigi.nano.Lib 1.0 | 4.5 | 10.4% | 0 |
| oa.weak.FlyMk1 0.1 | 6.5 | 7.3% | 0 |
| urdos.URDOS 1.3 | 7.0 | 6.7% | 0 |
| adt.Ar1 2.1 | 7.5 | 6.9% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.0 | 4.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.6 | 80.6 | 3 / 20 | 2782 |
| 2 | 2 | 67.6 | 86.7 | 6 / 20 | 2904 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 19% |
| radnor.DoctorBob 1.42 | 3 | 67% |
| vuen.Cake 2.51 | 2 | 50% |
| kawigi.nano.Lib 1.0 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 2544. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 71% | 27 |
| radnor.DoctorBob 1.42 | 5 | 16% | 7 |
| kawigi.nano.Lib 1.0 | 2 | 6% | 3 |
| vuen.Cake 2.51 | 1 | 3% | 2 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 23731 melee ticks, 78270 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 47 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7337 sent, 6303 reached their opponent, 1172 virtual hits (18.6% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3113016. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 61.9 | 71.1 | 5 / 40 | 3.60 | 13.8% | 4048 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.5 | 15.9% | 12 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 16.8% | 14 |
| justin.DemonicRage 3.4 | 3.5 | 14.3% | 7 |
| hadur117.Hadur 3.27pe | 3.5 | 13.8% | 5 |
| wompi.Numbat 2.1 | 5.0 | 11.8% | 1 |
| ms.Ares 0.19 | 6.5 | 7.7% | 0 |
| axeBots.HataMoto 3.09 | 6.5 | 8.6% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 4.3% | 0 |
| supersample.SuperBoxBot 1.0 | 9.0 | 3.5% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 62.8 | 76.7 | 2 / 20 | 1885 |
| 2 | 3 | 61.0 | 65.6 | 3 / 20 | 2163 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 4 | 0% |
| justin.DemonicRage 3.4 | 4 | 50% |
| cb.fire.Firestarter 2.0f | 4 | 25% |
| wompi.Numbat 2.1 | 2 | 100% |
| axeBots.HataMoto 3.09 | 1 | 0% |

Hadur died in 35 of 40 rounds, at a mean tick of 771. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 29% | 10 |
| justin.DemonicRage 3.4 | 8 | 23% | 10 |
| cb.fire.Firestarter 2.0f | 7 | 20% | 8 |
| wompi.Numbat 2.1 | 6 | 17% | 8 |
| axeBots.HataMoto 3.09 | 2 | 6% | 2 |
| supersample.SuperBoxBot 1.0 | 1 | 3% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 28146 melee ticks, 5904 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 33 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8749 sent, 7690 reached their opponent, 1041 virtual hits (13.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3432290. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 85.0 | 10 / 40 | 2.35 | 16.5% | 4238 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.5% | 24 |
| hadur117.Hadur 3.27pe | 2.0 | 16.5% | 10 |
| jekl.StoneGhost 0.7 | 3.0 | 13.0% | 2 |
| origin.SleepSiphon 1.7b | 4.0 | 11.8% | 4 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.0 | 10.2% | 0 |
| mld.Wisdom 1.0 | 6.0 | 8.6% | 0 |
| gg.Wolverine 2.0 | 7.0 | 6.4% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.0 | 5.4% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 3.8% | 0 |
| DBall.NUKE 0.1 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 84.4 | 5 / 20 | 2108 |
| 2 | 2 | 66.5 | 85.6 | 5 / 20 | 2130 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 32% |
| jekl.StoneGhost 0.7 | 3 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1210. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 60% | 25 |
| jekl.StoneGhost 0.7 | 5 | 17% | 8 |
| origin.SleepSiphon 1.7b | 5 | 17% | 5 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 7% | 2 |

Posture (Hadur's M records, 40 rounds): 28886 melee ticks, 34636 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 25 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8799 sent, 7732 reached their opponent, 1191 virtual hits (15.4% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3710671. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 63 over 2 battles (31.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 81.7 | 7 / 40 | 2.65 | 16.7% | 5713 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.2% | 29 |
| hadur117.Hadur 3.27pe | 2.0 | 16.7% | 7 |
| rtk.Tachikoma 1.0 | 3.5 | 12.2% | 1 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 13.4% | 2 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 10.5% | 0 |
| franzor.Lizt 1.3.1 | 6.0 | 9.0% | 2 |
| exauge.GateKeeper 1.1.121g | 7.5 | 6.2% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.5% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.7% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 79.4 | 3 / 20 | 2642 |
| 2 | 2 | 68.9 | 83.9 | 4 / 20 | 3071 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 17% |
| rsalesc.melee.Monk 0.3.6c | 3 | 67% |
| rtk.Tachikoma 1.0 | 2 | 100% |
| franzor.Lizt 1.3.1 | 2 | 0% |

Hadur died in 34 of 40 rounds, at a mean tick of 2026. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 59% | 23 |
| rsalesc.melee.Monk 0.3.6c | 5 | 15% | 6 |
| rtk.Tachikoma 1.0 | 3 | 9% | 6 |
| oog.melee.CapuletDroid 1.1 | 2 | 6% | 4 |
| franzor.Lizt 1.3.1 | 2 | 6% | 0 |
| lrem.micro.MoggFanatic 0.2 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 35774 melee ticks, 45601 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 43 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10551 sent, 9489 reached their opponent, 1502 virtual hits (15.8% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3064755. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 85.3 | 10 / 40 | 2.33 | 17.0% | 5023 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 24 |
| hadur117.Hadur 3.27pe | 2.0 | 17.0% | 10 |
| Krabb.sliNk.Garm 0.9u | 3.5 | 12.0% | 3 |
| tm.Yuugao 1.0 | 3.5 | 11.5% | 0 |
| shrub.Vapour v159 | 5.0 | 10.6% | 2 |
| m3thos.Eva00 1.1 | 6.0 | 7.8% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 7.0 | 6.4% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 8.0 | 6.1% | 0 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 5.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.8 | 83.9 | 5 / 20 | 2307 |
| 2 | 2 | 67.5 | 86.7 | 5 / 20 | 2716 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 24% |
| Krabb.sliNk.Garm 0.9u | 4 | 50% |
| tm.Yuugao 1.0 | 2 | 100% |
| shrub.Vapour v159 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1366. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 63% | 24 |
| Krabb.sliNk.Garm 0.9u | 7 | 23% | 8 |
| shrub.Vapour v159 | 1 | 3% | 3 |
| tm.Yuugao 1.0 | 1 | 3% | 3 |
| m3thos.Eva00 1.1 | 1 | 3% | 1 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 29931 melee ticks, 36807 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9575 sent, 8505 reached their opponent, 1272 virtual hits (15.0% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3055005. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 19 over 2 battles (9.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 85.3 | 13 / 40 | 2.33 | 17.2% | 4612 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.2% | 23 |
| hadur117.Hadur 3.27pe | 2.0 | 17.2% | 13 |
| kc.micro.Figment 1.0 | 3.0 | 13.4% | 2 |
| positive.Portia 1.26e | 4.0 | 13.1% | 2 |
| yagami.Tidus 0.11 | 5.0 | 9.7% | 0 |
| mc2.enemy.Original 0.9 | 6.0 | 9.1% | 0 |
| dft.Calliope 5.6 | 7.0 | 7.5% | 0 |
| step.nanoPri 1.0 | 8.0 | 5.1% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.3% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.2 | 82.2 | 6 / 20 | 2298 |
| 2 | 2 | 68.9 | 88.3 | 7 / 20 | 2314 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 25% |
| kc.micro.Figment 1.0 | 5 | 80% |
| dft.Calliope 5.6 | 2 | 100% |
| yagami.Tidus 0.11 | 2 | 100% |
| positive.Portia 1.26e | 2 | 50% |

Hadur died in 27 of 40 rounds, at a mean tick of 1194. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 44% | 18 |
| positive.Portia 1.26e | 6 | 22% | 7 |
| kc.micro.Figment 1.0 | 5 | 19% | 8 |
| yagami.Tidus 0.11 | 2 | 7% | 3 |
| mc2.enemy.Original 0.9 | 2 | 7% | 2 |
| dft.Calliope 5.6 | 0 | 0% | 2 |

Posture (Hadur's M records, 40 rounds): 33728 melee ticks, 17665 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 57 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10101 sent, 9025 reached their opponent, 1240 virtual hits (13.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3078798. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 84.7 | 14 / 40 | 2.38 | 17.1% | 5311 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.7% | 23 |
| hadur117.Hadur 3.27pe | 2.0 | 17.1% | 14 |
| DTF.Kludgy 1.2b | 3.0 | 12.5% | 1 |
| ne.Chimera 1.2 | 4.5 | 10.9% | 1 |
| ejb.Polaris 1.0.1 | 4.5 | 11.5% | 0 |
| tvv.micro.Antares 1.1.1 | 6.5 | 8.6% | 1 |
| vStar.RAFzilla 2.15 | 6.5 | 7.9% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.3% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.0 | 3.7% | 0 |
| sam.Samspin 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 81.7 | 5 / 20 | 2603 |
| 2 | 2 | 68.4 | 87.8 | 9 / 20 | 2708 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 35% |
| DTF.Kludgy 1.2b | 3 | 100% |
| ne.Chimera 1.2 | 2 | 50% |
| ejb.Polaris 1.0.1 | 1 | 100% |
| vStar.RAFzilla 2.15 | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 2058. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 62% | 24 |
| DTF.Kludgy 1.2b | 4 | 15% | 6 |
| ne.Chimera 1.2 | 4 | 15% | 5 |
| vStar.RAFzilla 2.15 | 1 | 4% | 3 |
| tvv.micro.Antares 1.1.1 | 1 | 4% | 1 |
| ejb.Polaris 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 25819 melee ticks, 60893 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 32 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8328 sent, 7334 reached their opponent, 1124 virtual hits (15.3% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3136395. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.8 | 76.9 | 8 / 40 | 3.08 | 15.2% | 4168 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.8% | 22 |
| rz.Aleph 0.34 | 2.5 | 15.3% | 7 |
| hadur117.Hadur 3.27pe | 2.5 | 15.2% | 8 |
| cx.mini.Nimrod 0.55 | 4.0 | 11.2% | 0 |
| rdt199.Warlord 0.73 | 6.0 | 8.0% | 1 |
| br2.MobyDickBot 1.6 | 6.0 | 8.1% | 2 |
| djc.DynaBot 0.1.1 | 6.0 | 8.7% | 0 |
| KiraNL.Chupacabra 0.4 | 8.5 | 5.6% | 0 |
| uji.YellohFellah 1.0 | 8.5 | 6.1% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.3 | 72.8 | 2 / 20 | 1989 |
| 2 | 2 | 65.3 | 81.1 | 6 / 20 | 2179 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 33% |
| rz.Aleph 0.34 | 3 | 100% |
| cx.mini.Nimrod 0.55 | 1 | 100% |
| uji.YellohFellah 1.0 | 1 | 100% |
| br2.MobyDickBot 1.6 | 1 | 0% |

Hadur died in 32 of 40 rounds, at a mean tick of 1008. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 41% | 16 |
| rz.Aleph 0.34 | 8 | 25% | 11 |
| cx.mini.Nimrod 0.55 | 4 | 13% | 6 |
| rdt199.Warlord 0.73 | 3 | 9% | 3 |
| br2.MobyDickBot 1.6 | 3 | 9% | 3 |
| uji.YellohFellah 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 30990 melee ticks, 12470 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 32 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9715 sent, 8688 reached their opponent, 1086 virtual hits (12.5% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3039863. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.2 | 78.3 | 11 / 40 | 2.95 | 15.6% | 4043 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.5% | 22 |
| hadur117.Hadur 3.27pe | 2.0 | 15.6% | 11 |
| bts.wiki.RipCurl 0.9b | 3.0 | 14.4% | 5 |
| darkcanuck.Leon 1.01 | 4.0 | 11.5% | 1 |
| nat.PallasHawk 1.0 | 5.5 | 10.2% | 1 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.2% | 1 |
| jrm.Test0 1.0 | 6.5 | 6.8% | 0 |
| cs.sheldor.Talon 1.1 | 9.0 | 5.0% | 0 |
| jp.Perpy 16.0 | 9.0 | 5.1% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.3 | 80.6 | 5 / 20 | 2049 |
| 2 | 2 | 64.1 | 76.1 | 6 / 20 | 1994 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 21% |
| bts.wiki.RipCurl 0.9b | 7 | 86% |
| darkcanuck.Leon 1.01 | 3 | 67% |
| nat.PallasHawk 1.0 | 1 | 0% |

Hadur died in 30 of 40 rounds, at a mean tick of 1580. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 37% | 16 |
| bts.wiki.RipCurl 0.9b | 5 | 17% | 7 |
| nat.PallasHawk 1.0 | 5 | 17% | 5 |
| darkcanuck.Leon 1.01 | 4 | 13% | 7 |
| brainfade.melee.Genghis 0.36 | 2 | 7% | 3 |
| cs.sheldor.Talon 1.1 | 1 | 3% | 1 |
| jrm.Test0 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 25586 melee ticks, 36338 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 33 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8440 sent, 7408 reached their opponent, 1139 virtual hits (15.4% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3072818. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 20 over 2 battles (10.0 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.0 | 79.2 | 10 / 40 | 2.88 | 15.3% | 4059 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.0% | 19 |
| hadur117.Hadur 3.27pe | 2.5 | 15.3% | 10 |
| ags.Glacier 0.2.11 | 2.5 | 15.0% | 3 |
| mn.Combat 3.25.0 | 4.0 | 13.5% | 6 |
| shinh.Entangled 0.3 | 5.0 | 9.9% | 2 |
| gh.micro.Gruweltje 0.7 | 6.0 | 8.7% | 0 |
| stelo.Wang 1.0 | 7.5 | 6.4% | 0 |
| apc.Colossus2 0.17 | 7.5 | 6.4% | 0 |
| ayk.WallHugger 1.0 | 9.5 | 4.2% | 0 |
| maribo.FollowFire 1 | 9.5 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.0 | 77.8 | 4 / 20 | 1979 |
| 2 | 3 | 65.0 | 80.6 | 6 / 20 | 2080 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 25% |
| ags.Glacier 0.2.11 | 4 | 100% |
| mn.Combat 3.25.0 | 4 | 75% |
| shinh.Entangled 0.3 | 2 | 50% |

Hadur died in 30 of 40 rounds, at a mean tick of 888. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 30% | 11 |
| mn.Combat 3.25.0 | 7 | 23% | 10 |
| ags.Glacier 0.2.11 | 5 | 17% | 10 |
| shinh.Entangled 0.3 | 5 | 17% | 5 |
| gh.micro.Gruweltje 0.7 | 4 | 13% | 4 |

Posture (Hadur's M records, 40 rounds): 27499 melee ticks, 14930 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 43 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8424 sent, 7355 reached their opponent, 1040 virtual hits (14.1% of those reached).

