# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 135 over 2 battles (67.5 per battle, most in one battle 68). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 91.1 | 47 / 70 | 1.80 | 20.2% | 12864 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.2% | 47 |
| voidious.Diamond 1.8.28 | 2.0 | 17.2% | 18 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.0 | 11.6% | 0 |
| sgp.JollyNinja 3.53 | 4.0 | 10.8% | 5 |
| lorneswork.Predator 1.0 | 5.5 | 10.3% | 0 |
| mz.MicroGodMelee 1 | 5.5 | 9.3% | 2 |
| adt.Ar2 1.0 | 7.0 | 8.0% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.1% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.3 | 23 / 35 | 6625 |
| 2 | 1 | 70.1 | 88.9 | 24 / 35 | 6239 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 42 | 81% |
| simonton.nano.WeekendObsession_Melee 1.0 | 5 | 100% |
| sgp.JollyNinja 3.53 | 5 | 40% |
| mz.MicroGodMelee 1 | 4 | 75% |
| lorneswork.Predator 1.0 | 2 | 100% |
| adt.Ar2 1.0 | 1 | 100% |

Hadur died in 25 of 70 rounds, at a mean tick of 1162. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 9 | 36% | 44 |
| sgp.JollyNinja 3.53 | 6 | 24% | 8 |
| lorneswork.Predator 1.0 | 3 | 12% | 6 |
| mz.MicroGodMelee 1 | 2 | 8% | 5 |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 8% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 4% | 1 |
| skm.butterfly 1.0 | 0 | 0% | 1 |
| adt.Ar2 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 64 rounds): 42480 melee ticks, 78765 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (64 rounds): longest scan gap while four or more were alive 82 ticks (64 rounds over 8); rounds whose longest gap at any count was over 8: 64; robots dropped as dead without a death event: 1.

