# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3192290. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 84.7 | 11 / 40 | 2.38 | 16.6% | 5002 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.8% | 25 |
| hadur117.Hadur 3.27aa | 2.0 | 16.6% | 11 |
| voidious.Diamond 1.8.28 | 3.0 | 14.7% | 4 |
| sgp.JollyNinja 3.53 | 4.0 | 10.3% | 0 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5.0 | 9.8% | 1 |
| lorneswork.Predator 1.0 | 6.0 | 8.8% | 0 |
| adt.Ar2 1.0 | 7.5 | 6.1% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 5.9% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.0 | 4.3% | 0 |
| skm.butterfly 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.8 | 85.6 | 5 / 20 | 2454 |
| 2 | 2 | 66.0 | 83.9 | 6 / 20 | 2548 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 32% |
| voidious.Diamond 1.8.28 | 4 | 50% |
| sgp.JollyNinja 3.53 | 2 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1946. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 63% | 25 |
| voidious.Diamond 1.8.28 | 8 | 27% | 10 |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 3% | 2 |
| lorneswork.Predator 1.0 | 1 | 3% | 1 |
| sgp.JollyNinja 3.53 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 29470 melee ticks, 51956 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 38 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8894 sent, 7837 reached their opponent, 1259 virtual hits (16.1% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3113776. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 78.9 | 6 / 40 | 2.90 | 16.0% | 5092 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.8% | 30 |
| hadur117.Hadur 3.27aa | 2.0 | 16.0% | 6 |
| pulsar.PulsarMax 0.8.9 | 4.0 | 10.3% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.0 | 10.5% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 5.0 | 9.4% | 0 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 6.0 | 8.4% | 0 |
| sch.Simone 0.3d | 7.0 | 7.6% | 1 |
| Noran.BitchingElk 0.054 | 7.5 | 7.1% | 1 |
| fnc.bandit.Bandit 5.2.0 | 8.5 | 6.2% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.6 | 76.7 | 2 / 20 | 2417 |
| 2 | 2 | 66.0 | 81.1 | 4 / 20 | 2675 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 16% |
| Noran.BitchingElk 0.054 | 2 | 100% |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 0% |
| sch.Simone 0.3d | 1 | 100% |

Hadur died in 35 of 40 rounds, at a mean tick of 1765. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 60% | 24 |
| sch.Simone 0.3d | 5 | 14% | 5 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 9% | 3 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 6% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 3% | 2 |
| pulsar.PulsarMax 0.8.9 | 1 | 3% | 1 |
| fnc.bandit.Bandit 5.2.0 | 1 | 3% | 1 |
| Noran.BitchingElk 0.054 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 39 rounds): 29614 melee ticks, 38761 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (39 rounds): longest scan gap while four or more were alive 23 ticks (39 rounds over 8); rounds whose longest gap at any count was over 8: 39; robots dropped as dead without a death event: 0.

