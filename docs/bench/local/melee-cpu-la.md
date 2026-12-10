# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 75 over 4 battles (18.8 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 91.8 | 85 / 140 | 1.74 | 19.9% | 23673 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.9% | 85 |
| voidious.Diamond 1.8.28 | 2.0 | 18.4% | 45 |
| sgp.JollyNinja 3.53 | 3.3 | 11.5% | 8 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 11.0% | 0 |
| lorneswork.Predator 1.0 | 5.5 | 10.3% | 0 |
| mz.MicroGodMelee 1 | 5.5 | 9.8% | 4 |
| adt.Ar2 1.0 | 7.0 | 6.9% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.4% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.4% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 89.5 | 18 / 35 | 5896 |
| 2 | 1 | 70.8 | 90.2 | 21 / 35 | 6107 |
| 3 | 1 | 70.8 | 92.1 | 23 / 35 | 5838 |
| 4 | 1 | 71.5 | 95.6 | 23 / 35 | 5832 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 91 | 67% |
| sgp.JollyNinja 3.53 | 11 | 82% |
| mz.MicroGodMelee 1 | 8 | 75% |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 100% |
| lorneswork.Predator 1.0 | 3 | 100% |

Hadur died in 58 of 140 rounds, at a mean tick of 1410. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 39 | 67% | 100 |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 10% | 12 |
| sgp.JollyNinja 3.53 | 5 | 9% | 8 |
| mz.MicroGodMelee 1 | 3 | 5% | 10 |
| lorneswork.Predator 1.0 | 2 | 3% | 6 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 2% | 1 |
| adt.Ar2 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 132 rounds): 90890 melee ticks, 177260 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 81 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 28584 sent, 25271 reached their opponent, 4788 virtual hits (18.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 112 over 4 battles (28.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 89.7 | 86 / 140 | 1.93 | 19.9% | 21689 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.9% | 86 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.3 | 13.8% | 15 |
| pulsar.PulsarMax 0.8.9 | 2.8 | 13.7% | 25 |
| lrem.micro.SpikeSoldier 0.4 | 4.3 | 11.2% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.9% | 5 |
| sch.Simone 0.3d | 6.5 | 7.9% | 4 |
| fnc.bandit.Bandit 5.2.0 | 6.8 | 7.9% | 0 |
| Noran.BitchingElk 0.054 | 7.5 | 7.2% | 4 |
| stelo.PatternRobot 1.0 | 9.0 | 5.3% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 95.2 | 28 / 35 | 5244 |
| 2 | 1 | 69.7 | 90.5 | 17 / 35 | 5403 |
| 3 | 1 | 68.9 | 83.8 | 20 / 35 | 5410 |
| 4 | 1 | 70.3 | 89.2 | 21 / 35 | 5632 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 35 | 71% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 30 | 70% |
| com.cohesiva.robocode.ManOwaR 1.0 | 14 | 93% |
| lrem.micro.SpikeSoldier 0.4 | 12 | 92% |
| Noran.BitchingElk 0.054 | 9 | 67% |
| sch.Simone 0.3d | 6 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |
| fnc.bandit.Bandit 5.2.0 | 1 | 100% |

Hadur died in 54 of 140 rounds, at a mean tick of 988. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 17 | 31% | 38 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 14 | 26% | 41 |
| com.cohesiva.robocode.ManOwaR 1.0 | 7 | 13% | 26 |
| Noran.BitchingElk 0.054 | 6 | 11% | 14 |
| sch.Simone 0.3d | 4 | 7% | 8 |
| lrem.micro.SpikeSoldier 0.4 | 4 | 7% | 8 |
| fnc.bandit.Bandit 5.2.0 | 2 | 4% | 3 |
| stelo.PatternRobot 1.0 | 0 | 0% | 1 |
| fullsail.SweetTea 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 110842 melee ticks, 34769 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 61 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 38184 sent, 34980 reached their opponent, 5613 virtual hits (16.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 99 over 4 battles (24.8 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.9 | 109 / 140 | 1.73 | 20.9% | 26500 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.9% | 109 |
| radnor.DoctorBob 1.42 | 2.0 | 14.1% | 14 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.4% | 6 |
| vuen.Cake 2.51 | 3.8 | 12.4% | 12 |
| urdos.URDOS 1.3 | 5.3 | 9.0% | 0 |
| adt.Ar1 2.1 | 5.8 | 8.3% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 6.9% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.3 | 6.0% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.0 | 5.0% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.8 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 87.6 | 25 / 35 | 6067 |
| 2 | 1 | 71.5 | 91.4 | 28 / 35 | 6831 |
| 3 | 1 | 72.1 | 94.3 | 28 / 35 | 6909 |
| 4 | 1 | 72.1 | 94.3 | 28 / 35 | 6693 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 48 | 85% |
| radnor.DoctorBob 1.42 | 36 | 97% |
| kawigi.nano.Lib 1.0 | 28 | 96% |
| oa.weak.FlyMk1 0.1 | 3 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |
| adt.Ar1 2.1 | 1 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 32 of 140 rounds, at a mean tick of 677. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 9 | 28% | 35 |
| vuen.Cake 2.51 | 8 | 25% | 43 |
| urdos.URDOS 1.3 | 7 | 22% | 12 |
| kawigi.nano.Lib 1.0 | 3 | 9% | 31 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 9% | 5 |
| oa.weak.FlyMk1 0.1 | 2 | 6% | 5 |
| adt.Ar1 2.1 | 0 | 0% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 3 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 134 rounds): 84890 melee ticks, 24636 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 32 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 25200 sent, 22025 reached their opponent, 5386 virtual hits (24.5% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 41 over 4 battles (10.3 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.6 | 42 / 140 | 2.03 | 18.9% | 24053 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.7% | 91 |
| hadur117.Hadur 3.26aa | 2.0 | 18.9% | 42 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.5% | 7 |
| TNT.TNT 0.99.1 | 4.0 | 10.4% | 1 |
| josago.Jorgito 0.16 | 5.0 | 8.7% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.9% | 0 |
| tj.zombie1n 1.0.1 | 7.3 | 6.3% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.7% | 0 |
| spin.Bugstard 0.012b | 9.3 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.3 | 87.0 | 9 / 35 | 5911 |
| 2 | 2 | 68.9 | 87.0 | 7 / 35 | 5794 |
| 3 | 2 | 70.9 | 92.1 | 14 / 35 | 6286 |
| 4 | 2 | 70.4 | 88.3 | 12 / 35 | 6062 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 96 | 28% |
| apc.LeeroyJenkins2 1.0 | 9 | 89% |
| TNT.TNT 0.99.1 | 8 | 88% |

Hadur died in 100 of 140 rounds, at a mean tick of 2405. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 74 | 74% | 100 |
| apc.LeeroyJenkins2 1.0 | 14 | 14% | 23 |
| TNT.TNT 0.99.1 | 5 | 5% | 10 |
| css.Delitioner 0.11 | 4 | 4% | 5 |
| josago.Jorgito 0.16 | 2 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 135 rounds): 122607 melee ticks, 226166 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 80 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 37175 sent, 33919 reached their opponent, 4882 virtual hits (14.4% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 60 over 4 battles (15.0 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 80.5 | 36 / 140 | 2.76 | 16.3% | 17461 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| justin.DemonicRage 3.4 | 1.0 | 18.1% | 46 |
| cb.fire.Firestarter 2.0f | 2.3 | 16.4% | 47 |
| hadur117.Hadur 3.26aa | 2.8 | 16.3% | 36 |
| wompi.Numbat 2.1 | 4.0 | 12.9% | 10 |
| ms.Ares 0.19 | 5.0 | 9.6% | 0 |
| axeBots.HataMoto 3.09 | 6.0 | 8.5% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.5 | 5.0% | 0 |
| supersample.SuperBoxBot 1.0 | 7.5 | 5.4% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.3 | 3.9% | 0 |
| GarmBox.Oranges 1.0 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.0 | 83.5 | 9 / 35 | 4553 |
| 2 | 3 | 66.5 | 80.6 | 10 / 35 | 4482 |
| 3 | 3 | 64.8 | 77.8 | 7 / 35 | 4196 |
| 4 | 3 | 66.1 | 80.0 | 10 / 35 | 4230 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 35 | 49% |
| cb.fire.Firestarter 2.0f | 20 | 30% |
| wompi.Numbat 2.1 | 13 | 69% |
| axeBots.HataMoto 3.09 | 2 | 100% |
| ms.Ares 0.19 | 2 | 100% |

Hadur died in 104 of 140 rounds, at a mean tick of 1040. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 46 | 44% | 62 |
| cb.fire.Firestarter 2.0f | 27 | 26% | 36 |
| wompi.Numbat 2.1 | 18 | 17% | 24 |
| ms.Ares 0.19 | 7 | 7% | 9 |
| axeBots.HataMoto 3.09 | 3 | 3% | 6 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 2% | 2 |
| supersample.SuperBoxBot 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 136 rounds): 106085 melee ticks, 44375 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 104 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 104 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 31459 sent, 27934 reached their opponent, 4187 virtual hits (15.0% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 60 over 4 battles (15.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.8 | 96 / 140 | 1.65 | 20.7% | 22844 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.7% | 96 |
| jekl.StoneGhost 0.7 | 2.5 | 14.8% | 20 |
| origin.SleepSiphon 1.7b | 3.0 | 13.0% | 13 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.8 | 12.2% | 8 |
| mld.Wisdom 1.0 | 5.0 | 9.8% | 1 |
| gg.Wolverine 2.0 | 5.8 | 9.3% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.8% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 5.5% | 0 |
| DBall.NUKE 0.1 | 8.5 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 91.7 | 24 / 35 | 5699 |
| 2 | 1 | 72.9 | 95.9 | 27 / 35 | 6272 |
| 3 | 1 | 70.5 | 93.3 | 22 / 35 | 5229 |
| 4 | 1 | 70.9 | 90.2 | 23 / 35 | 5644 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 44 | 82% |
| origin.SleepSiphon 1.7b | 32 | 88% |
| pe.minimelee.SandboxMiniMelee 1.1 | 28 | 79% |
| gg.Wolverine 2.0 | 6 | 83% |
| ers.nano.hawk.HawkLA 3.0m | 3 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |
| mld.Wisdom 1.0 | 1 | 100% |

Hadur died in 45 of 140 rounds, at a mean tick of 892. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 15 | 33% | 44 |
| pe.minimelee.SandboxMiniMelee 1.1 | 14 | 31% | 34 |
| origin.SleepSiphon 1.7b | 8 | 18% | 38 |
| mld.Wisdom 1.0 | 3 | 7% | 8 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 4% | 9 |
| gg.Wolverine 2.0 | 2 | 4% | 4 |
| DBall.NUKE 0.1 | 1 | 2% | 3 |

Posture (Hadur's M records, 137 rounds): 103385 melee ticks, 35026 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 48 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 30817 sent, 27486 reached their opponent, 5730 virtual hits (20.8% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 55 over 4 battles (13.8 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 94.1 | 93 / 140 | 1.53 | 21.7% | 27853 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.7% | 93 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 17.0% | 23 |
| rtk.Tachikoma 1.0 | 3.0 | 16.2% | 16 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.4% | 3 |
| franzor.Lizt 1.3.1 | 4.8 | 10.5% | 6 |
| lrem.micro.MoggFanatic 0.2 | 6.0 | 7.6% | 0 |
| exauge.GateKeeper 1.1.121g | 7.0 | 6.9% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.3 | 2.4% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 94.3 | 22 / 35 | 7265 |
| 2 | 1 | 73.7 | 93.3 | 23 / 35 | 7252 |
| 3 | 1 | 73.6 | 95.9 | 25 / 35 | 6734 |
| 4 | 1 | 72.7 | 93.0 | 23 / 35 | 6602 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 56 | 80% |
| rsalesc.melee.Monk 0.3.6c | 42 | 69% |
| oog.melee.CapuletDroid 1.1 | 15 | 93% |
| franzor.Lizt 1.3.1 | 9 | 56% |

Hadur died in 47 of 140 rounds, at a mean tick of 1359. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 21 | 45% | 58 |
| rtk.Tachikoma 1.0 | 17 | 36% | 59 |
| franzor.Lizt 1.3.1 | 5 | 11% | 2 |
| oog.melee.CapuletDroid 1.1 | 3 | 6% | 17 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 1 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 134 rounds): 120483 melee ticks, 83496 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 39 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 34903 sent, 31697 reached their opponent, 6117 virtual hits (19.3% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 81 over 4 battles (20.3 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 91.6 | 93 / 140 | 1.76 | 19.8% | 20019 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.8% | 93 |
| tm.Yuugao 1.0 | 2.5 | 13.6% | 13 |
| shrub.Vapour v159 | 3.3 | 12.1% | 15 |
| Krabb.sliNk.Garm 0.9u | 3.3 | 12.1% | 11 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.5% | 5 |
| jwst.DAD.DarkAndDarker 1.1 | 6.8 | 7.9% | 3 |
| m3thos.Eva00 1.1 | 6.8 | 7.7% | 0 |
| qualidafial.MajorDick 1.0.1 | 7.5 | 6.8% | 0 |
| SHAM.WOW 1.4 | 9.0 | 5.6% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 93.3 | 25 / 35 | 5097 |
| 2 | 1 | 67.2 | 84.8 | 17 / 35 | 4631 |
| 3 | 1 | 70.0 | 91.7 | 23 / 35 | 5064 |
| 4 | 1 | 71.5 | 96.5 | 28 / 35 | 5227 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 37 | 89% |
| Krabb.sliNk.Garm 0.9u | 28 | 82% |
| shrub.Vapour v159 | 20 | 70% |
| com.spp.robocode.MostlyHarmless 010 | 15 | 87% |
| jwst.DAD.DarkAndDarker 1.1 | 9 | 67% |
| m3thos.Eva00 1.1 | 2 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |

Hadur died in 48 of 140 rounds, at a mean tick of 867. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 12 | 25% | 48 |
| Krabb.sliNk.Garm 0.9u | 11 | 23% | 27 |
| shrub.Vapour v159 | 9 | 19% | 25 |
| com.spp.robocode.MostlyHarmless 010 | 7 | 15% | 16 |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 8% | 11 |
| m3thos.Eva00 1.1 | 3 | 6% | 5 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 4 |
| SHAM.WOW 1.4 | 1 | 2% | 3 |

Posture (Hadur's M records, 135 rounds): 98107 melee ticks, 33035 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 50 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 31200 sent, 27753 reached their opponent, 4710 virtual hits (17.0% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 61 over 4 battles (15.3 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 81.3 | 60 / 140 | 2.68 | 17.0% | 16494 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.5 | 16.7% | 53 |
| hadur117.Hadur 3.26aa | 1.5 | 17.0% | 60 |
| kc.micro.Figment 1.0 | 3.0 | 13.8% | 13 |
| pedersen.Grishnakh 1.0 | 4.3 | 10.9% | 5 |
| yagami.Tidus 0.11 | 5.0 | 10.1% | 1 |
| mc2.enemy.Original 0.9 | 5.8 | 9.2% | 8 |
| dft.Calliope 5.6 | 7.0 | 8.0% | 0 |
| step.nanoPri 1.0 | 8.0 | 5.9% | 0 |
| rdm.Dueler 0.4x | 9.3 | 4.3% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.0 | 84.4 | 16 / 35 | 4071 |
| 2 | 2 | 64.9 | 75.9 | 13 / 35 | 4004 |
| 3 | 1 | 67.8 | 84.4 | 13 / 35 | 4466 |
| 4 | 1 | 66.0 | 80.6 | 18 / 35 | 3953 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 38 | 55% |
| kc.micro.Figment 1.0 | 30 | 77% |
| mc2.enemy.Original 0.9 | 7 | 86% |
| pedersen.Grishnakh 1.0 | 6 | 83% |
| yagami.Tidus 0.11 | 3 | 67% |
| dft.Calliope 5.6 | 2 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 80 of 140 rounds, at a mean tick of 810. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 31 | 39% | 52 |
| kc.micro.Figment 1.0 | 15 | 19% | 38 |
| mc2.enemy.Original 0.9 | 11 | 14% | 17 |
| yagami.Tidus 0.11 | 9 | 11% | 10 |
| dft.Calliope 5.6 | 5 | 6% | 8 |
| pedersen.Grishnakh 1.0 | 4 | 5% | 8 |
| robar.nano.Assertive_Melee 0.2 | 3 | 4% | 3 |
| step.nanoPri 1.0 | 2 | 3% | 3 |

Posture (Hadur's M records, 135 rounds): 101116 melee ticks, 43166 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 34 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 31981 sent, 28711 reached their opponent, 3978 virtual hits (13.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 96 over 4 battles (24.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 96.3 | 114 / 140 | 1.33 | 21.4% | 24392 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.4% | 114 |
| DTF.Kludgy 1.2b | 2.5 | 14.3% | 16 |
| ne.Chimera 1.2 | 2.8 | 12.6% | 4 |
| ejb.Polaris 1.0.1 | 4.3 | 11.6% | 4 |
| vStar.RAFzilla 2.15 | 5.3 | 10.3% | 1 |
| tvv.micro.Antares 1.1.1 | 5.3 | 10.5% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 7.8 | 5.4% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.6% | 0 |
| kurios.DOSexe .9b | 8.3 | 5.1% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 97.5 | 30 / 35 | 5831 |
| 2 | 1 | 71.8 | 95.6 | 28 / 35 | 6032 |
| 3 | 1 | 72.4 | 96.2 | 29 / 35 | 6352 |
| 4 | 1 | 72.0 | 96.2 | 27 / 35 | 6177 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 52 | 79% |
| ejb.Polaris 1.0.1 | 29 | 97% |
| ne.Chimera 1.2 | 23 | 87% |
| vStar.RAFzilla 2.15 | 13 | 100% |
| tvv.micro.Antares 1.1.1 | 7 | 100% |
| kurios.DOSexe .9b | 4 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 27 of 140 rounds, at a mean tick of 918. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 15 | 56% | 57 |
| ne.Chimera 1.2 | 5 | 19% | 26 |
| ejb.Polaris 1.0.1 | 3 | 11% | 30 |
| vStar.RAFzilla 2.15 | 2 | 7% | 11 |
| tvv.micro.Antares 1.1.1 | 1 | 4% | 7 |
| kurios.DOSexe .9b | 1 | 4% | 5 |
| sam.Samspin 1.0 | 0 | 0% | 3 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 136 rounds): 95402 melee ticks, 47346 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 113 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 113 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 30596 sent, 27292 reached their opponent, 4832 virtual hits (17.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 94 over 4 battles (23.5 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 81.6 | 65 / 140 | 2.66 | 16.9% | 16040 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.3 | 16.9% | 65 |
| rz.Aleph 0.34 | 1.8 | 15.8% | 34 |
| cx.mini.Nimrod 0.55 | 3.0 | 13.4% | 20 |
| djc.DynaBot 0.1.1 | 4.3 | 10.3% | 6 |
| rdt199.Warlord 0.73 | 4.8 | 9.3% | 9 |
| br2.MobyDickBot 1.6 | 6.0 | 8.5% | 4 |
| uji.YellohFellah 1.0 | 7.0 | 8.0% | 3 |
| KiraNL.Chupacabra 0.4 | 8.0 | 7.3% | 1 |
| stelo.MirrorNano 1.3 | 9.5 | 5.4% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.2 | 83.2 | 20 / 35 | 3855 |
| 2 | 2 | 63.0 | 74.6 | 11 / 35 | 3751 |
| 3 | 1 | 66.3 | 84.1 | 17 / 35 | 3986 |
| 4 | 1 | 67.1 | 84.4 | 17 / 35 | 4448 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 39 | 69% |
| cx.mini.Nimrod 0.55 | 15 | 80% |
| djc.DynaBot 0.1.1 | 13 | 85% |
| rdt199.Warlord 0.73 | 7 | 57% |
| br2.MobyDickBot 1.6 | 5 | 80% |
| uji.YellohFellah 1.0 | 4 | 100% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |
| stelo.MirrorNano 1.3 | 1 | 100% |

Hadur died in 75 of 140 rounds, at a mean tick of 759. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 29 | 39% | 58 |
| cx.mini.Nimrod 0.55 | 15 | 20% | 26 |
| rdt199.Warlord 0.73 | 11 | 15% | 15 |
| djc.DynaBot 0.1.1 | 8 | 11% | 18 |
| KiraNL.Chupacabra 0.4 | 4 | 5% | 9 |
| br2.MobyDickBot 1.6 | 4 | 5% | 7 |
| stelo.MirrorNano 1.3 | 2 | 3% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 3% | 2 |
| uji.YellohFellah 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 134 rounds): 99321 melee ticks, 26889 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 48 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 31811 sent, 28514 reached their opponent, 3726 virtual hits (13.1% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 93 over 4 battles (23.3 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 86.6 | 85 / 140 | 2.21 | 18.5% | 17314 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.5% | 85 |
| nat.PallasHawk 1.0 | 2.3 | 13.9% | 21 |
| bts.wiki.RipCurl 0.9b | 3.0 | 13.5% | 17 |
| darkcanuck.Leon 1.01 | 4.0 | 12.2% | 11 |
| brainfade.melee.Genghis 0.36 | 4.8 | 10.7% | 4 |
| jrm.Test0 1.0 | 6.0 | 8.3% | 0 |
| cs.sheldor.Talon 1.1 | 7.0 | 7.0% | 1 |
| jp.Perpy 16.0 | 8.3 | 5.8% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.5% | 0 |
| jaybot.bots.Oddball 4.0 | 9.8 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 85.4 | 23 / 35 | 4102 |
| 2 | 1 | 69.9 | 91.1 | 25 / 35 | 4694 |
| 3 | 1 | 67.1 | 82.2 | 20 / 35 | 4275 |
| 4 | 1 | 68.0 | 87.6 | 17 / 35 | 4243 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 35 | 80% |
| nat.PallasHawk 1.0 | 30 | 77% |
| darkcanuck.Leon 1.01 | 16 | 94% |
| brainfade.melee.Genghis 0.36 | 12 | 100% |
| cs.sheldor.Talon 1.1 | 3 | 100% |
| jrm.Test0 1.0 | 3 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 50% |

Hadur died in 56 of 140 rounds, at a mean tick of 638. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 16 | 29% | 44 |
| bts.wiki.RipCurl 0.9b | 15 | 27% | 39 |
| brainfade.melee.Genghis 0.36 | 7 | 13% | 14 |
| jrm.Test0 1.0 | 7 | 13% | 10 |
| darkcanuck.Leon 1.01 | 6 | 11% | 22 |
| cs.sheldor.Talon 1.1 | 3 | 5% | 6 |
| stuff.Vlad 0.1 | 1 | 2% | 3 |
| jaybot.bots.Oddball 4.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 132 rounds): 82570 melee ticks, 23339 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 41 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 27857 sent, 24617 reached their opponent, 3974 virtual hits (16.1% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 65 over 4 battles (16.3 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 82.6 | 60 / 140 | 2.56 | 16.5% | 16885 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| ags.Glacier 0.2.11 | 1.8 | 16.5% | 27 |
| hadur117.Hadur 3.26aa | 2.0 | 16.5% | 60 |
| mn.Combat 3.25.0 | 2.3 | 16.1% | 40 |
| shinh.Entangled 0.3 | 4.3 | 12.0% | 9 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.2% | 5 |
| apc.Colossus2 0.17 | 6.5 | 7.5% | 0 |
| stelo.Wang 1.0 | 6.5 | 6.9% | 0 |
| maribo.FollowFire 1 | 8.5 | 5.2% | 0 |
| ayk.WallHugger 1.0 | 8.5 | 4.9% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 83.5 | 18 / 35 | 4620 |
| 2 | 2 | 66.6 | 84.4 | 16 / 35 | 4199 |
| 3 | 2 | 66.0 | 82.2 | 15 / 35 | 4126 |
| 4 | 3 | 64.9 | 80.3 | 11 / 35 | 3940 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 33 | 64% |
| mn.Combat 3.25.0 | 32 | 84% |
| shinh.Entangled 0.3 | 10 | 70% |
| gh.micro.Gruweltje 0.7 | 5 | 100% |

Hadur died in 81 of 140 rounds, at a mean tick of 815. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 30 | 37% | 48 |
| mn.Combat 3.25.0 | 19 | 23% | 50 |
| shinh.Entangled 0.3 | 14 | 17% | 20 |
| gh.micro.Gruweltje 0.7 | 9 | 11% | 14 |
| stelo.Wang 1.0 | 5 | 6% | 5 |
| maribo.FollowFire 1 | 3 | 4% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 135 rounds): 96330 melee ticks, 41611 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 25 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 27486 sent, 23979 reached their opponent, 3514 virtual hits (14.7% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 103 over 4 battles (25.8 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 98.7 | 132 / 140 | 1.11 | 25.3% | 26869 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 25.3% | 132 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.4% | 5 |
| Lo_Ian.Gandalf_V4 4.0 | 3.3 | 11.2% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 4.8 | 10.2% | 0 |
| sanyi.mikrobi.Roberto 1.0 | 4.8 | 10.3% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.0 | 9.4% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.3 | 9.3% | 1 |
| pa.Improved 1.0 | 8.0 | 6.2% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 98.6 | 33 / 35 | 7017 |
| 2 | 1 | 73.7 | 97.9 | 32 / 35 | 6488 |
| 3 | 1 | 73.5 | 98.6 | 33 / 35 | 6518 |
| 4 | 1 | 74.6 | 99.6 | 34 / 35 | 6846 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 79 | 97% |
| sheldor.micro.PointInLineRRAL 1.0 | 18 | 100% |
| sanyi.mikrobi.Roberto 1.0 | 18 | 94% |
| co.edu.usb.rc.LidisTron 1.0 | 13 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 100% |
| pa.Improved 1.0 | 1 | 100% |

Hadur died in 8 of 140 rounds, at a mean tick of 954. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 4 | 50% | 75 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 13% | 28 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 13% | 16 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 13% | 10 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 13% | 6 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 3 |
| pa.Improved 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 133 rounds): 84023 melee ticks, 40075 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 20 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 16 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 23912 sent, 21125 reached their opponent, 5147 virtual hits (24.4% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 90 over 4 battles (22.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.9 | 103 / 140 | 1.73 | 20.8% | 23145 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.8% | 103 |
| kawigi.micro.Shiz 1.1 | 2.3 | 14.2% | 13 |
| emp.Yngwie 1.11 | 3.3 | 12.3% | 13 |
| mld.DustBunny 3.8 | 3.5 | 12.5% | 3 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.4% | 1 |
| kawigi.robot.Girl 1.2 | 6.0 | 9.0% | 7 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.1% | 0 |
| lambdaxy.TBot 0.1 | 7.5 | 6.1% | 0 |
| divineomega.TrialBot 0.003 | 9.0 | 4.7% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 91.4 | 25 / 35 | 5699 |
| 2 | 1 | 71.3 | 92.1 | 27 / 35 | 5705 |
| 3 | 1 | 72.1 | 92.1 | 27 / 35 | 6097 |
| 4 | 1 | 70.9 | 92.1 | 24 / 35 | 5644 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 42 | 95% |
| kawigi.micro.Shiz 1.1 | 25 | 92% |
| mld.DustBunny 3.8 | 21 | 100% |
| kawigi.robot.Girl 1.2 | 10 | 80% |
| cb.nano.Insomnia 1.0 | 8 | 100% |
| divineomega.TrialBot 0.003 | 2 | 100% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |

Hadur died in 37 of 140 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 15 | 41% | 60 |
| kawigi.robot.Girl 1.2 | 7 | 19% | 13 |
| mld.DustBunny 3.8 | 6 | 16% | 25 |
| kawigi.micro.Shiz 1.1 | 5 | 14% | 26 |
| cb.nano.Insomnia 1.0 | 3 | 8% | 6 |
| Grystrion.TrackerWO 1.0 | 1 | 3% | 2 |
| divineomega.TrialBot 0.003 | 0 | 0% | 8 |

Posture (Hadur's M records, 132 rounds): 107511 melee ticks, 41268 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 66 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 34549 sent, 31278 reached their opponent, 4777 virtual hits (15.3% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 90 over 4 battles (22.5 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 90.8 | 102 / 140 | 1.83 | 20.7% | 23403 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.7% | 102 |
| gh.Griezel 0.5.2 | 2.0 | 16.0% | 19 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 14.3% | 5 |
| techdude.forest.FlamingForest 1.1 | 4.0 | 10.6% | 12 |
| bvh.fnr.Fenrir 0.36l | 5.3 | 9.4% | 1 |
| tvv.nano.Polaris 1.2 | 6.0 | 7.9% | 0 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.0% | 0 |
| asd.Cthulhu 1.3 | 8.5 | 5.0% | 0 |
| repositorio.NanoStep 1.0 | 9.0 | 4.9% | 1 |
| divineomega.DivineBot 1.9.4.5 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.1 | 26 / 35 | 5720 |
| 2 | 1 | 72.5 | 93.3 | 28 / 35 | 6394 |
| 3 | 1 | 70.9 | 89.8 | 24 / 35 | 5708 |
| 4 | 1 | 70.3 | 87.9 | 24 / 35 | 5581 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 63 | 87% |
| techdude.forest.FlamingForest 1.1 | 19 | 95% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 16 | 88% |
| tvv.nano.Polaris 1.2 | 8 | 100% |
| stelo.IntrinsicVolatility 1.4 | 5 | 100% |
| bvh.fnr.Fenrir 0.36l | 2 | 100% |

Hadur died in 38 of 140 rounds, at a mean tick of 929. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 11 | 29% | 66 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 9 | 24% | 19 |
| bvh.fnr.Fenrir 0.36l | 8 | 21% | 13 |
| techdude.forest.FlamingForest 1.1 | 5 | 13% | 25 |
| stelo.IntrinsicVolatility 1.4 | 3 | 8% | 7 |
| tvv.nano.Polaris 1.2 | 1 | 3% | 4 |
| asd.Cthulhu 1.3 | 1 | 3% | 1 |
| divineomega.DivineBot 1.9.4.5 | 0 | 0% | 3 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 132 rounds): 109844 melee ticks, 53188 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 72 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 35213 sent, 31979 reached their opponent, 5080 virtual hits (15.9% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 91 over 4 battles (22.8 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 91.9 | 98 / 140 | 1.73 | 21.2% | 25539 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.2% | 98 |
| cx.BlestPain 1.41 | 2.5 | 13.1% | 18 |
| et.Predator 1.8 | 3.3 | 12.5% | 10 |
| oog.melee.Mercutio 1.0 | 3.3 | 12.5% | 10 |
| ahf.NanoAndrew .4 | 5.8 | 9.4% | 0 |
| nic.Nicator 2.4 | 6.0 | 9.0% | 1 |
| maribo.melee.BMV 0.1 | 6.3 | 8.9% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.7% | 0 |
| tex.Longbot 0.4 | 8.8 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 89.5 | 24 / 35 | 6385 |
| 2 | 1 | 73.1 | 94.0 | 27 / 35 | 6967 |
| 3 | 1 | 70.4 | 90.8 | 20 / 35 | 5795 |
| 4 | 1 | 72.1 | 93.3 | 27 / 35 | 6392 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cx.BlestPain 1.41 | 42 | 81% |
| oog.melee.Mercutio 1.0 | 36 | 86% |
| et.Predator 1.8 | 25 | 84% |
| ahf.NanoAndrew .4 | 5 | 100% |
| maribo.melee.BMV 0.1 | 3 | 67% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 100% |
| nic.Nicator 2.4 | 2 | 100% |

Hadur died in 43 of 140 rounds, at a mean tick of 987. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cx.BlestPain 1.41 | 15 | 35% | 54 |
| et.Predator 1.8 | 10 | 23% | 27 |
| oog.melee.Mercutio 1.0 | 8 | 19% | 33 |
| ahf.NanoAndrew .4 | 6 | 14% | 10 |
| maribo.melee.BMV 0.1 | 2 | 5% | 4 |
| tex.Longbot 0.4 | 2 | 5% | 3 |
| nic.Nicator 2.4 | 0 | 0% | 5 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 3 |

Posture (Hadur's M records, 134 rounds): 104400 melee ticks, 86902 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 40 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 34085 sent, 30886 reached their opponent, 6434 virtual hits (20.8% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 212 over 4 battles (53.0 per battle, most in one battle 138). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 93.5 | 109 / 140 | 1.52 | 23.0% | 20277 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.0% | 109 |
| uji.DBH 1.1 | 2.5 | 13.3% | 4 |
| agd.Mooserwirt2 2.7 | 2.5 | 13.7% | 9 |
| sigterm.Sigterm 1.0 | 5.0 | 9.9% | 6 |
| spinnercat.Robovirus 2.718 | 5.0 | 10.0% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 6.0 | 8.7% | 5 |
| ratosh.Nobo 0.21 | 6.0 | 9.5% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.3 | 6.2% | 1 |
| stelo.WangRobot 1.0 | 8.8 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 97.5 | 32 / 35 | 5633 |
| 2 | 1 | 69.8 | 91.1 | 23 / 35 | 4774 |
| 3 | 1 | 70.5 | 91.8 | 27 / 35 | 4911 |
| 4 | 1 | 71.0 | 93.6 | 27 / 35 | 4959 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 40 | 95% |
| agd.Mooserwirt2 2.7 | 26 | 85% |
| sigterm.Sigterm 1.0 | 24 | 100% |
| spinnercat.Robovirus 2.718 | 8 | 88% |
| kawigi.mini.Fhqwhgads 1.1 | 8 | 50% |
| ratosh.Nobo 0.21 | 8 | 88% |
| stelo.WangRobot 1.0 | 5 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 32 of 140 rounds, at a mean tick of 779. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 11 | 34% | 33 |
| kawigi.mini.Fhqwhgads 1.1 | 5 | 16% | 15 |
| uji.DBH 1.1 | 4 | 13% | 34 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 13% | 9 |
| ratosh.Nobo 0.21 | 3 | 9% | 12 |
| sigterm.Sigterm 1.0 | 2 | 6% | 18 |
| spinnercat.Robovirus 2.718 | 2 | 6% | 13 |
| stelo.WangRobot 1.0 | 0 | 0% | 5 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 133 rounds): 85335 melee ticks, 33688 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 53 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 53 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 25931 sent, 22979 reached their opponent, 4865 virtual hits (21.2% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 95 over 4 battles (23.8 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 99.0 | 136 / 140 | 1.09 | 23.1% | 26202 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.1% | 136 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.7% | 3 |
| mld.Infinity 2.2 | 3.5 | 11.9% | 1 |
| krillr.mini.JointStrike 2.0.0 | 3.8 | 11.8% | 0 |
| erdnis.Rover 0.3 | 4.8 | 10.7% | 0 |
| patson.PatsonTestBot 1.0 | 6.0 | 8.3% | 0 |
| mbh.Mbh 0.1 | 7.5 | 7.1% | 0 |
| pac.ABC 2.1 | 7.8 | 6.4% | 0 |
| pbg.R2D2 1.0 | 8.8 | 5.0% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 98.7 | 34 / 35 | 6985 |
| 2 | 1 | 74.4 | 99.7 | 34 / 35 | 6618 |
| 3 | 1 | 73.9 | 99.4 | 34 / 35 | 6227 |
| 4 | 1 | 73.9 | 98.1 | 34 / 35 | 6372 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 85 | 99% |
| krillr.mini.JointStrike 2.0.0 | 15 | 100% |
| erdnis.Rover 0.3 | 14 | 100% |
| mld.Infinity 2.2 | 13 | 100% |
| patson.PatsonTestBot 1.0 | 5 | 100% |
| pac.ABC 2.1 | 4 | 100% |
| pbg.R2D2 1.0 | 1 | 100% |

Hadur died in 4 of 140 rounds, at a mean tick of 656. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 2 | 50% | 47 |
| patson.PatsonTestBot 1.0 | 1 | 25% | 16 |
| erdnis.Rover 0.3 | 1 | 25% | 15 |
| krillr.mini.JointStrike 2.0.0 | 0 | 0% | 24 |
| mld.Infinity 2.2 | 0 | 0% | 16 |
| pac.ABC 2.1 | 0 | 0% | 6 |
| pbg.R2D2 1.0 | 0 | 0% | 4 |
| mbh.Mbh 0.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 132 rounds): 81273 melee ticks, 31889 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 47 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 27015 sent, 23853 reached their opponent, 5232 virtual hits (21.9% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 62 over 4 battles (15.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.7 | 97 / 140 | 1.48 | 21.7% | 25711 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.7% | 97 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.8% | 24 |
| catcat20.Rabbit 0.001 | 3.3 | 12.1% | 16 |
| fwb.Nine 1.0.1 | 4.3 | 10.2% | 3 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 9.8% | 0 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.7% | 0 |
| bayen.nut.Squirrel 1.615 | 7.5 | 6.7% | 0 |
| djdjdj.NanoSkunk10 1.0 | 7.8 | 6.1% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.8 | 5.4% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 94.6 | 24 / 35 | 6575 |
| 2 | 1 | 71.9 | 94.0 | 24 / 35 | 6011 |
| 3 | 1 | 72.5 | 95.6 | 23 / 35 | 6637 |
| 4 | 1 | 72.3 | 94.6 | 26 / 35 | 6488 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 65 | 80% |
| catcat20.Rabbit 0.001 | 27 | 63% |
| fwb.Nine 1.0.1 | 22 | 91% |
| m3thos.mini.Eva01 0.5.5 | 4 | 100% |
| nz.jdc.nano.GridFu 1.0 | 3 | 100% |
| bayen.nut.Squirrel 1.615 | 1 | 100% |

Hadur died in 43 of 140 rounds, at a mean tick of 1075. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 23 | 53% | 67 |
| catcat20.Rabbit 0.001 | 13 | 30% | 37 |
| fwb.Nine 1.0.1 | 3 | 7% | 12 |
| bayen.nut.Squirrel 1.615 | 3 | 7% | 4 |
| ntc.ControlledChaos 1.1.4 | 1 | 2% | 2 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 9 |
| nz.jdc.nano.GridFu 1.0 | 0 | 0% | 5 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 3 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 134 rounds): 107695 melee ticks, 43339 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 25 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 33205 sent, 30030 reached their opponent, 6530 virtual hits (21.7% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 66 over 4 battles (16.5 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.2 | 110 / 140 | 1.43 | 21.9% | 25279 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.9% | 110 |
| eem.EvBot v4.6.16 | 2.0 | 15.8% | 24 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.6% | 1 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.8% | 2 |
| eld.Hmm 1.0 | 5.0 | 8.6% | 3 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.6% | 0 |
| fire219.CatBot 1.0 | 7.3 | 6.2% | 0 |
| el.JumpShoot 0.2 | 8.5 | 5.2% | 0 |
| PSW.Relentless 0.1 | 8.8 | 5.2% | 0 |
| arthord.MannyPacquiao Beta | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 93.7 | 24 / 35 | 6047 |
| 2 | 1 | 72.7 | 94.3 | 28 / 35 | 6448 |
| 3 | 1 | 73.4 | 96.8 | 28 / 35 | 6420 |
| 4 | 1 | 73.0 | 96.2 | 30 / 35 | 6364 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 85 | 88% |
| cf.RiO.RiOx 4.2.1 | 15 | 87% |
| dummy.mini.Scimitar 1.01 | 14 | 100% |
| eld.Hmm 1.0 | 9 | 89% |

Hadur died in 30 of 140 rounds, at a mean tick of 1081. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 14 | 47% | 70 |
| dummy.mini.Scimitar 1.01 | 9 | 30% | 34 |
| cf.RiO.RiOx 4.2.1 | 3 | 10% | 11 |
| eld.Hmm 1.0 | 2 | 7% | 14 |
| arthord.MannyPacquiao Beta | 1 | 3% | 1 |
| PSW.Relentless 0.1 | 1 | 3% | 1 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 6 |
| el.JumpShoot 0.2 | 0 | 0% | 2 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 136 rounds): 119099 melee ticks, 66594 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 48 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 33902 sent, 30685 reached their opponent, 4847 virtual hits (15.8% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 166 over 4 battles (41.5 per battle, most in one battle 125). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 87.2 | 69 / 140 | 2.02 | 20.1% | 17855 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.1% | 69 |
| pe.SandboxDT 2.71m | 2.3 | 17.1% | 38 |
| kvk.HebusLeTroll 0.35 | 2.8 | 15.5% | 21 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.4% | 9 |
| bigpete.Stewie 1.0 | 5.0 | 11.4% | 3 |
| yk.JahRoslav 1.1 | 6.3 | 6.6% | 0 |
| tad.Dalek98 0.98 | 7.3 | 6.1% | 0 |
| gg.Squaraus 0.6 | 7.5 | 5.9% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 87.5 | 17 / 35 | 4834 |
| 2 | 1 | 68.3 | 84.3 | 18 / 35 | 4601 |
| 3 | 1 | 68.7 | 88.9 | 18 / 35 | 4474 |
| 4 | 1 | 67.7 | 88.2 | 16 / 35 | 3946 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 41 | 68% |
| kvk.HebusLeTroll 0.35 | 29 | 66% |
| jlm.javaDisturbance 0.59 | 24 | 71% |
| bigpete.Stewie 1.0 | 5 | 100% |

Hadur died in 72 of 140 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 25 | 35% | 55 |
| kvk.HebusLeTroll 0.35 | 23 | 32% | 39 |
| jlm.javaDisturbance 0.59 | 17 | 24% | 30 |
| bigpete.Stewie 1.0 | 4 | 6% | 10 |
| tad.Dalek98 0.98 | 2 | 3% | 2 |
| gg.Squaraus 0.6 | 0 | 0% | 3 |
| yk.JahRoslav 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 138 rounds): 102629 melee ticks, 39925 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (138 rounds): longest scan gap while four or more were alive 26 ticks (138 rounds over 8); rounds whose longest gap at any count was over 8: 138; robots dropped as dead without a death event: 0.

Targeting waves (138 rounds): 30365 sent, 27318 reached their opponent, 3489 virtual hits (12.8% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 72 over 4 battles (18.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 98.0 | 122 / 140 | 1.18 | 22.8% | 26726 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.8% | 122 |
| pe.SandboxLump 1.52 | 2.0 | 16.1% | 13 |
| cre.Karolos 0.32 | 3.0 | 13.7% | 5 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 10.0% | 0 |
| stelo.RamTrackSurfer 1.2 | 4.8 | 9.1% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.3 | 8.2% | 0 |
| cw.megas.Blade 0.8 | 7.0 | 8.2% | 0 |
| sample.Walls 1.0 | 7.8 | 7.4% | 0 |
| rrh.Iwillfindyou 2.0 | 9.5 | 2.4% | 0 |
| cli.WasteOfAmmo 1.0 | 9.5 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 99.0 | 33 / 35 | 7173 |
| 2 | 1 | 73.0 | 95.6 | 25 / 35 | 6314 |
| 3 | 1 | 74.3 | 98.4 | 31 / 35 | 6660 |
| 4 | 1 | 74.2 | 99.0 | 33 / 35 | 6579 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 71 | 86% |
| cre.Karolos 0.32 | 38 | 97% |
| stelo.AreaTargetingBot 1.1 | 10 | 100% |
| stelo.RamTrackSurfer 1.2 | 5 | 100% |
| sample.Walls 1.0 | 4 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 3 | 100% |
| cw.megas.Blade 0.8 | 2 | 100% |

Hadur died in 18 of 140 rounds, at a mean tick of 833. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 10 | 56% | 56 |
| cre.Karolos 0.32 | 8 | 44% | 43 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 16 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 9 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 5 |
| cw.megas.Blade 0.8 | 0 | 0% | 4 |
| sample.Walls 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 133 rounds): 81182 melee ticks, 34592 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 40 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 25178 sent, 21857 reached their opponent, 6186 virtual hits (28.3% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 61 over 4 battles (15.3 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 86.0 | 64 / 140 | 2.26 | 17.9% | 17784 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 17.9% | 64 |
| rz.GlowBlowMelee 1.4 | 2.5 | 14.0% | 21 |
| davidalves.Phoenix 0.54 | 3.0 | 13.9% | 28 |
| florent.XSeries.X2 0.12 | 3.5 | 12.8% | 17 |
| pedersen.Ugluk 1.1.1 | 5.3 | 11.1% | 9 |
| oog.melee.Corsair 1.0 | 5.8 | 9.5% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.5 | 5.9% | 0 |
| lunchie.Lunchbox 0.93 | 7.8 | 5.7% | 1 |
| as.FrankTheTank 1.3 | 9.0 | 5.0% | 0 |
| evd.X1 0.01 | 9.8 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 87.6 | 18 / 35 | 4795 |
| 2 | 1 | 66.5 | 84.1 | 14 / 35 | 4252 |
| 3 | 1 | 67.9 | 87.6 | 18 / 35 | 4249 |
| 4 | 1 | 67.3 | 84.8 | 14 / 35 | 4488 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.Phoenix 0.54 | 31 | 65% |
| rz.GlowBlowMelee 1.4 | 26 | 81% |
| florent.XSeries.X2 0.12 | 20 | 60% |
| pedersen.Ugluk 1.1.1 | 12 | 58% |
| oog.melee.Corsair 1.0 | 4 | 50% |
| stelo.SoJNanoMelee 1.1 | 2 | 100% |

Hadur died in 77 of 140 rounds, at a mean tick of 811. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.Phoenix 0.54 | 19 | 25% | 39 |
| rz.GlowBlowMelee 1.4 | 18 | 23% | 37 |
| florent.XSeries.X2 0.12 | 16 | 21% | 29 |
| pedersen.Ugluk 1.1.1 | 11 | 14% | 15 |
| oog.melee.Corsair 1.0 | 7 | 9% | 10 |
| lunchie.Lunchbox 0.93 | 2 | 3% | 4 |
| as.FrankTheTank 1.3 | 2 | 3% | 2 |
| stelo.SoJNanoMelee 1.1 | 1 | 1% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 134 rounds): 92288 melee ticks, 39015 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 42 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 30013 sent, 26591 reached their opponent, 4488 virtual hits (16.9% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 69 over 4 battles (17.3 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.8 | 99 / 140 | 1.83 | 19.6% | 17548 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.6% | 99 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 14.0% | 10 |
| voidious.micro.BlitzBat 1.05 | 2.8 | 13.0% | 6 |
| jdw.Hurricane 1.4 | 4.0 | 11.6% | 12 |
| gre.svman4.Morfeas 1.4.1 | 5.3 | 9.6% | 7 |
| ds.Oo 2.2 | 5.8 | 8.9% | 2 |
| awesomeness.Elite 1.0 | 7.8 | 7.0% | 3 |
| adt.Ar2 1.1 | 8.0 | 7.0% | 0 |
| gjr.Cephalosporin 0.1 | 8.3 | 6.0% | 1 |
| amk.ChumbaMini 0.2 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 91.7 | 22 / 35 | 4473 |
| 2 | 1 | 70.2 | 92.1 | 25 / 35 | 4397 |
| 3 | 1 | 70.6 | 91.1 | 27 / 35 | 4690 |
| 4 | 1 | 68.7 | 88.3 | 25 / 35 | 3988 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 41 | 93% |
| voidious.micro.BlitzBat 1.05 | 34 | 97% |
| jdw.Hurricane 1.4 | 17 | 76% |
| ds.Oo 2.2 | 6 | 83% |
| awesomeness.Elite 1.0 | 5 | 60% |
| gre.svman4.Morfeas 1.4.1 | 4 | 75% |
| gjr.Cephalosporin 0.1 | 3 | 67% |
| adt.Ar2 1.1 | 2 | 100% |

Hadur died in 41 of 140 rounds, at a mean tick of 634. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 10 | 24% | 39 |
| voidious.micro.BlitzBat 1.05 | 7 | 17% | 32 |
| jdw.Hurricane 1.4 | 7 | 17% | 28 |
| gre.svman4.Morfeas 1.4.1 | 6 | 15% | 10 |
| ds.Oo 2.2 | 4 | 10% | 11 |
| adt.Ar2 1.1 | 3 | 7% | 6 |
| gjr.Cephalosporin 0.1 | 2 | 5% | 7 |
| awesomeness.Elite 1.0 | 2 | 5% | 6 |

Posture (Hadur's M records, 134 rounds): 82338 melee ticks, 23555 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 33 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 28477 sent, 25261 reached their opponent, 3923 virtual hits (15.5% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 201 over 4 battles (50.3 per battle, most in one battle 145). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 92.4 | 99 / 140 | 1.69 | 21.4% | 27525 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.4% | 99 |
| ak.Fermat 2.0 | 2.0 | 15.1% | 13 |
| lrem.Spectre 0.4.4 | 3.5 | 12.5% | 10 |
| shu.nitro.LENIN .T34 | 4.0 | 11.3% | 9 |
| js.PinBall 1.6 | 5.3 | 10.4% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 5.3 | 10.2% | 4 |
| gh.mini.GrubbmOne 1.0 | 7.0 | 7.6% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 8.0 | 6.3% | 2 |
| sample.SpinBot 1.0 | 9.0 | 3.6% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 92.7 | 26 / 35 | 6329 |
| 2 | 1 | 72.9 | 92.7 | 25 / 35 | 7143 |
| 3 | 1 | 72.9 | 94.9 | 25 / 35 | 6857 |
| 4 | 1 | 72.4 | 89.2 | 23 / 35 | 7196 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 47 | 83% |
| shu.nitro.LENIN .T34 | 24 | 96% |
| lrem.Spectre 0.4.4 | 23 | 87% |
| jaybot.adv.bots.JayBot 2.0 | 10 | 90% |
| js.PinBall 1.6 | 5 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 67% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 42 of 140 rounds, at a mean tick of 920. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 21 | 50% | 54 |
| lrem.Spectre 0.4.4 | 6 | 14% | 23 |
| shu.nitro.LENIN .T34 | 5 | 12% | 31 |
| jaybot.adv.bots.JayBot 2.0 | 5 | 12% | 17 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 5% | 3 |
| js.PinBall 1.6 | 1 | 2% | 9 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 104133 melee ticks, 33926 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 84 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 84 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 32814 sent, 29568 reached their opponent, 6785 virtual hits (22.9% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 76 over 4 battles (19.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 87.9 | 102 / 140 | 2.09 | 20.2% | 22978 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.2% | 102 |
| mk.Alpha 0.2.1 | 2.3 | 13.2% | 16 |
| EH.Eagle 1.0.6 | 2.8 | 11.4% | 2 |
| sheldor.melee.nano.TestMelee 0.1 | 4.8 | 9.3% | 4 |
| wee.Gem 1.8.4 | 4.8 | 9.9% | 7 |
| joe.ADinosaur 1.0 | 6.5 | 8.4% | 4 |
| techdude.kombat.FlamingKombat 1.5 | 6.8 | 8.4% | 3 |
| throxbot.ThroxBot 0.1 | 8.0 | 7.8% | 2 |
| caimano.Furia_Ceca 0.22 | 8.5 | 7.0% | 0 |
| cs.Grudge 1.0 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 64.8 | 68.6 | 16 / 35 | 5530 |
| 2 | 1 | 70.1 | 90.5 | 24 / 35 | 5480 |
| 3 | 1 | 71.6 | 94.6 | 30 / 35 | 5682 |
| 4 | 1 | 73.0 | 98.1 | 32 / 35 | 6286 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 56 | 91% |
| EH.Eagle 1.0.6 | 24 | 96% |
| wee.Gem 1.8.4 | 9 | 78% |
| techdude.kombat.FlamingKombat 1.5 | 7 | 86% |
| caimano.Furia_Ceca 0.22 | 5 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 100% |
| throxbot.ThroxBot 0.1 | 4 | 100% |
| joe.ADinosaur 1.0 | 1 | 100% |

Hadur died in 38 of 140 rounds, at a mean tick of 607. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 9 | 24% | 49 |
| EH.Eagle 1.0.6 | 5 | 13% | 25 |
| joe.ADinosaur 1.0 | 5 | 13% | 7 |
| sheldor.melee.nano.TestMelee 0.1 | 4 | 11% | 14 |
| cs.Grudge 1.0 | 4 | 11% | 6 |
| throxbot.ThroxBot 0.1 | 3 | 8% | 12 |
| wee.Gem 1.8.4 | 3 | 8% | 11 |
| caimano.Furia_Ceca 0.22 | 3 | 8% | 8 |
| techdude.kombat.FlamingKombat 1.5 | 2 | 5% | 8 |

Posture (Hadur's M records, 133 rounds): 82834 melee ticks, 25851 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 63 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 26318 sent, 23176 reached their opponent, 5969 virtual hits (25.8% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 65 over 4 battles (16.3 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 91.7 | 97 / 140 | 1.74 | 19.5% | 17619 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.5% | 97 |
| kid.test.NightFox .2 | 2.0 | 14.2% | 16 |
| uji.Antique 1.0 | 3.0 | 12.4% | 17 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.7% | 3 |
| qohnil.blot.BlotBot 3.61 | 4.8 | 10.0% | 4 |
| ahr.ice.Ice 1.0.2 | 6.0 | 8.7% | 3 |
| amk.ChumbaWumba 0.3 | 6.8 | 7.2% | 0 |
| matt.advanced.Katana 1.0 | 8.0 | 6.6% | 0 |
| stelo.Lifestealer 1.0 | 9.5 | 5.4% | 0 |
| stelo.PianistNano 1.2 | 9.5 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 86.7 | 19 / 35 | 4283 |
| 2 | 1 | 71.3 | 96.5 | 30 / 35 | 4861 |
| 3 | 1 | 70.6 | 95.6 | 28 / 35 | 4503 |
| 4 | 1 | 67.3 | 88.3 | 20 / 35 | 3972 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 45 | 84% |
| uji.Antique 1.0 | 39 | 85% |
| qohnil.blot.BlotBot 3.61 | 10 | 80% |
| pfvicm.Sobieski 7.2.3b | 7 | 71% |
| ahr.ice.Ice 1.0.2 | 5 | 100% |
| matt.advanced.Katana 1.0 | 4 | 100% |
| amk.ChumbaWumba 0.3 | 3 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 43 of 140 rounds, at a mean tick of 696. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 14 | 33% | 41 |
| kid.test.NightFox .2 | 9 | 21% | 32 |
| pfvicm.Sobieski 7.2.3b | 7 | 16% | 14 |
| ahr.ice.Ice 1.0.2 | 4 | 9% | 9 |
| amk.ChumbaWumba 0.3 | 3 | 7% | 13 |
| qohnil.blot.BlotBot 3.61 | 2 | 5% | 19 |
| matt.advanced.Katana 1.0 | 2 | 5% | 4 |
| stelo.Lifestealer 1.0 | 2 | 5% | 4 |
| stelo.PianistNano 1.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 133 rounds): 85868 melee ticks, 24358 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 50 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 28741 sent, 25396 reached their opponent, 3563 virtual hits (14.0% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 165 over 4 battles (41.3 per battle, most in one battle 118). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.0 | 81 / 140 | 1.90 | 19.9% | 20415 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.9% | 81 |
| deewiant.Anomaly 0.2 | 2.5 | 14.9% | 25 |
| zyx.mega.YersiniaPestis 3.1 | 2.8 | 14.4% | 21 |
| myl.micro.Troodon 1.10 | 3.8 | 12.4% | 3 |
| jok.PheonixM 0.1.2 | 5.0 | 10.9% | 9 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.4% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.0 | 6.1% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.4% | 1 |
| ap.Frederick 1.1 | 9.3 | 4.1% | 0 |
| jangs.ns51 1.0 | 9.8 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 89.2 | 18 / 35 | 4990 |
| 2 | 1 | 72.1 | 91.7 | 26 / 35 | 5780 |
| 3 | 1 | 69.2 | 89.2 | 17 / 35 | 4635 |
| 4 | 1 | 70.4 | 89.8 | 20 / 35 | 5010 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 45 | 64% |
| zyx.mega.YersiniaPestis 3.1 | 29 | 76% |
| myl.micro.Troodon 1.10 | 17 | 94% |
| jok.PheonixM 0.1.2 | 14 | 71% |
| DBall.Anarchy 0.1 | 2 | 100% |
| ap.Frederick 1.1 | 2 | 100% |

Hadur died in 62 of 140 rounds, at a mean tick of 1058. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 28 | 45% | 57 |
| zyx.mega.YersiniaPestis 3.1 | 19 | 31% | 41 |
| jok.PheonixM 0.1.2 | 8 | 13% | 20 |
| myl.micro.Troodon 1.10 | 3 | 5% | 15 |
| ph.melee.ArcherME 0.3 | 2 | 3% | 2 |
| jangs.ns51 1.0 | 1 | 2% | 3 |
| DBall.Anarchy 0.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 137 rounds): 114055 melee ticks, 47862 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 64 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 35789 sent, 32414 reached their opponent, 4622 virtual hits (14.3% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 4 battles (68.3 per battle, most in one battle 122). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 83.3 | 64 / 140 | 2.34 | 19.6% | 18387 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.6% | 64 |
| oog.melee.Capulet 1.2 | 2.8 | 14.4% | 21 |
| stelo.PastFuture 2.3.2 | 3.0 | 14.6% | 19 |
| darkcanuck.B26354 1.06 | 3.3 | 14.8% | 24 |
| intruder.PrairieWolf 2.61 | 5.0 | 10.3% | 5 |
| tripphippy.Alice 1.1 | 6.3 | 9.2% | 4 |
| ntc.Opposite 1.5 | 7.0 | 7.5% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.8 | 6.6% | 3 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.7 | 80.7 | 15 / 35 | 4675 |
| 2 | 1 | 68.1 | 85.4 | 18 / 35 | 4586 |
| 3 | 1 | 68.1 | 86.1 | 15 / 35 | 4633 |
| 4 | 1 | 66.7 | 81.1 | 16 / 35 | 4493 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Capulet 1.2 | 26 | 65% |
| darkcanuck.B26354 1.06 | 26 | 77% |
| stelo.PastFuture 2.3.2 | 20 | 60% |
| intruder.PrairieWolf 2.61 | 10 | 90% |
| tripphippy.Alice 1.1 | 4 | 50% |
| fowl3628800.LightningBolt 2.6.0 | 4 | 100% |

Hadur died in 78 of 140 rounds, at a mean tick of 899. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 22 | 28% | 38 |
| stelo.PastFuture 2.3.2 | 19 | 24% | 30 |
| oog.melee.Capulet 1.2 | 17 | 22% | 37 |
| tripphippy.Alice 1.1 | 10 | 13% | 12 |
| intruder.PrairieWolf 2.61 | 5 | 6% | 13 |
| ntc.Opposite 1.5 | 2 | 3% | 4 |
| fowl3628800.LightningBolt 2.6.0 | 1 | 1% | 5 |
| GarmBox.Anger 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 139 rounds): 109060 melee ticks, 36698 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (139 rounds): longest scan gap while four or more were alive 41 ticks (139 rounds over 8); rounds whose longest gap at any count was over 8: 139; robots dropped as dead without a death event: 0.

Targeting waves (139 rounds): 31602 sent, 28408 reached their opponent, 4714 virtual hits (16.6% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 181 over 4 battles (45.3 per battle, most in one battle 139). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 82.7 | 45 / 140 | 2.56 | 17.0% | 17190 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 17.8% | 58 |
| hadur117.Hadur 3.26aa | 1.8 | 17.0% | 45 |
| gh.mini.Griezel 0.2 | 3.5 | 13.3% | 25 |
| spinnercat.micro.Tyger 0.1 | 4.3 | 11.0% | 6 |
| d414.nano.Quantum 1.0.0 | 4.3 | 11.3% | 6 |
| gh.nano.Grofvuil 0.2 | 6.8 | 7.9% | 1 |
| timmit.nano.TimDog 0.33 | 7.3 | 6.4% | 0 |
| fm.mammillarias 1.3 | 8.3 | 5.3% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.3 | 5.4% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 81.6 | 9 / 35 | 4172 |
| 2 | 1 | 68.1 | 86.0 | 13 / 35 | 4626 |
| 3 | 2 | 66.3 | 82.5 | 12 / 35 | 4131 |
| 4 | 2 | 66.1 | 80.6 | 11 / 35 | 4261 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 38 | 58% |
| gh.mini.Griezel 0.2 | 21 | 52% |
| d414.nano.Quantum 1.0.0 | 7 | 71% |
| spinnercat.micro.Tyger 0.1 | 4 | 100% |
| gh.nano.Grofvuil 0.2 | 2 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 100% |

Hadur died in 96 of 140 rounds, at a mean tick of 861. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 42 | 44% | 59 |
| gh.mini.Griezel 0.2 | 24 | 25% | 36 |
| d414.nano.Quantum 1.0.0 | 12 | 13% | 20 |
| spinnercat.micro.Tyger 0.1 | 9 | 9% | 12 |
| gh.nano.Grofvuil 0.2 | 4 | 4% | 8 |
| timmit.nano.TimDog 0.33 | 3 | 3% | 4 |
| Gecko.ultimateGeckoBot 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 138 rounds): 105160 melee ticks, 24733 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (138 rounds): longest scan gap while four or more were alive 47 ticks (138 rounds over 8); rounds whose longest gap at any count was over 8: 138; robots dropped as dead without a death event: 0.

Targeting waves (138 rounds): 33354 sent, 29879 reached their opponent, 4574 virtual hits (15.3% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 202 over 4 battles (50.5 per battle, most in one battle 138). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 95.0 | 111 / 140 | 1.45 | 20.6% | 20350 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.6% | 111 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 13.6% | 10 |
| apc.botM 3.0 | 3.5 | 11.6% | 10 |
| lxx.ConceptA 0.8 | 4.3 | 10.4% | 1 |
| vjik.UnViolation 1.1 | 4.5 | 9.5% | 3 |
| bayen.UbaMicro 1.4 | 6.3 | 8.3% | 1 |
| panzer.Panzer 0.2 | 6.8 | 7.8% | 1 |
| yk.JahMicro 1.0 | 8.0 | 6.7% | 3 |
| conscience.Electron 1.3g | 8.8 | 6.4% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 96.8 | 30 / 35 | 5256 |
| 2 | 1 | 72.1 | 97.5 | 33 / 35 | 5513 |
| 3 | 1 | 69.4 | 94.0 | 24 / 35 | 4793 |
| 4 | 1 | 69.1 | 91.7 | 24 / 35 | 4788 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 58 | 93% |
| apc.botM 3.0 | 23 | 78% |
| vjik.UnViolation 1.1 | 17 | 88% |
| lxx.ConceptA 0.8 | 7 | 100% |
| panzer.Panzer 0.2 | 5 | 80% |
| bayen.UbaMicro 1.4 | 5 | 100% |
| yk.JahMicro 1.0 | 4 | 100% |
| donjezza.Jezza 1.0 | 3 | 100% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 31 of 140 rounds, at a mean tick of 722. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| apc.botM 3.0 | 8 | 26% | 29 |
| kawigi.sbf.FloodHT 0.9.2 | 6 | 19% | 51 |
| lxx.ConceptA 0.8 | 6 | 19% | 11 |
| bayen.UbaMicro 1.4 | 5 | 16% | 10 |
| vjik.UnViolation 1.1 | 2 | 6% | 23 |
| yk.JahMicro 1.0 | 2 | 6% | 5 |
| panzer.Panzer 0.2 | 1 | 3% | 6 |
| conscience.Electron 1.3g | 0 | 0% | 3 |
| donjezza.Jezza 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 134 rounds): 81770 melee ticks, 36978 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 32 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 27551 sent, 24173 reached their opponent, 4207 virtual hits (17.4% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 177 over 4 battles (44.3 per battle, most in one battle 122). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 89.8 | 92 / 140 | 1.92 | 20.0% | 20325 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.0% | 92 |
| maribo.Quester 0.3 | 2.0 | 15.7% | 23 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 12.6% | 10 |
| gre.svman4.Leonidas 1.3.2 | 4.5 | 11.1% | 6 |
| labg.Cataclysm 2.05 | 5.0 | 10.1% | 6 |
| baal.nano.N 1.42 | 5.5 | 9.6% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 7.0 | 7.6% | 3 |
| zyx.micro.Ant 1.1 | 8.3 | 5.2% | 0 |
| sanja.First 0.1 | 8.8 | 4.8% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 92.7 | 26 / 35 | 5390 |
| 2 | 1 | 70.7 | 91.1 | 23 / 35 | 5207 |
| 3 | 1 | 69.8 | 88.9 | 22 / 35 | 4760 |
| 4 | 1 | 69.6 | 86.3 | 21 / 35 | 4968 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 51 | 84% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 30 | 83% |
| gre.svman4.Leonidas 1.3.2 | 15 | 93% |
| labg.Cataclysm 2.05 | 7 | 86% |
| baal.nano.N 1.42 | 3 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 2 | 50% |

Hadur died in 50 of 140 rounds, at a mean tick of 964. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 16 | 32% | 57 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 8 | 16% | 31 |
| gre.svman4.Leonidas 1.3.2 | 8 | 16% | 18 |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 16% | 8 |
| labg.Cataclysm 2.05 | 5 | 10% | 13 |
| baal.nano.N 1.42 | 2 | 4% | 5 |
| zyx.micro.Ant 1.1 | 2 | 4% | 5 |
| sanja.First 0.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 133 rounds): 111281 melee ticks, 37721 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 49 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 35303 sent, 31970 reached their opponent, 4368 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 70 over 4 battles (17.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 91.3 | 82 / 140 | 1.79 | 19.9% | 22491 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.9% | 82 |
| kid.Gladiator .7.2 | 2.5 | 16.0% | 21 |
| stelo.Spread 0.9 | 2.5 | 15.5% | 28 |
| jcs.Seth 1.8 | 4.0 | 11.0% | 8 |
| cli.Dancer 1.1 | 5.5 | 9.4% | 0 |
| tcf.Reach 3 | 5.5 | 10.0% | 1 |
| ratosh.Wesco 1.4 | 7.0 | 7.3% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.9% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.4% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 86.7 | 17 / 35 | 4955 |
| 2 | 1 | 72.4 | 94.0 | 23 / 35 | 6107 |
| 3 | 1 | 69.8 | 89.2 | 17 / 35 | 5354 |
| 4 | 1 | 72.3 | 95.2 | 25 / 35 | 6075 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 44 | 64% |
| kid.Gladiator .7.2 | 44 | 80% |
| jcs.Seth 1.8 | 11 | 91% |
| tcf.Reach 3 | 6 | 100% |
| cli.Dancer 1.1 | 2 | 100% |
| ratosh.Wesco 1.4 | 1 | 100% |

Hadur died in 58 of 140 rounds, at a mean tick of 1095. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 22 | 38% | 53 |
| kid.Gladiator .7.2 | 22 | 38% | 48 |
| jcs.Seth 1.8 | 7 | 12% | 19 |
| cli.Dancer 1.1 | 3 | 5% | 5 |
| tcf.Reach 3 | 2 | 3% | 10 |
| ratosh.Wesco 1.4 | 2 | 3% | 5 |

Posture (Hadur's M records, 139 rounds): 116786 melee ticks, 60599 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (139 rounds): longest scan gap while four or more were alive 24 ticks (139 rounds over 8); rounds whose longest gap at any count was over 8: 139; robots dropped as dead without a death event: 0.

Targeting waves (139 rounds): 35067 sent, 31607 reached their opponent, 5004 virtual hits (15.8% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 54 over 4 battles (13.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 85.6 | 55 / 140 | 2.30 | 17.3% | 16454 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 18.4% | 70 |
| hadur117.Hadur 3.26aa | 2.0 | 17.3% | 55 |
| gh.mini.Gruwel 0.9 | 3.0 | 12.8% | 8 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.3 | 11.4% | 6 |
| rz.HawkOnFire 0.1 | 4.8 | 11.2% | 1 |
| wit.Chuliath 1.0 | 6.8 | 6.5% | 2 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.3% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.5 | 6.0% | 0 |
| dans.Cinnamon 1.2 | 9.3 | 5.3% | 0 |
| stelo.MyAgileRobot 0.2 | 9.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 86.7 | 13 / 35 | 4194 |
| 2 | 2 | 66.8 | 84.1 | 15 / 35 | 4162 |
| 3 | 2 | 66.5 | 86.3 | 13 / 35 | 3980 |
| 4 | 2 | 67.0 | 85.1 | 14 / 35 | 4118 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 61 | 49% |
| gh.mini.Gruwel 0.9 | 15 | 60% |
| dmh.robocode.robot.BlackDeath 9.2 | 12 | 92% |
| rz.HawkOnFire 0.1 | 5 | 100% |
| wit.Chuliath 1.0 | 2 | 0% |

Hadur died in 87 of 140 rounds, at a mean tick of 1000. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 51 | 59% | 78 |
| gh.mini.Gruwel 0.9 | 9 | 10% | 20 |
| dmh.robocode.robot.BlackDeath 9.2 | 9 | 10% | 17 |
| rz.HawkOnFire 0.1 | 9 | 10% | 14 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 5 | 6% | 6 |
| wit.Chuliath 1.0 | 2 | 2% | 2 |
| myl.nano.KomoriNinja 1.1 | 0 | 0% | 2 |
| dans.Cinnamon 1.2 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 134 rounds): 93856 melee ticks, 68832 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 25 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 29057 sent, 25774 reached their opponent, 3969 virtual hits (15.4% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 77 over 4 battles (19.3 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.8 | 111 / 140 | 1.46 | 21.8% | 23458 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.8% | 111 |
| bzdp.Pansy 2.1 | 2.5 | 12.1% | 4 |
| alpha.RainingFire 1.0 | 3.3 | 11.8% | 7 |
| bvh.micro.Freya 0.3 | 4.0 | 11.3% | 8 |
| mz.Cork 0.1 | 5.3 | 10.4% | 5 |
| m3thos.Eva02 0.7.1 | 6.0 | 9.3% | 3 |
| bvh.mini.Fenrir 0.39 | 6.0 | 9.9% | 2 |
| squidM.TentalceMeleeNano 1.1 | 8.5 | 5.0% | 0 |
| dl.BetterWalls 1.0 | 9.0 | 4.7% | 0 |
| sample.MyFirstRobot 1.0 | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 97.5 | 31 / 35 | 6006 |
| 2 | 1 | 72.4 | 93.3 | 28 / 35 | 6016 |
| 3 | 1 | 72.4 | 94.9 | 27 / 35 | 5958 |
| 4 | 1 | 71.5 | 93.7 | 25 / 35 | 5478 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 36 | 86% |
| bzdp.Pansy 2.1 | 34 | 91% |
| alpha.RainingFire 1.0 | 20 | 85% |
| mz.Cork 0.1 | 15 | 93% |
| bvh.mini.Fenrir 0.39 | 12 | 92% |
| m3thos.Eva02 0.7.1 | 8 | 63% |
| sample.MyFirstRobot 1.0 | 1 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 29 of 140 rounds, at a mean tick of 951. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 9 | 31% | 25 |
| bvh.micro.Freya 0.3 | 7 | 24% | 34 |
| m3thos.Eva02 0.7.1 | 5 | 17% | 14 |
| bzdp.Pansy 2.1 | 3 | 10% | 27 |
| bvh.mini.Fenrir 0.39 | 3 | 10% | 16 |
| mz.Cork 0.1 | 2 | 7% | 15 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 133 rounds): 97323 melee ticks, 34043 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 42 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 31964 sent, 28831 reached their opponent, 5463 virtual hits (18.9% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 114 over 4 battles (28.5 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 91.7 | 114 / 140 | 1.75 | 20.3% | 23914 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.3% | 114 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.5 | 10.7% | 5 |
| EBBU.Sim2 1.02 | 2.8 | 10.4% | 6 |
| stelo.UntouchableNano 1.3 | 4.8 | 9.2% | 2 |
| germ.TheMind .2 | 5.5 | 9.2% | 0 |
| agrach.Dalek 1.0 | 6.5 | 8.9% | 1 |
| lmk.ACPFinal 0.1 | 7.0 | 8.5% | 3 |
| mn.nano.perceptual.Impact 1.3.0 | 7.3 | 8.4% | 1 |
| mb.Beast 0.1 | 8.8 | 7.3% | 5 |
| skm.Ryubot 1.0 | 9.0 | 7.2% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 83.2 | 26 / 35 | 5460 |
| 2 | 1 | 71.1 | 95.6 | 32 / 35 | 6249 |
| 3 | 1 | 70.7 | 94.0 | 28 / 35 | 6374 |
| 4 | 1 | 69.9 | 94.0 | 28 / 35 | 5831 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 28 | 96% |
| lmk.ACPFinal 0.1 | 16 | 94% |
| EBBU.Sim2 1.02 | 16 | 88% |
| germ.TheMind .2 | 15 | 100% |
| agrach.Dalek 1.0 | 14 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 14 | 86% |
| skm.Ryubot 1.0 | 10 | 90% |
| mb.Beast 0.1 | 10 | 80% |

Hadur died in 28 of 140 rounds, at a mean tick of 494. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 6 | 21% | 26 |
| EBBU.Sim2 1.02 | 4 | 14% | 23 |
| lmk.ACPFinal 0.1 | 4 | 14% | 14 |
| mb.Beast 0.1 | 4 | 14% | 13 |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 14% | 7 |
| agrach.Dalek 1.0 | 3 | 11% | 23 |
| stelo.UntouchableNano 1.3 | 2 | 7% | 23 |
| skm.Ryubot 1.0 | 1 | 4% | 7 |
| germ.TheMind .2 | 0 | 0% | 4 |

Posture (Hadur's M records, 133 rounds): 64576 melee ticks, 18375 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 58 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 21082 sent, 18064 reached their opponent, 5006 virtual hits (27.7% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 90 over 4 battles (22.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.8 | 87 / 140 | 1.91 | 19.3% | 20136 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.3% | 87 |
| justin.Mallais 14.0 | 2.0 | 15.0% | 30 |
| bvh.mini.Freya 0.55 | 3.0 | 12.9% | 5 |
| cs.Wren 1.0 | 5.0 | 10.6% | 4 |
| bts.mega.Gnarly 1.4 | 5.0 | 10.8% | 10 |
| kdf.KoulDestroyer 1.0 | 5.3 | 9.9% | 3 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.8 | 8.0% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 6.0% | 1 |
| matt.UnderDark3 2.4.34 | 9.5 | 3.7% | 0 |
| bzdp.BoxCar 2.0 | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 92.1 | 22 / 35 | 5347 |
| 2 | 1 | 70.0 | 90.5 | 23 / 35 | 5051 |
| 3 | 1 | 68.3 | 88.6 | 19 / 35 | 4647 |
| 4 | 1 | 69.5 | 88.3 | 23 / 35 | 5091 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 47 | 77% |
| bts.mega.Gnarly 1.4 | 21 | 71% |
| bvh.mini.Freya 0.55 | 20 | 95% |
| cs.Wren 1.0 | 12 | 75% |
| kdf.KoulDestroyer 1.0 | 5 | 80% |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 0% |

Hadur died in 53 of 140 rounds, at a mean tick of 742. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 17 | 32% | 55 |
| bts.mega.Gnarly 1.4 | 11 | 21% | 25 |
| bvh.mini.Freya 0.55 | 8 | 15% | 18 |
| cs.Wren 1.0 | 6 | 11% | 17 |
| kdf.KoulDestroyer 1.0 | 5 | 9% | 12 |
| matt.UnderDark3 2.4.34 | 3 | 6% | 3 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 4% | 2 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 2% | 8 |

Posture (Hadur's M records, 133 rounds): 90742 melee ticks, 28223 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 41 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 28850 sent, 25475 reached their opponent, 5185 virtual hits (20.4% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 369 over 4 battles (92.3 per battle, most in one battle 131). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 93.6 | 103 / 140 | 1.51 | 23.1% | 23286 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.1% | 103 |
| bvh.fry.Freya 0.82 | 2.0 | 16.5% | 15 |
| az.Ololobot 0.2.4 | 3.0 | 13.6% | 19 |
| winamp32.micro.MicroMacro 1.0 | 5.0 | 9.0% | 1 |
| gimp.GimpBot 0.1 | 5.0 | 8.9% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 5.8 | 8.4% | 2 |
| apollokidd.ApolloKidd 0.9 | 6.3 | 8.3% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.4% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 95.7 | 26 / 35 | 5860 |
| 2 | 1 | 71.2 | 92.5 | 27 / 35 | 5779 |
| 3 | 1 | 71.0 | 90.4 | 22 / 35 | 6087 |
| 4 | 1 | 71.4 | 95.7 | 28 / 35 | 5560 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 53 | 79% |
| az.Ololobot 0.2.4 | 51 | 80% |
| winamp32.micro.MicroMacro 1.0 | 7 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 6 | 100% |
| gimp.GimpBot 0.1 | 5 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 40 of 140 rounds, at a mean tick of 1038. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fry.Freya 0.82 | 20 | 50% | 48 |
| az.Ololobot 0.2.4 | 12 | 30% | 57 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 5% | 10 |
| apollokidd.ApolloKidd 0.9 | 2 | 5% | 4 |
| winamp32.micro.MicroMacro 1.0 | 1 | 3% | 6 |
| gimp.GimpBot 0.1 | 0 | 0% | 9 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 3 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 100716 melee ticks, 60967 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 26 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 29563 sent, 26572 reached their opponent, 4809 virtual hits (18.1% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 84 over 4 battles (21.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 93.5 | 101 / 140 | 1.59 | 21.2% | 23096 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.2% | 101 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 15.2% | 23 |
| kano.gamma.KanoGamma 1.8 | 3.5 | 11.4% | 5 |
| mz.AntiGrav 1.0 | 3.5 | 11.4% | 3 |
| Polkwane.SmashMelee 1.0 | 5.0 | 10.3% | 3 |
| stelo.Randomness 1.0 | 6.5 | 8.9% | 3 |
| alpha.BlackIce 1.0 | 6.5 | 8.7% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.7% | 0 |
| sample.Corners 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 91.7 | 25 / 35 | 5647 |
| 2 | 1 | 72.8 | 95.6 | 26 / 35 | 6125 |
| 3 | 1 | 72.0 | 94.0 | 26 / 35 | 5761 |
| 4 | 1 | 71.5 | 92.7 | 24 / 35 | 5563 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 48 | 88% |
| kano.gamma.KanoGamma 1.8 | 20 | 90% |
| mz.AntiGrav 1.0 | 17 | 100% |
| Polkwane.SmashMelee 1.0 | 16 | 94% |
| stelo.Randomness 1.0 | 7 | 71% |
| alpha.BlackIce 1.0 | 4 | 75% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 39 of 140 rounds, at a mean tick of 847. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 12 | 31% | 43 |
| kano.gamma.KanoGamma 1.8 | 7 | 18% | 30 |
| mz.AntiGrav 1.0 | 6 | 15% | 21 |
| stelo.Randomness 1.0 | 6 | 15% | 16 |
| Polkwane.SmashMelee 1.0 | 4 | 10% | 14 |
| alpha.BlackIce 1.0 | 2 | 5% | 10 |
| amk.superstrike.SuperStrike 0.3 | 2 | 5% | 2 |
| sample.Corners 1.0 | 0 | 0% | 1 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 138 rounds): 104899 melee ticks, 33594 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (138 rounds): longest scan gap while four or more were alive 49 ticks (138 rounds over 8); rounds whose longest gap at any count was over 8: 138; robots dropped as dead without a death event: 0.

Targeting waves (138 rounds): 32919 sent, 29425 reached their opponent, 5790 virtual hits (19.7% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 52 over 4 battles (13.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 88.3 | 84 / 140 | 2.06 | 18.8% | 18399 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.8% | 84 |
| eem.EvBotNG v12.8 | 2.0 | 16.0% | 35 |
| ary.Swarm 1.1 | 3.3 | 13.0% | 7 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.4% | 4 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.4% | 4 |
| shrub.Silver v048 | 6.0 | 8.8% | 3 |
| zyx.nano.Ant 1.1 | 7.0 | 7.6% | 0 |
| stelo.Mirror 1.1 | 8.5 | 5.2% | 1 |
| jsal.Jsalbot 1.0 | 8.5 | 5.5% | 2 |
| acogdev.alpha 0.2 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 92.7 | 25 / 35 | 4839 |
| 2 | 1 | 68.0 | 86.0 | 18 / 35 | 4459 |
| 3 | 1 | 70.0 | 89.8 | 24 / 35 | 4956 |
| 4 | 1 | 67.6 | 84.4 | 17 / 35 | 4145 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 66 | 71% |
| ary.Swarm 1.1 | 21 | 86% |
| lessonz.robocode.Oz 0.5.0 | 16 | 88% |
| simonton.nano.MeleeSeed 1.8 | 4 | 100% |
| shrub.Silver v048 | 2 | 50% |

Hadur died in 56 of 140 rounds, at a mean tick of 977. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 29 | 52% | 79 |
| lessonz.robocode.Oz 0.5.0 | 10 | 18% | 22 |
| ary.Swarm 1.1 | 6 | 11% | 20 |
| simonton.nano.MeleeSeed 1.8 | 5 | 9% | 10 |
| shrub.Silver v048 | 2 | 4% | 4 |
| zyx.nano.Ant 1.1 | 2 | 4% | 2 |
| jsal.Jsalbot 1.0 | 1 | 2% | 2 |
| stelo.Mirror 1.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 133 rounds): 98559 melee ticks, 66795 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 42 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 31470 sent, 28110 reached their opponent, 4180 virtual hits (14.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 69 over 4 battles (17.3 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.4 | 108 / 140 | 1.59 | 21.3% | 25165 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.3% | 108 |
| wompi.Wallaby 5.1 | 2.3 | 14.6% | 13 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.3% | 6 |
| ara.Shera 0.88 | 3.8 | 12.8% | 12 |
| amz.NanoClone 1.41 | 5.3 | 7.9% | 1 |
| maribo.IotaCT 1.1 | 6.5 | 7.0% | 0 |
| dsw.StaticD 1.0 | 7.0 | 6.7% | 0 |
| stelo.MirrorMicro 1.0 | 7.3 | 6.2% | 0 |
| mme.NikeEnhanced 2.0 | 9.3 | 5.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 97.5 | 30 / 35 | 6762 |
| 2 | 1 | 72.4 | 95.2 | 29 / 35 | 6353 |
| 3 | 1 | 71.5 | 92.1 | 27 / 35 | 6138 |
| 4 | 1 | 70.4 | 88.9 | 22 / 35 | 5912 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 64 | 94% |
| maribo.mini.MiniQuester 0.1 | 35 | 91% |
| ara.Shera 0.88 | 16 | 81% |
| amz.NanoClone 1.41 | 2 | 100% |
| dsw.StaticD 1.0 | 1 | 100% |

Hadur died in 32 of 140 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 14 | 44% | 38 |
| wompi.Wallaby 5.1 | 9 | 28% | 53 |
| maribo.mini.MiniQuester 0.1 | 6 | 19% | 36 |
| amz.NanoClone 1.41 | 2 | 6% | 3 |
| dsw.StaticD 1.0 | 1 | 3% | 6 |
| maribo.IotaCT 1.1 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 136 rounds): 107924 melee ticks, 37055 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 25 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 33089 sent, 29824 reached their opponent, 5609 virtual hits (18.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 62 over 4 battles (15.5 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 80.6 | 41 / 140 | 2.75 | 16.6% | 17586 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.6% | 76 |
| hadur117.Hadur 3.26aa | 2.0 | 16.6% | 41 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.7% | 14 |
| dummy.micro.Sparrow 2.5 | 3.8 | 12.0% | 5 |
| wcsv.melee.EngineerMelee 0.1 | 5.3 | 10.7% | 2 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.4% | 3 |
| mz.NanoGod 2.02 | 7.0 | 8.0% | 0 |
| jab.DiamondStealer 5 | 7.8 | 7.2% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 79.0 | 11 / 35 | 4510 |
| 2 | 2 | 67.6 | 82.5 | 10 / 35 | 4401 |
| 3 | 2 | 67.5 | 82.9 | 12 / 35 | 4359 |
| 4 | 2 | 65.9 | 77.8 | 8 / 35 | 4316 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 52 | 42% |
| brainfade.melee.Dusk 0.44 | 15 | 73% |
| dummy.micro.Sparrow 2.5 | 5 | 80% |
| wcsv.melee.EngineerMelee 0.1 | 3 | 100% |
| Krabb.akim2.Akim2 1.1b | 1 | 0% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 99 of 140 rounds, at a mean tick of 1274. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 55 | 56% | 76 |
| brainfade.melee.Dusk 0.44 | 17 | 17% | 26 |
| wcsv.melee.EngineerMelee 0.1 | 11 | 11% | 14 |
| dummy.micro.Sparrow 2.5 | 8 | 8% | 14 |
| mz.NanoGod 2.02 | 5 | 5% | 6 |
| Krabb.akim2.Akim2 1.1b | 3 | 3% | 3 |
| jab.DiamondStealer 5 | 0 | 0% | 1 |

Posture (Hadur's M records, 137 rounds): 101488 melee ticks, 86020 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 39 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 31607 sent, 28187 reached their opponent, 4400 virtual hits (15.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 62 over 4 battles (15.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.2 | 117 / 140 | 1.43 | 22.3% | 25889 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.3% | 117 |
| stelo.Liblix 0.3.1 | 2.0 | 15.3% | 16 |
| tzu.TheArtOfWar 1.2 | 3.0 | 14.1% | 5 |
| jwirde.Gort 2.0 | 4.5 | 9.0% | 1 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.8 | 9.1% | 1 |
| disan.Chair 2.2.0 | 6.3 | 7.7% | 0 |
| wompi.Quokka 1.6 | 7.0 | 7.0% | 0 |
| stf.PanzerGeneral 0.1 | 7.5 | 6.8% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 4.4% | 0 |
| sample.Crazy 1.0 | 9.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 92.1 | 26 / 35 | 6302 |
| 2 | 1 | 73.2 | 96.5 | 28 / 35 | 6446 |
| 3 | 1 | 73.4 | 96.2 | 32 / 35 | 6465 |
| 4 | 1 | 73.6 | 96.2 | 31 / 35 | 6676 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 65 | 89% |
| tzu.TheArtOfWar 1.2 | 40 | 93% |
| jwirde.Gort 2.0 | 11 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 86% |
| disan.Chair 2.2.0 | 4 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 23 of 140 rounds, at a mean tick of 901. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 13 | 57% | 70 |
| tzu.TheArtOfWar 1.2 | 5 | 22% | 35 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 2 | 9% | 6 |
| jwirde.Gort 2.0 | 1 | 4% | 14 |
| amk.jointstrike.JointStrike 0.2 | 1 | 4% | 4 |
| stf.PanzerGeneral 0.1 | 1 | 4% | 1 |
| disan.Chair 2.2.0 | 0 | 0% | 5 |
| wompi.Quokka 1.6 | 0 | 0% | 4 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 99530 melee ticks, 38939 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 80 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 33355 sent, 30140 reached their opponent, 5989 virtual hits (19.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 81 over 4 battles (20.3 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 89.0 | 81 / 140 | 1.99 | 20.1% | 22404 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.1% | 81 |
| jje.BagPuss 1.2 | 2.3 | 11.9% | 4 |
| myl.nano.Graviton 1.10 | 3.3 | 11.9% | 7 |
| eem.IWillFireNoBullet v2.8 | 4.0 | 10.8% | 37 |
| sul.Lunar 1.1 | 5.0 | 9.9% | 6 |
| pez.mini.ChironexFleckeri 0.5 | 6.0 | 9.0% | 5 |
| fm.claire 1.7 | 6.8 | 9.0% | 0 |
| hvilela.HVilela 0.9 | 7.8 | 8.1% | 0 |
| wit.Deep7 2.0 | 9.3 | 4.9% | 1 |
| abud.ThirdRobo 1.0 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 85.7 | 17 / 35 | 5628 |
| 2 | 1 | 70.2 | 92.1 | 21 / 35 | 5494 |
| 3 | 1 | 69.7 | 88.3 | 23 / 35 | 5283 |
| 4 | 1 | 71.1 | 90.2 | 20 / 35 | 5999 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 44 | 55% |
| myl.nano.Graviton 1.10 | 20 | 90% |
| jje.BagPuss 1.2 | 17 | 100% |
| sul.Lunar 1.1 | 15 | 73% |
| pez.mini.ChironexFleckeri 0.5 | 7 | 71% |
| fm.claire 1.7 | 3 | 100% |
| wit.Deep7 2.0 | 2 | 100% |
| abud.ThirdRobo 1.0 | 1 | 100% |

Hadur died in 60 of 140 rounds, at a mean tick of 1610. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 24 | 40% | 0 |
| jje.BagPuss 1.2 | 11 | 18% | 41 |
| myl.nano.Graviton 1.10 | 9 | 15% | 29 |
| sul.Lunar 1.1 | 6 | 10% | 27 |
| pez.mini.ChironexFleckeri 0.5 | 4 | 7% | 10 |
| fm.claire 1.7 | 3 | 5% | 16 |
| hvilela.HVilela 0.9 | 3 | 5% | 11 |
| wit.Deep7 2.0 | 0 | 0% | 4 |
| abud.ThirdRobo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 134 rounds): 127322 melee ticks, 60592 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 41 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 38585 sent, 35371 reached their opponent, 4965 virtual hits (14.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 51 over 4 battles (12.8 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 86.4 | 54 / 140 | 2.22 | 17.4% | 17805 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.3 | 17.4% | 54 |
| rsalesc.melee.Medina 0.4.5 | 2.0 | 16.8% | 54 |
| kc.mini.Mirage 0.2 | 2.8 | 16.2% | 26 |
| mz.MicroSheep 1.0 | 4.5 | 10.1% | 2 |
| cx.Princess 1.0 | 4.8 | 9.9% | 4 |
| sadoner.killer 0.2 | 5.8 | 9.3% | 0 |
| arthord.NanoSatanMelee Beta | 7.3 | 6.8% | 0 |
| jeremyreeder.collective.Prophet 5 | 7.8 | 6.1% | 0 |
| kurios.DOSexe .9a | 9.0 | 4.5% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 87.3 | 16 / 35 | 4586 |
| 2 | 2 | 66.2 | 82.9 | 14 / 35 | 4356 |
| 3 | 1 | 67.2 | 85.7 | 10 / 35 | 4587 |
| 4 | 1 | 67.9 | 89.8 | 14 / 35 | 4276 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 48 | 77% |
| rsalesc.melee.Medina 0.4.5 | 38 | 37% |
| mz.MicroSheep 1.0 | 5 | 60% |
| cx.Princess 1.0 | 2 | 0% |

Hadur died in 86 of 140 rounds, at a mean tick of 1114. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 40 | 47% | 56 |
| kc.mini.Mirage 0.2 | 28 | 33% | 61 |
| mz.MicroSheep 1.0 | 7 | 8% | 9 |
| sadoner.killer 0.2 | 4 | 5% | 4 |
| cx.Princess 1.0 | 3 | 3% | 5 |
| arthord.NanoSatanMelee Beta | 2 | 2% | 3 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 1 |
| kurios.DOSexe .9a | 1 | 1% | 1 |

Posture (Hadur's M records, 137 rounds): 101432 melee ticks, 69350 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 25 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 29212 sent, 25768 reached their opponent, 3731 virtual hits (14.5% of those reached).