Targeting waves (64 rounds): 12952 sent, 11436 reached their opponent, 2301 virtual hits (20.1% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 73 over 2 battles (36.5 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 92.9 | 52 / 70 | 1.64 | 21.8% | 13289 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 52 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 13.9% | 10 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 12.3% | 4 |
| lrem.micro.SpikeSoldier 0.4 | 4.5 | 10.9% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.5 | 10.1% | 3 |
| fnc.bandit.Bandit 5.2.0 | 6.0 | 8.8% | 0 |
| Noran.BitchingElk 0.054 | 7.0 | 7.4% | 0 |
| sch.Simone 0.3d | 8.0 | 6.9% | 1 |
| fullsail.SweetTea 1.1 | 9.5 | 3.1% | 0 |
| stelo.PatternRobot 1.0 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 92.7 | 27 / 35 | 6637 |
| 2 | 1 | 72.5 | 93.0 | 25 / 35 | 6652 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 22 | 77% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 14 | 100% |
| com.cohesiva.robocode.ManOwaR 1.0 | 6 | 100% |
| Noran.BitchingElk 0.054 | 4 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 4 | 100% |
| sch.Simone 0.3d | 2 | 100% |
| fnc.bandit.Bandit 5.2.0 | 2 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 18 of 70 rounds, at a mean tick of 911. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 8 | 44% | 22 |
| lrem.micro.SpikeSoldier 0.4 | 4 | 22% | 6 |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 17% | 14 |
| fnc.bandit.Bandit 5.2.0 | 3 | 17% | 5 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 0 | 0% | 14 |
| sch.Simone 0.3d | 0 | 0% | 4 |
| Noran.BitchingElk 0.054 | 0 | 0% | 4 |

Posture (Hadur's M records, 70 rounds): 56718 melee ticks, 17467 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 89 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19244 sent, 17647 reached their opponent, 3176 virtual hits (18.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 94 over 2 battles (47.0 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 97.8 | 65 / 70 | 1.20 | 23.9% | 17218 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.9% | 65 |
| radnor.DoctorBob 1.42 | 2.0 | 14.1% | 0 |
| vuen.Cake 2.51 | 3.0 | 12.4% | 4 |
| kawigi.nano.Lib 1.0 | 4.0 | 12.2% | 1 |
| adt.Ar1 2.1 | 5.5 | 7.6% | 0 |
| urdos.URDOS 1.3 | 5.5 | 8.1% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 6.6% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.0 | 5.2% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.0 | 4.8% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.0 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 98.7 | 33 / 35 | 8856 |
| 2 | 1 | 74.1 | 96.8 | 32 / 35 | 8362 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 30 | 93% |
| radnor.DoctorBob 1.42 | 28 | 100% |
| kawigi.nano.Lib 1.0 | 7 | 100% |
| oa.weak.FlyMk1 0.1 | 2 | 100% |

Hadur died in 5 of 70 rounds, at a mean tick of 692. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 2 | 40% | 26 |
| radnor.DoctorBob 1.42 | 1 | 20% | 25 |
| kawigi.nano.Lib 1.0 | 1 | 20% | 9 |
| oa.weak.FlyMk1 0.1 | 1 | 20% | 5 |
| adt.Ar1 2.1 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 69 rounds): 41883 melee ticks, 13958 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 45 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 12367 sent, 10780 reached their opponent, 3395 virtual hits (31.5% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 143 over 2 battles (71.5 per battle, most in one battle 72). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 87.8 | 18 / 70 | 2.10 | 19.0% | 13055 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.9% | 48 |
| hadur117.Hadur 3.27.1aa | 2.0 | 19.0% | 18 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.9% | 3 |
| TNT.TNT 0.99.1 | 4.0 | 10.8% | 1 |
| josago.Jorgito 0.16 | 5.0 | 9.1% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.1% | 0 |
| tj.zombie1n 1.0.1 | 7.0 | 6.2% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.0% | 0 |
| sp.Nanos.Ember 1.1 | 9.0 | 3.8% | 0 |
| spin.Bugstard 0.012b | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.9 | 88.6 | 10 / 35 | 6968 |
| 2 | 2 | 69.4 | 87.0 | 8 / 35 | 6087 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 45 | 22% |
| apc.LeeroyJenkins2 1.0 | 7 | 86% |
| josago.Jorgito 0.16 | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 52 of 70 rounds, at a mean tick of 2299. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 40 | 77% | 52 |
| apc.LeeroyJenkins2 1.0 | 7 | 13% | 10 |
| TNT.TNT 0.99.1 | 4 | 8% | 5 |
| josago.Jorgito 0.16 | 1 | 2% | 2 |
| css.Delitioner 0.11 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 62532 melee ticks, 94511 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 48 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 18292 sent, 16748 reached their opponent, 2555 virtual hits (15.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 97 over 2 battles (48.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 83.3 | 23 / 70 | 2.50 | 17.4% | 9889 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 2.0 | 17.4% | 23 |
| justin.DemonicRage 3.4 | 2.0 | 16.3% | 13 |
| cb.fire.Firestarter 2.0f | 2.0 | 17.0% | 27 |
| wompi.Numbat 2.1 | 4.0 | 12.3% | 3 |
| axeBots.HataMoto 3.09 | 5.0 | 9.2% | 4 |
| ms.Ares 0.19 | 6.0 | 9.1% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.5 | 5.3% | 0 |
| supersample.SuperBoxBot 1.0 | 7.5 | 5.3% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 4.2% | 0 |
| GarmBox.Oranges 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 88.3 | 13 / 35 | 5299 |
| 2 | 3 | 65.9 | 78.4 | 10 / 35 | 4590 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 18 | 83% |
| cb.fire.Firestarter 2.0f | 13 | 15% |
| wompi.Numbat 2.1 | 6 | 83% |
| axeBots.HataMoto 3.09 | 3 | 33% |

Hadur died in 47 of 70 rounds, at a mean tick of 1156. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 22 | 47% | 24 |
| justin.DemonicRage 3.4 | 15 | 32% | 29 |
| wompi.Numbat 2.1 | 5 | 11% | 9 |
| axeBots.HataMoto 3.09 | 3 | 6% | 4 |
| ms.Ares 0.19 | 1 | 2% | 2 |
| supersample.SuperBoxBot 1.0 | 1 | 2% | 1 |
| GarmBox.Oranges 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 68 rounds): 50451 melee ticks, 28503 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 50 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 14815 sent, 13131 reached their opponent, 2168 virtual hits (16.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 68 over 2 battles (34.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 91.0 | 47 / 70 | 1.81 | 21.1% | 13393 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.1% | 47 |
| origin.SleepSiphon 1.7b | 2.5 | 14.8% | 18 |
| jekl.StoneGhost 0.7 | 2.5 | 14.0% | 4 |
| mld.Wisdom 1.0 | 4.5 | 10.3% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.5 | 10.6% | 0 |
| gg.Wolverine 2.0 | 6.5 | 8.1% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 6.5 | 7.1% | 1 |
| spinnercat.Omen 1.0 | 8.0 | 5.9% | 0 |
| DBall.NUKE 0.1 | 9.0 | 5.5% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 89.2 | 24 / 35 | 6697 |
| 2 | 1 | 72.1 | 92.7 | 23 / 35 | 6696 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 22 | 91% |
| origin.SleepSiphon 1.7b | 20 | 90% |
| ers.nano.hawk.HawkLA 3.0m | 4 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 3 | 100% |
| mld.Wisdom 1.0 | 1 | 100% |
| gg.Wolverine 2.0 | 1 | 100% |

Hadur died in 24 of 70 rounds, at a mean tick of 776. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 8 | 33% | 21 |
| origin.SleepSiphon 1.7b | 7 | 29% | 19 |
| mld.Wisdom 1.0 | 5 | 21% | 6 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 8% | 11 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 4% | 8 |
| gg.Wolverine 2.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 69 rounds): 48172 melee ticks, 14746 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 24 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 14142 sent, 12498 reached their opponent, 3005 virtual hits (24.0% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 117 over 2 battles (58.5 per battle, most in one battle 70). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 96.7 | 51 / 70 | 1.30 | 23.0% | 15815 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.0% | 51 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 16.4% | 13 |
| rtk.Tachikoma 1.0 | 3.0 | 15.1% | 6 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.0% | 0 |
| franzor.Lizt 1.3.1 | 5.0 | 10.1% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.9% | 0 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.7% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 97.1 | 26 / 35 | 7835 |
| 2 | 1 | 74.7 | 96.2 | 25 / 35 | 7980 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 29 | 79% |
| rsalesc.melee.Monk 0.3.6c | 25 | 52% |
| franzor.Lizt 1.3.1 | 9 | 100% |
| oog.melee.CapuletDroid 1.1 | 6 | 100% |

Hadur died in 19 of 70 rounds, at a mean tick of 1786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 11 | 58% | 24 |
| rtk.Tachikoma 1.0 | 6 | 32% | 31 |
| oog.melee.CapuletDroid 1.1 | 2 | 11% | 6 |
| franzor.Lizt 1.3.1 | 0 | 0% | 3 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 2 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 59900 melee ticks, 43061 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17408 sent, 15815 reached their opponent, 3296 virtual hits (20.8% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 137 over 2 battles (68.5 per battle, most in one battle 71). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 93.0 | 54 / 70 | 1.63 | 21.4% | 12556 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.4% | 54 |
| shrub.Vapour v159 | 2.5 | 12.7% | 7 |
| tm.Yuugao 1.0 | 3.0 | 13.0% | 7 |
| Krabb.sliNk.Garm 0.9u | 3.5 | 11.5% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 8.9% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 7.9% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 7.8% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.3% | 0 |
| SHAM.WOW 1.4 | 9.0 | 5.6% | 1 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.6 | 27 / 35 | 6360 |
| 2 | 1 | 71.2 | 91.4 | 27 / 35 | 6196 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| Krabb.sliNk.Garm 0.9u | 17 | 100% |
| tm.Yuugao 1.0 | 17 | 76% |
| shrub.Vapour v159 | 12 | 75% |
| com.spp.robocode.MostlyHarmless 010 | 8 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 100% |
| m3thos.Eva00 1.1 | 1 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 787. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 6 | 38% | 22 |
| shrub.Vapour v159 | 5 | 31% | 11 |
| Krabb.sliNk.Garm 0.9u | 3 | 19% | 17 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 6% | 8 |
| m3thos.Eva00 1.1 | 1 | 6% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 6 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 1 |
| SHAM.WOW 1.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 46075 melee ticks, 15193 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 57 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 1.

Targeting waves (67 rounds): 14489 sent, 12922 reached their opponent, 2527 virtual hits (19.6% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 158 over 2 battles (79.0 per battle, most in one battle 96). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 87.1 | 41 / 70 | 2.16 | 19.1% | 10020 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.1% | 41 |
| positive.Portia 1.26e | 2.0 | 15.3% | 15 |
| kc.micro.Figment 1.0 | 3.0 | 14.7% | 7 |
| pedersen.Grishnakh 1.0 | 4.5 | 10.6% | 4 |
| mc2.enemy.Original 0.9 | 5.0 | 9.4% | 3 |
| yagami.Tidus 0.11 | 5.5 | 10.4% | 0 |
| dft.Calliope 5.6 | 7.0 | 6.8% | 0 |
| step.nanoPri 1.0 | 8.0 | 5.1% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 92.4 | 24 / 35 | 5203 |
| 2 | 1 | 67.6 | 81.9 | 17 / 35 | 4817 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.micro.Figment 1.0 | 19 | 84% |
| positive.Portia 1.26e | 19 | 89% |
| mc2.enemy.Original 0.9 | 5 | 80% |
| pedersen.Grishnakh 1.0 | 3 | 67% |
| yagami.Tidus 0.11 | 2 | 100% |

Hadur died in 29 of 70 rounds, at a mean tick of 803. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 10 | 34% | 25 |
| mc2.enemy.Original 0.9 | 6 | 21% | 10 |
| kc.micro.Figment 1.0 | 4 | 14% | 21 |
| pedersen.Grishnakh 1.0 | 4 | 14% | 5 |
| yagami.Tidus 0.11 | 3 | 10% | 5 |
| step.nanoPri 1.0 | 1 | 3% | 2 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |
| dft.Calliope 5.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 50391 melee ticks, 19687 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 18 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 18 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 4.

Targeting waves (67 rounds): 15438 sent, 13940 reached their opponent, 2232 virtual hits (16.0% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 110 over 2 battles (55.0 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 95.6 | 60 / 70 | 1.40 | 21.7% | 12988 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.7% | 60 |
| ne.Chimera 1.2 | 2.0 | 14.1% | 3 |
| ejb.Polaris 1.0.1 | 3.5 | 12.9% | 2 |
| DTF.Kludgy 1.2b | 3.5 | 13.5% | 4 |
| vStar.RAFzilla 2.15 | 5.0 | 9.3% | 0 |
| tvv.micro.Antares 1.1.1 | 6.0 | 9.0% | 1 |
| sam.Samspin 1.0 | 7.0 | 5.6% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.5 | 4.9% | 0 |
| kurios.DOSexe .9b | 8.5 | 4.8% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.3 | 29 / 35 | 6543 |
| 2 | 1 | 72.8 | 97.8 | 31 / 35 | 6445 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ejb.Polaris 1.0.1 | 20 | 100% |
| DTF.Kludgy 1.2b | 19 | 89% |
| ne.Chimera 1.2 | 17 | 94% |
| tvv.micro.Antares 1.1.1 | 5 | 80% |
| vStar.RAFzilla 2.15 | 2 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 10 of 70 rounds, at a mean tick of 804. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 3 | 30% | 22 |
| ne.Chimera 1.2 | 3 | 30% | 16 |
| ejb.Polaris 1.0.1 | 2 | 20% | 21 |
| tvv.micro.Antares 1.1.1 | 2 | 20% | 4 |
| vStar.RAFzilla 2.15 | 0 | 0% | 3 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 2 |
| kurios.DOSexe .9b | 0 | 0% | 2 |

Posture (Hadur's M records, 69 rounds): 45377 melee ticks, 19277 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 35 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 14608 sent, 12939 reached their opponent, 2503 virtual hits (19.3% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 79 over 2 battles (39.5 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 85.6 | 38 / 70 | 2.30 | 18.7% | 10475 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.7% | 38 |
| rz.Aleph 0.34 | 2.0 | 15.5% | 11 |
| cx.mini.Nimrod 0.55 | 3.5 | 11.7% | 6 |
| djc.DynaBot 0.1.1 | 3.5 | 11.7% | 4 |
| br2.MobyDickBot 1.6 | 5.5 | 9.2% | 5 |
| rdt199.Warlord 0.73 | 5.5 | 8.7% | 4 |
| uji.YellohFellah 1.0 | 7.0 | 8.0% | 1 |
| KiraNL.Chupacabra 0.4 | 8.0 | 7.0% | 1 |
| stelo.MirrorNano 1.3 | 9.5 | 4.3% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 85.4 | 18 / 35 | 5089 |
| 2 | 1 | 68.6 | 85.7 | 20 / 35 | 5386 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 18 | 89% |
| djc.DynaBot 0.1.1 | 8 | 100% |
| rdt199.Warlord 0.73 | 7 | 71% |
| cx.mini.Nimrod 0.55 | 6 | 67% |
| br2.MobyDickBot 1.6 | 3 | 100% |
| uji.YellohFellah 1.0 | 2 | 100% |
| KiraNL.Chupacabra 0.4 | 1 | 0% |

Hadur died in 32 of 70 rounds, at a mean tick of 789. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 12 | 38% | 30 |
| djc.DynaBot 0.1.1 | 7 | 22% | 17 |
| cx.mini.Nimrod 0.55 | 4 | 13% | 7 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 9% | 3 |
| KiraNL.Chupacabra 0.4 | 2 | 6% | 4 |
| rdt199.Warlord 0.73 | 2 | 6% | 4 |
| br2.MobyDickBot 1.6 | 1 | 3% | 2 |
| uji.YellohFellah 1.0 | 1 | 3% | 2 |

Posture (Hadur's M records, 69 rounds): 51138 melee ticks, 12376 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 30 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 16214 sent, 14574 reached their opponent, 2213 virtual hits (15.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 79 over 2 battles (39.5 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 90.2 | 46 / 70 | 1.89 | 20.0% | 10267 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.0% | 46 |
| bts.wiki.RipCurl 0.9b | 2.0 | 13.3% | 5 |
| darkcanuck.Leon 1.01 | 3.0 | 13.0% | 6 |
| nat.PallasHawk 1.0 | 4.0 | 11.7% | 7 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.1% | 3 |
| jrm.Test0 1.0 | 6.0 | 8.2% | 0 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.5% | 0 |
| stuff.Vlad 0.1 | 8.5 | 5.6% | 1 |
| jp.Perpy 16.0 | 9.0 | 5.7% | 0 |
| jaybot.bots.Oddball 4.0 | 9.0 | 5.9% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 91.1 | 26 / 35 | 5277 |
| 2 | 1 | 69.4 | 89.2 | 20 / 35 | 4990 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 18 | 94% |
| darkcanuck.Leon 1.01 | 14 | 93% |
| nat.PallasHawk 1.0 | 11 | 91% |
| brainfade.melee.Genghis 0.36 | 4 | 75% |
| jaybot.bots.Oddball 4.0 | 3 | 33% |
| jrm.Test0 1.0 | 1 | 100% |

Hadur died in 25 of 70 rounds, at a mean tick of 734. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 7 | 28% | 19 |
| bts.wiki.RipCurl 0.9b | 4 | 16% | 10 |
| darkcanuck.Leon 1.01 | 3 | 12% | 21 |
| brainfade.melee.Genghis 0.36 | 3 | 12% | 8 |
| jaybot.bots.Oddball 4.0 | 3 | 12% | 3 |
| cs.sheldor.Talon 1.1 | 2 | 8% | 3 |
| jrm.Test0 1.0 | 2 | 8% | 3 |
| stuff.Vlad 0.1 | 1 | 4% | 2 |
| jp.Perpy 16.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 46207 melee ticks, 11816 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15030 sent, 13344 reached their opponent, 2383 virtual hits (17.9% of those reached).