Targeting waves (39 rounds): 10449 sent, 9445 reached their opponent, 1334 virtual hits (14.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3037159. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 89.2 | 15 / 40 | 1.98 | 17.9% | 5499 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.6% | 24 |
| hadur117.Hadur 3.27aa | 2.0 | 17.9% | 15 |
| radnor.DoctorBob 1.42 | 3.0 | 12.7% | 0 |
| vuen.Cake 2.51 | 4.0 | 11.2% | 1 |
| kawigi.nano.Lib 1.0 | 5.0 | 9.9% | 0 |
| oa.weak.FlyMk1 0.1 | 6.5 | 6.6% | 0 |
| urdos.URDOS 1.3 | 7.0 | 6.5% | 0 |
| adt.Ar1 2.1 | 7.5 | 6.1% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.1 | 88.9 | 7 / 20 | 2775 |
| 2 | 2 | 68.2 | 89.4 | 8 / 20 | 2724 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 37% |
| radnor.DoctorBob 1.42 | 3 | 100% |
| vuen.Cake 2.51 | 1 | 100% |
| kawigi.nano.Lib 1.0 | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 2368. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 85% | 32 |
| vuen.Cake 2.51 | 2 | 8% | 4 |
| radnor.DoctorBob 1.42 | 2 | 8% | 4 |

Posture (Hadur's M records, 40 rounds): 29075 melee ticks, 70182 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8283 sent, 7266 reached their opponent, 1295 virtual hits (17.8% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3185945. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 13 over 2 battles (6.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 60.5 | 67.2 | 4 / 40 | 3.95 | 13.0% | 3782 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.7% | 14 |
| cb.fire.Firestarter 2.0f | 2.0 | 15.5% | 11 |
| justin.DemonicRage 3.4 | 3.0 | 14.8% | 9 |
| hadur117.Hadur 3.27aa | 4.0 | 13.0% | 4 |
| wompi.Numbat 2.1 | 5.0 | 10.8% | 0 |
| ms.Ares 0.19 | 6.0 | 9.0% | 1 |
| axeBots.HataMoto 3.09 | 7.0 | 8.3% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.1% | 0 |
| supersample.SuperBoxBot 1.0 | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 60.0 | 66.7 | 3 / 20 | 1720 |
| 2 | 4 | 60.9 | 67.8 | 1 / 20 | 2062 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 4 | 50% |
| wompi.Numbat 2.1 | 2 | 100% |
| justin.DemonicRage 3.4 | 2 | 0% |
| cb.fire.Firestarter 2.0f | 1 | 0% |

Hadur died in 36 of 40 rounds, at a mean tick of 770. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 42% | 17 |
| justin.DemonicRage 3.4 | 8 | 22% | 8 |
| cb.fire.Firestarter 2.0f | 6 | 17% | 6 |
| wompi.Numbat 2.1 | 2 | 6% | 4 |
| axeBots.HataMoto 3.09 | 2 | 6% | 2 |
| ms.Ares 0.19 | 2 | 6% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 39 rounds): 27336 melee ticks, 6095 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 28 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (39 rounds): longest scan gap while four or more were alive 24 ticks (39 rounds over 8); rounds whose longest gap at any count was over 8: 39; robots dropped as dead without a death event: 0.

Targeting waves (39 rounds): 8627 sent, 7593 reached their opponent, 1070 virtual hits (14.1% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3455533. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 82.2 | 7 / 40 | 2.60 | 15.9% | 4457 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.8% | 31 |
| hadur117.Hadur 3.27aa | 2.0 | 15.9% | 7 |
| jekl.StoneGhost 0.7 | 3.5 | 13.1% | 1 |
| origin.SleepSiphon 1.7b | 4.0 | 11.2% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.5 | 10.3% | 0 |
| mld.Wisdom 1.0 | 6.0 | 8.0% | 0 |
| gg.Wolverine 2.0 | 7.5 | 6.2% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.5 | 5.5% | 0 |
| DBall.NUKE 0.1 | 9.0 | 4.5% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.3 | 82.8 | 3 / 20 | 2118 |
| 2 | 2 | 65.8 | 81.7 | 4 / 20 | 2339 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 18% |
| jekl.StoneGhost 0.7 | 3 | 67% |
| origin.SleepSiphon 1.7b | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 1756. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 67% | 26 |
| jekl.StoneGhost 0.7 | 6 | 18% | 7 |
| origin.SleepSiphon 1.7b | 5 | 15% | 7 |

Posture (Hadur's M records, 40 rounds): 29885 melee ticks, 44400 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 24 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8664 sent, 7641 reached their opponent, 1148 virtual hits (15.0% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3036675. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 83.3 | 11 / 40 | 2.50 | 17.4% | 5717 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 20.4% | 23 |
| hadur117.Hadur 3.27aa | 2.0 | 17.4% | 11 |
| rtk.Tachikoma 1.0 | 3.0 | 14.8% | 5 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 12.6% | 1 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 10.2% | 1 |
| franzor.Lizt 1.3.1 | 6.0 | 8.1% | 0 |
| exauge.GateKeeper 1.1.121g | 7.5 | 5.9% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.2% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.5% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.9 | 79.4 | 0 / 20 | 2545 |
| 2 | 1 | 70.8 | 87.2 | 11 / 20 | 3172 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 35% |
| rtk.Tachikoma 1.0 | 4 | 50% |
| rsalesc.melee.Monk 0.3.6c | 2 | 50% |
| oog.melee.CapuletDroid 1.1 | 1 | 100% |

Hadur died in 29 of 40 rounds, at a mean tick of 1623. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 59% | 24 |
| rtk.Tachikoma 1.0 | 5 | 17% | 7 |
| rsalesc.melee.Monk 0.3.6c | 5 | 17% | 6 |
| oog.melee.CapuletDroid 1.1 | 1 | 3% | 2 |
| lrem.micro.MoggFanatic 0.2 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 31189 melee ticks, 39211 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 42 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9750 sent, 8712 reached their opponent, 1352 virtual hits (15.5% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3130389. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 61.5 | 72.8 | 4 / 40 | 3.45 | 14.0% | 3987 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.7% | 30 |
| hadur117.Hadur 3.27aa | 2.0 | 14.0% | 4 |
| Krabb.sliNk.Garm 0.9u | 3.0 | 12.3% | 5 |
| shrub.Vapour v159 | 5.0 | 9.6% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 8.8% | 0 |
| tm.Yuugao 1.0 | 6.5 | 8.3% | 1 |
| m3thos.Eva00 1.1 | 6.5 | 7.2% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 8.4% | 0 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 5.8% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.7 | 80.0 | 2 / 20 | 1991 |
| 2 | 2 | 59.2 | 65.6 | 2 / 20 | 1996 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 15% |
| Krabb.sliNk.Garm 0.9u | 1 | 100% |

Hadur died in 36 of 40 rounds, at a mean tick of 1394. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 67% | 27 |
| shrub.Vapour v159 | 4 | 11% | 4 |
| Krabb.sliNk.Garm 0.9u | 3 | 8% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 6% | 3 |
| tm.Yuugao 1.0 | 1 | 3% | 1 |
| zyx.nano.BacillusComma 1.0 | 1 | 3% | 1 |
| qualidafial.MajorDick 1.0.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 25980 melee ticks, 31226 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8640 sent, 7633 reached their opponent, 1059 virtual hits (13.9% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3047110. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 77.2 | 8 / 40 | 3.05 | 15.5% | 4356 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.3% | 23 |
| positive.Portia 1.26e | 2.5 | 15.0% | 6 |
| hadur117.Hadur 3.27aa | 2.5 | 15.5% | 8 |
| kc.micro.Figment 1.0 | 4.0 | 11.7% | 0 |
| mc2.enemy.Original 0.9 | 5.0 | 10.6% | 2 |
| yagami.Tidus 0.11 | 6.0 | 8.9% | 0 |
| dft.Calliope 5.6 | 7.0 | 7.5% | 1 |
| step.nanoPri 1.0 | 8.0 | 6.1% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 5.0% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.3 | 73.9 | 3 / 20 | 2070 |
| 2 | 2 | 66.2 | 80.6 | 5 / 20 | 2286 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 25% |
| positive.Portia 1.26e | 6 | 50% |
| kc.micro.Figment 1.0 | 2 | 100% |
| mc2.enemy.Original 0.9 | 1 | 0% |

Hadur died in 32 of 40 rounds, at a mean tick of 1197. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 14 | 44% | 17 |
| aaa.r.ScalarR 0.005g.047 | 11 | 34% | 14 |
| mc2.enemy.Original 0.9 | 4 | 13% | 4 |
| kc.micro.Figment 1.0 | 1 | 3% | 3 |
| dft.Calliope 5.6 | 1 | 3% | 1 |
| yagami.Tidus 0.11 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 31462 melee ticks, 19589 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 34 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9443 sent, 8496 reached their opponent, 1227 virtual hits (14.4% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3298412. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 38 over 2 battles (19.0 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 87.2 | 10 / 40 | 2.15 | 17.4% | 5218 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.9% | 28 |
| hadur117.Hadur 3.27aa | 2.0 | 17.4% | 10 |
| DTF.Kludgy 1.2b | 3.0 | 11.9% | 1 |
| ne.Chimera 1.2 | 4.5 | 10.8% | 0 |
| ejb.Polaris 1.0.1 | 4.5 | 10.6% | 1 |
| tvv.micro.Antares 1.1.1 | 6.5 | 8.5% | 0 |
| vStar.RAFzilla 2.15 | 6.5 | 7.7% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.5 | 4.4% | 0 |
| kurios.DOSexe .9b | 9.0 | 4.0% | 0 |
| sam.Samspin 1.0 | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.8 | 83.9 | 3 / 20 | 2409 |
| 2 | 2 | 69.3 | 90.6 | 7 / 20 | 2809 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 32% |
| DTF.Kludgy 1.2b | 1 | 0% |

Hadur died in 30 of 40 rounds, at a mean tick of 2252. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 67% | 30 |
| DTF.Kludgy 1.2b | 7 | 23% | 7 |
| ne.Chimera 1.2 | 2 | 7% | 2 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 28788 melee ticks, 67357 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 26 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8988 sent, 7996 reached their opponent, 1199 virtual hits (15.0% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3091775. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.1 | 74.7 | 9 / 40 | 3.28 | 14.9% | 4201 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.8% | 19 |
| rz.Aleph 0.34 | 2.5 | 14.6% | 7 |
| hadur117.Hadur 3.27aa | 3.0 | 14.9% | 9 |
| cx.mini.Nimrod 0.55 | 3.5 | 12.7% | 3 |
| djc.DynaBot 0.1.1 | 5.0 | 9.3% | 1 |
| rdt199.Warlord 0.73 | 6.0 | 9.2% | 1 |
| KiraNL.Chupacabra 0.4 | 7.0 | 6.7% | 0 |
| uji.YellohFellah 1.0 | 8.5 | 5.7% | 0 |
| br2.MobyDickBot 1.6 | 9.0 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 61.4 | 70.0 | 4 / 20 | 1960 |
| 2 | 2 | 64.9 | 79.4 | 5 / 20 | 2241 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 33% |
| djc.DynaBot 0.1.1 | 4 | 75% |
| rz.Aleph 0.34 | 3 | 33% |
| cx.mini.Nimrod 0.55 | 2 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1036. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 39% | 15 |
| rz.Aleph 0.34 | 8 | 26% | 9 |
| cx.mini.Nimrod 0.55 | 5 | 16% | 7 |
| rdt199.Warlord 0.73 | 4 | 13% | 4 |
| djc.DynaBot 0.1.1 | 2 | 6% | 5 |

Posture (Hadur's M records, 40 rounds): 29295 melee ticks, 16423 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 30 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9684 sent, 8728 reached their opponent, 1140 virtual hits (13.1% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3408430. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.9 | 83.1 | 9 / 40 | 2.53 | 16.1% | 3901 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.2% | 25 |
| hadur117.Hadur 3.27aa | 2.0 | 16.1% | 9 |
| darkcanuck.Leon 1.01 | 3.5 | 10.9% | 2 |
| nat.PallasHawk 1.0 | 3.5 | 12.0% | 3 |
| bts.wiki.RipCurl 0.9b | 5.5 | 9.6% | 0 |
| brainfade.melee.Genghis 0.36 | 5.5 | 9.1% | 0 |
| jrm.Test0 1.0 | 7.0 | 7.9% | 1 |
| cs.sheldor.Talon 1.1 | 8.0 | 6.0% | 0 |
| jp.Perpy 16.0 | 9.0 | 5.2% | 0 |
| stuff.Vlad 0.1 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.9 | 85.6 | 4 / 20 | 2096 |
| 2 | 2 | 64.0 | 80.6 | 5 / 20 | 1805 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 27% |
| nat.PallasHawk 1.0 | 4 | 25% |
| bts.wiki.RipCurl 0.9b | 2 | 100% |
| darkcanuck.Leon 1.01 | 1 | 0% |

Hadur died in 31 of 40 rounds, at a mean tick of 1333. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 58% | 24 |
| nat.PallasHawk 1.0 | 5 | 16% | 6 |
| darkcanuck.Leon 1.01 | 3 | 10% | 3 |
| jrm.Test0 1.0 | 3 | 10% | 3 |
| bts.wiki.RipCurl 0.9b | 2 | 6% | 3 |
| brainfade.melee.Genghis 0.36 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 25927 melee ticks, 39436 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 24 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8634 sent, 7617 reached their opponent, 1065 virtual hits (14.0% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3631789. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.2 | 76.1 | 7 / 40 | 3.15 | 14.7% | 4249 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.2% | 24 |
| ags.Glacier 0.2.11 | 2.5 | 14.6% | 6 |
| hadur117.Hadur 3.27aa | 2.5 | 14.7% | 7 |
| mn.Combat 3.25.0 | 4.0 | 12.0% | 3 |
| shinh.Entangled 0.3 | 5.0 | 10.6% | 0 |
| gh.micro.Gruweltje 0.7 | 6.0 | 8.9% | 0 |
| apc.Colossus2 0.17 | 7.5 | 6.9% | 0 |
| stelo.Wang 1.0 | 7.5 | 6.1% | 0 |
| maribo.FollowFire 1 | 9.0 | 4.2% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.0 | 73.9 | 2 / 20 | 2001 |
| 2 | 2 | 64.4 | 78.3 | 5 / 20 | 2248 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 20% |
| ags.Glacier 0.2.11 | 5 | 60% |
| mn.Combat 3.25.0 | 1 | 100% |
| shinh.Entangled 0.3 | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 860. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 33% | 13 |
| ags.Glacier 0.2.11 | 10 | 30% | 13 |
| mn.Combat 3.25.0 | 5 | 15% | 6 |
| shinh.Entangled 0.3 | 3 | 9% | 4 |
| gh.micro.Gruweltje 0.7 | 3 | 9% | 3 |
| stelo.Wang 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27352 melee ticks, 11334 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8149 sent, 7101 reached their opponent, 974 virtual hits (13.7% of those reached).

