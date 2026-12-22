# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 297 over 8 battles (37.1 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 90.0 | 165 / 280 | 1.90 | 19.3% | 45261 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.4 | 19.3% | 165 |
| voidious.Diamond 1.8.28 | 1.6 | 18.4% | 98 |
| sgp.JollyNinja 3.53 | 3.5 | 11.4% | 13 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.9 | 11.1% | 2 |
| lorneswork.Predator 1.0 | 5.1 | 9.8% | 4 |
| mz.MicroGodMelee 1 | 5.6 | 9.6% | 0 |
| adt.Ar2 1.0 | 6.9 | 7.6% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.4 | 5.2% | 0 |
| skm.butterfly 1.0 | 8.6 | 4.8% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 90.5 | 22 / 35 | 5674 |
| 2 | 2 | 68.3 | 86.0 | 19 / 35 | 5318 |
| 3 | 2 | 69.3 | 88.6 | 19 / 35 | 5604 |
| 4 | 1 | 71.6 | 93.0 | 24 / 35 | 6319 |
| 5 | 2 | 68.8 | 87.9 | 17 / 35 | 5274 |
| 6 | 1 | 71.1 | 93.3 | 23 / 35 | 5890 |
| 7 | 1 | 70.3 | 89.5 | 21 / 35 | 5940 |
| 8 | 1 | 69.8 | 91.4 | 20 / 35 | 5242 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 171 | 68% |
| sgp.JollyNinja 3.53 | 22 | 73% |
| simonton.nano.WeekendObsession_Melee 1.0 | 13 | 92% |
| mz.MicroGodMelee 1 | 10 | 100% |
| lorneswork.Predator 1.0 | 10 | 80% |
| adt.Ar2 1.0 | 3 | 100% |

Hadur died in 118 of 280 rounds, at a mean tick of 1242. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 63 | 53% | 188 |
| lorneswork.Predator 1.0 | 15 | 13% | 20 |
| sgp.JollyNinja 3.53 | 14 | 12% | 25 |
| simonton.nano.WeekendObsession_Melee 1.0 | 12 | 10% | 22 |
| mz.MicroGodMelee 1 | 5 | 4% | 14 |
| adt.Ar2 1.0 | 4 | 3% | 7 |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 2% | 4 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 176175 melee ticks, 344152 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56201 sent, 49643 reached their opponent, 9361 virtual hits (18.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 375 over 8 battles (46.9 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.0 | 181 / 280 | 1.99 | 20.0% | 44144 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.0% | 181 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.5% | 54 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.8 | 12.9% | 18 |
| lrem.micro.SpikeSoldier 0.4 | 4.5 | 11.0% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.8 | 10.2% | 10 |
| fnc.bandit.Bandit 5.2.0 | 6.6 | 8.0% | 0 |
| sch.Simone 0.3d | 7.1 | 7.5% | 8 |
| Noran.BitchingElk 0.054 | 7.3 | 7.1% | 5 |
| stelo.PatternRobot 1.0 | 8.9 | 5.1% | 2 |
| fullsail.SweetTea 1.1 | 9.9 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.4 | 24 / 35 | 5876 |
| 2 | 1 | 70.5 | 89.5 | 27 / 35 | 5358 |
| 3 | 1 | 70.4 | 90.5 | 23 / 35 | 5539 |
| 4 | 1 | 71.5 | 92.7 | 22 / 35 | 5612 |
| 5 | 1 | 69.3 | 88.3 | 23 / 35 | 4944 |
| 6 | 1 | 69.4 | 85.7 | 18 / 35 | 5667 |
| 7 | 1 | 68.6 | 83.8 | 20 / 35 | 5359 |
| 8 | 1 | 70.6 | 89.2 | 24 / 35 | 5789 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 84 | 71% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 53 | 89% |
| com.cohesiva.robocode.ManOwaR 1.0 | 22 | 95% |
| Noran.BitchingElk 0.054 | 18 | 89% |
| sch.Simone 0.3d | 16 | 94% |
| lrem.micro.SpikeSoldier 0.4 | 14 | 86% |
| fnc.bandit.Bandit 5.2.0 | 8 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 914. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 44 | 44% | 95 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 15 | 15% | 58 |
| lrem.micro.SpikeSoldier 0.4 | 13 | 13% | 25 |
| com.cohesiva.robocode.ManOwaR 1.0 | 12 | 12% | 38 |
| sch.Simone 0.3d | 6 | 6% | 22 |
| stelo.PatternRobot 1.0 | 4 | 4% | 6 |
| Noran.BitchingElk 0.054 | 2 | 2% | 23 |
| fnc.bandit.Bandit 5.2.0 | 2 | 2% | 10 |
| fullsail.SweetTea 1.1 | 2 | 2% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 213652 melee ticks, 79687 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 82 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 74437 sent, 68190 reached their opponent, 10875 virtual hits (15.9% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 262 over 8 battles (32.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 94.4 | 233 / 280 | 1.51 | 21.5% | 53840 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.5% | 233 |
| radnor.DoctorBob 1.42 | 2.5 | 13.5% | 14 |
| vuen.Cake 2.51 | 3.3 | 12.9% | 21 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.9% | 11 |
| urdos.URDOS 1.3 | 5.1 | 8.7% | 1 |
| adt.Ar1 2.1 | 6.1 | 7.6% | 0 |
| oa.weak.FlyMk1 0.1 | 7.1 | 6.6% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.1 | 6.1% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 5.2% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.3 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 92.4 | 28 / 35 | 6697 |
| 2 | 1 | 71.7 | 94.0 | 27 / 35 | 6671 |
| 3 | 1 | 72.3 | 96.5 | 31 / 35 | 6730 |
| 4 | 1 | 71.5 | 93.0 | 26 / 35 | 6829 |
| 5 | 1 | 73.5 | 98.4 | 32 / 35 | 7199 |
| 6 | 1 | 70.6 | 90.8 | 29 / 35 | 6235 |
| 7 | 1 | 72.6 | 96.2 | 30 / 35 | 6945 |
| 8 | 1 | 71.7 | 93.7 | 30 / 35 | 6534 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 105 | 91% |
| radnor.DoctorBob 1.42 | 74 | 96% |
| kawigi.nano.Lib 1.0 | 60 | 92% |
| oa.weak.FlyMk1 0.1 | 4 | 100% |
| adt.Ar1 2.1 | 3 | 100% |
| urdos.URDOS 1.3 | 3 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 755. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 13 | 28% | 88 |
| vuen.Cake 2.51 | 11 | 23% | 92 |
| kawigi.nano.Lib 1.0 | 10 | 21% | 54 |
| urdos.URDOS 1.3 | 4 | 9% | 15 |
| bwbaugh.nano.Tirunculus 0.0.0a | 4 | 9% | 7 |
| adt.Ar1 2.1 | 2 | 4% | 6 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 2 | 4% | 3 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 2% | 6 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 170928 melee ticks, 56031 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 50376 sent, 43828 reached their opponent, 10548 virtual hits (24.1% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 201 over 8 battles (25.1 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 89.2 | 86 / 280 | 1.97 | 19.2% | 49613 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.9% | 182 |
| hadur117.Hadur 3.27aa | 2.0 | 19.2% | 86 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.2% | 6 |
| TNT.TNT 0.99.1 | 4.0 | 10.7% | 6 |
| josago.Jorgito 0.16 | 5.3 | 8.7% | 1 |
| css.Delitioner 0.11 | 6.0 | 7.3% | 0 |
| tj.zombie1n 1.0.1 | 7.1 | 6.4% | 0 |
| rampancy.Durandal 2.1d | 7.6 | 5.6% | 0 |
| spin.Bugstard 0.012b | 9.4 | 3.5% | 0 |
| sp.Nanos.Ember 1.1 | 9.6 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.9 | 87.3 | 10 / 35 | 6087 |
| 2 | 2 | 70.8 | 90.5 | 10 / 35 | 6551 |
| 3 | 2 | 70.6 | 88.9 | 14 / 35 | 6153 |
| 4 | 2 | 71.3 | 91.4 | 13 / 35 | 6543 |
| 5 | 2 | 69.4 | 86.7 | 7 / 35 | 6154 |
| 6 | 2 | 70.5 | 90.5 | 11 / 35 | 6164 |
| 7 | 2 | 69.9 | 88.9 | 9 / 35 | 5909 |
| 8 | 2 | 70.3 | 89.8 | 12 / 35 | 6052 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 193 | 29% |
| apc.LeeroyJenkins2 1.0 | 24 | 92% |
| TNT.TNT 0.99.1 | 9 | 56% |
| josago.Jorgito 0.16 | 2 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 195 of 280 rounds, at a mean tick of 2030. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 158 | 81% | 217 |
| apc.LeeroyJenkins2 1.0 | 18 | 9% | 37 |
| TNT.TNT 0.99.1 | 10 | 5% | 15 |
| josago.Jorgito 0.16 | 5 | 3% | 6 |
| css.Delitioner 0.11 | 2 | 1% | 4 |
| tj.zombie1n 1.0.1 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 249295 melee ticks, 344886 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 74741 sent, 68305 reached their opponent, 9782 virtual hits (14.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 79.0 | 62 / 280 | 2.89 | 15.9% | 34134 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.1 | 17.9% | 132 |
| justin.DemonicRage 3.4 | 2.1 | 16.7% | 65 |
| hadur117.Hadur 3.27aa | 2.8 | 15.9% | 62 |
| wompi.Numbat 2.1 | 4.0 | 12.6% | 14 |
| ms.Ares 0.19 | 5.5 | 8.9% | 2 |
| axeBots.HataMoto 3.09 | 5.5 | 9.4% | 5 |
| supersample.SuperBoxBot 1.0 | 7.5 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.5 | 5.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 4.0% | 0 |
| GarmBox.Oranges 1.0 | 9.6 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.0 | 75.6 | 6 / 35 | 4006 |
| 2 | 2 | 65.6 | 79.4 | 10 / 35 | 4428 |
| 3 | 3 | 65.3 | 79.4 | 7 / 35 | 4284 |
| 4 | 3 | 64.0 | 76.8 | 4 / 35 | 4141 |
| 5 | 3 | 64.9 | 78.7 | 7 / 35 | 4047 |
| 6 | 3 | 66.7 | 83.8 | 9 / 35 | 4353 |
| 7 | 3 | 64.3 | 74.3 | 7 / 35 | 4330 |
| 8 | 2 | 67.7 | 84.4 | 12 / 35 | 4545 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 60 | 50% |
| cb.fire.Firestarter 2.0f | 46 | 20% |
| wompi.Numbat 2.1 | 18 | 83% |
| axeBots.HataMoto 3.09 | 4 | 75% |
| ms.Ares 0.19 | 4 | 100% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |

Hadur died in 218 of 280 rounds, at a mean tick of 1038. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 79 | 36% | 88 |
| justin.DemonicRage 3.4 | 76 | 35% | 105 |
| wompi.Numbat 2.1 | 35 | 16% | 49 |
| axeBots.HataMoto 3.09 | 12 | 6% | 15 |
| ms.Ares 0.19 | 7 | 3% | 13 |
| supersample.SuperBoxBot 1.0 | 3 | 1% | 3 |
| davidalves.net.DuelistMicroMelee 1.4 | 3 | 1% | 3 |
| GarmBox.Oranges 1.0 | 2 | 1% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 198611 melee ticks, 92446 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60396 sent, 53711 reached their opponent, 8515 virtual hits (15.9% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 92.9 | 214 / 280 | 1.64 | 21.2% | 47809 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.2% | 214 |
| jekl.StoneGhost 0.7 | 2.3 | 14.5% | 19 |
| origin.SleepSiphon 1.7b | 2.9 | 13.2% | 30 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.6% | 14 |
| mld.Wisdom 1.0 | 4.9 | 10.5% | 2 |
| gg.Wolverine 2.0 | 6.1 | 7.9% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 6.8% | 1 |
| spinnercat.Omen 1.0 | 8.3 | 5.9% | 0 |
| DBall.NUKE 0.1 | 8.4 | 5.8% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.9 | 29 / 35 | 6398 |
| 2 | 1 | 72.7 | 96.2 | 31 / 35 | 5854 |
| 3 | 1 | 70.2 | 89.2 | 23 / 35 | 5597 |
| 4 | 1 | 72.6 | 93.3 | 28 / 35 | 6386 |
| 5 | 1 | 72.5 | 93.3 | 27 / 35 | 6144 |
| 6 | 1 | 70.8 | 90.5 | 23 / 35 | 5700 |
| 7 | 1 | 71.8 | 93.0 | 28 / 35 | 5920 |
| 8 | 1 | 71.2 | 92.1 | 25 / 35 | 5810 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 93 | 98% |
| origin.SleepSiphon 1.7b | 77 | 96% |
| pe.minimelee.SandboxMiniMelee 1.1 | 39 | 82% |
| ers.nano.hawk.HawkLA 3.0m | 7 | 100% |
| mld.Wisdom 1.0 | 5 | 100% |
| gg.Wolverine 2.0 | 5 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 820. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 22 | 33% | 98 |
| jekl.StoneGhost 0.7 | 21 | 31% | 88 |
| pe.minimelee.SandboxMiniMelee 1.1 | 12 | 18% | 45 |
| mld.Wisdom 1.0 | 6 | 9% | 16 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 3% | 20 |
| gg.Wolverine 2.0 | 1 | 1% | 7 |
| spinnercat.Omen 1.0 | 1 | 1% | 3 |
| sample.Fire 1.0 | 1 | 1% | 1 |
| DBall.NUKE 0.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 190860 melee ticks, 61103 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 57928 sent, 51579 reached their opponent, 10702 virtual hits (20.7% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 209 over 8 battles (26.1 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 94.6 | 192 / 280 | 1.49 | 21.7% | 54747 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.7% | 192 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 16.5% | 37 |
| rtk.Tachikoma 1.0 | 2.6 | 16.2% | 37 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 11.1% | 3 |
| franzor.Lizt 1.3.1 | 4.6 | 10.8% | 11 |
| lrem.micro.MoggFanatic 0.2 | 6.3 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.2% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 94.0 | 21 / 35 | 6942 |
| 2 | 1 | 73.4 | 93.7 | 24 / 35 | 6758 |
| 3 | 1 | 72.9 | 95.2 | 23 / 35 | 6530 |
| 4 | 1 | 74.1 | 95.9 | 29 / 35 | 6896 |
| 5 | 1 | 72.8 | 92.7 | 22 / 35 | 6606 |
| 6 | 1 | 74.9 | 98.1 | 29 / 35 | 7292 |
| 7 | 1 | 72.7 | 91.7 | 19 / 35 | 6709 |
| 8 | 1 | 73.8 | 95.2 | 25 / 35 | 7014 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 122 | 80% |
| rsalesc.melee.Monk 0.3.6c | 71 | 73% |
| franzor.Lizt 1.3.1 | 29 | 66% |
| oog.melee.CapuletDroid 1.1 | 25 | 92% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 1474. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 40 | 45% | 131 |
| rsalesc.melee.Monk 0.3.6c | 30 | 34% | 96 |
| franzor.Lizt 1.3.1 | 11 | 13% | 4 |
| oog.melee.CapuletDroid 1.1 | 6 | 7% | 36 |
| exauge.GateKeeper 1.1.121g | 1 | 1% | 10 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 239519 melee ticks, 178982 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 70095 sent, 63647 reached their opponent, 11831 virtual hits (18.6% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 419 over 8 battles (52.4 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 91.9 | 191 / 280 | 1.73 | 20.1% | 41495 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.1% | 191 |
| tm.Yuugao 1.0 | 2.4 | 13.3% | 34 |
| shrub.Vapour v159 | 2.9 | 12.8% | 31 |
| Krabb.sliNk.Garm 0.9u | 4.3 | 10.7% | 14 |
| com.spp.robocode.MostlyHarmless 010 | 5.1 | 9.8% | 4 |
| m3thos.Eva00 1.1 | 5.9 | 8.7% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 7.9% | 4 |
| qualidafial.MajorDick 1.0.1 | 7.5 | 7.0% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.4 | 5.0% | 0 |
| SHAM.WOW 1.4 | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 89.8 | 20 / 35 | 5211 |
| 2 | 1 | 69.8 | 90.5 | 21 / 35 | 5437 |
| 3 | 1 | 68.9 | 90.2 | 20 / 35 | 4861 |
| 4 | 1 | 70.1 | 90.5 | 25 / 35 | 5318 |
| 5 | 1 | 71.4 | 94.9 | 29 / 35 | 5244 |
| 6 | 1 | 70.6 | 94.6 | 28 / 35 | 5041 |
| 7 | 1 | 70.8 | 93.7 | 25 / 35 | 5386 |
| 8 | 1 | 69.6 | 91.1 | 23 / 35 | 4997 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 86 | 80% |
| shrub.Vapour v159 | 55 | 73% |
| Krabb.sliNk.Garm 0.9u | 36 | 81% |
| com.spp.robocode.MostlyHarmless 010 | 28 | 93% |
| m3thos.Eva00 1.1 | 14 | 93% |
| jwst.DAD.DarkAndDarker 1.1 | 11 | 91% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |

Hadur died in 89 of 280 rounds, at a mean tick of 871. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 28 | 31% | 100 |
| shrub.Vapour v159 | 18 | 20% | 47 |
| Krabb.sliNk.Garm 0.9u | 18 | 20% | 42 |
| com.spp.robocode.MostlyHarmless 010 | 10 | 11% | 41 |
| m3thos.Eva00 1.1 | 8 | 9% | 19 |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 4% | 21 |
| qualidafial.MajorDick 1.0.1 | 3 | 3% | 3 |
| SHAM.WOW 1.4 | 0 | 0% | 5 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 191572 melee ticks, 67399 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 371 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 163 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61909 sent, 55306 reached their opponent, 9536 virtual hits (17.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.9 | 78.4 | 104 / 280 | 2.94 | 16.0% | 29987 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 17.3% | 114 |
| hadur117.Hadur 3.27aa | 1.9 | 16.0% | 104 |
| kc.micro.Figment 1.0 | 2.9 | 13.9% | 33 |
| yagami.Tidus 0.11 | 4.5 | 10.8% | 1 |
| pedersen.Grishnakh 1.0 | 4.8 | 10.7% | 15 |
| mc2.enemy.Original 0.9 | 5.8 | 9.2% | 11 |
| dft.Calliope 5.6 | 7.4 | 7.3% | 2 |
| step.nanoPri 1.0 | 8.1 | 5.7% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.1 | 4.7% | 0 |
| rdm.Dueler 0.4x | 9.4 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.9 | 76.8 | 10 / 35 | 3950 |
| 2 | 2 | 64.0 | 75.6 | 11 / 35 | 3639 |
| 3 | 1 | 66.5 | 82.5 | 18 / 35 | 3959 |
| 4 | 2 | 65.7 | 79.7 | 14 / 35 | 3865 |
| 5 | 2 | 66.2 | 84.1 | 14 / 35 | 3828 |
| 6 | 2 | 64.1 | 77.8 | 12 / 35 | 3437 |
| 7 | 2 | 64.4 | 77.1 | 15 / 35 | 3727 |
| 8 | 2 | 63.4 | 73.7 | 10 / 35 | 3582 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 72 | 58% |
| kc.micro.Figment 1.0 | 39 | 74% |
| pedersen.Grishnakh 1.0 | 15 | 67% |
| yagami.Tidus 0.11 | 13 | 100% |
| dft.Calliope 5.6 | 6 | 83% |
| mc2.enemy.Original 0.9 | 5 | 100% |

Hadur died in 176 of 280 rounds, at a mean tick of 779. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 61 | 35% | 105 |
| kc.micro.Figment 1.0 | 35 | 20% | 63 |
| pedersen.Grishnakh 1.0 | 24 | 14% | 30 |
| yagami.Tidus 0.11 | 18 | 10% | 25 |
| mc2.enemy.Original 0.9 | 15 | 9% | 29 |
| dft.Calliope 5.6 | 10 | 6% | 14 |
| robar.nano.Assertive_Melee 0.2 | 7 | 4% | 8 |
| step.nanoPri 1.0 | 4 | 2% | 4 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 188865 melee ticks, 64474 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 33 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 61340 sent, 54941 reached their opponent, 7447 virtual hits (13.6% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 95.7 | 223 / 280 | 1.39 | 21.3% | 49206 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.3% | 223 |
| DTF.Kludgy 1.2b | 2.3 | 13.9% | 29 |
| ne.Chimera 1.2 | 3.3 | 12.5% | 11 |
| ejb.Polaris 1.0.1 | 3.6 | 12.2% | 10 |
| vStar.RAFzilla 2.15 | 5.4 | 10.4% | 4 |
| tvv.micro.Antares 1.1.1 | 5.5 | 10.1% | 3 |
| kurios.DOSexe .9b | 7.6 | 5.5% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.1 | 5.0% | 0 |
| sam.Samspin 1.0 | 8.6 | 5.1% | 0 |
| donjezza.Muncho 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 98.7 | 32 / 35 | 6618 |
| 2 | 1 | 71.8 | 94.6 | 29 / 35 | 5834 |
| 3 | 1 | 72.3 | 95.6 | 28 / 35 | 6611 |
| 4 | 1 | 70.5 | 90.8 | 25 / 35 | 5914 |
| 5 | 1 | 70.9 | 94.3 | 23 / 35 | 5761 |
| 6 | 1 | 72.2 | 97.5 | 29 / 35 | 6177 |
| 7 | 1 | 72.3 | 97.1 | 29 / 35 | 6133 |
| 8 | 1 | 71.9 | 96.8 | 28 / 35 | 6158 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 85 | 80% |
| ejb.Polaris 1.0.1 | 65 | 97% |
| ne.Chimera 1.2 | 51 | 92% |
| vStar.RAFzilla 2.15 | 30 | 90% |
| tvv.micro.Antares 1.1.1 | 16 | 88% |
| kurios.DOSexe .9b | 2 | 100% |
| sam.Samspin 1.0 | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 921. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 30 | 52% | 89 |
| ne.Chimera 1.2 | 11 | 19% | 54 |
| ejb.Polaris 1.0.1 | 6 | 10% | 57 |
| vStar.RAFzilla 2.15 | 5 | 9% | 29 |
| tvv.micro.Antares 1.1.1 | 3 | 5% | 21 |
| kurios.DOSexe .9b | 1 | 2% | 16 |
| sam.Samspin 1.0 | 1 | 2% | 5 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 2% | 4 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 188545 melee ticks, 75401 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 90 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 60320 sent, 53890 reached their opponent, 9504 virtual hits (17.6% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 345 over 8 battles (43.1 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 86.1 | 135 / 280 | 2.25 | 17.9% | 34268 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 17.9% | 135 |
| rz.Aleph 0.34 | 2.0 | 16.0% | 68 |
| cx.mini.Nimrod 0.55 | 3.5 | 11.4% | 26 |
| djc.DynaBot 0.1.1 | 3.8 | 10.4% | 16 |
| rdt199.Warlord 0.73 | 5.6 | 8.9% | 14 |
| br2.MobyDickBot 1.6 | 6.0 | 8.9% | 11 |
| uji.YellohFellah 1.0 | 6.5 | 8.5% | 7 |
| KiraNL.Chupacabra 0.4 | 7.6 | 7.6% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.6% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.6 | 82.2 | 17 / 35 | 3849 |
| 2 | 1 | 67.4 | 86.0 | 17 / 35 | 4445 |
| 3 | 1 | 67.1 | 88.3 | 13 / 35 | 4291 |
| 4 | 1 | 65.9 | 82.5 | 13 / 35 | 4386 |
| 5 | 1 | 67.4 | 87.0 | 17 / 35 | 4424 |
| 6 | 1 | 67.7 | 87.3 | 20 / 35 | 4135 |
| 7 | 1 | 68.0 | 87.6 | 20 / 35 | 4214 |
| 8 | 1 | 67.8 | 87.9 | 18 / 35 | 4524 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 83 | 66% |
| djc.DynaBot 0.1.1 | 27 | 74% |
| uji.YellohFellah 1.0 | 26 | 85% |
| cx.mini.Nimrod 0.55 | 23 | 61% |
| br2.MobyDickBot 1.6 | 13 | 77% |
| rdt199.Warlord 0.73 | 13 | 69% |
| KiraNL.Chupacabra 0.4 | 5 | 80% |
| stelo.MirrorNano 1.3 | 1 | 100% |

Hadur died in 145 of 280 rounds, at a mean tick of 924. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 49 | 34% | 116 |
| cx.mini.Nimrod 0.55 | 27 | 19% | 38 |
| rdt199.Warlord 0.73 | 15 | 10% | 31 |
| uji.YellohFellah 1.0 | 15 | 10% | 28 |
| djc.DynaBot 0.1.1 | 14 | 10% | 24 |
| br2.MobyDickBot 1.6 | 12 | 8% | 17 |
| KiraNL.Chupacabra 0.4 | 9 | 6% | 17 |
| stelo.MirrorNano 1.3 | 3 | 2% | 6 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 211400 melee ticks, 65024 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 35 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66763 sent, 60129 reached their opponent, 7858 virtual hits (13.1% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 327 over 8 battles (40.9 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 88.3 | 177 / 280 | 2.05 | 18.9% | 34925 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.9% | 177 |
| nat.PallasHawk 1.0 | 2.9 | 13.5% | 40 |
| bts.wiki.RipCurl 0.9b | 3.0 | 12.9% | 31 |
| darkcanuck.Leon 1.01 | 3.1 | 12.7% | 22 |
| brainfade.melee.Genghis 0.36 | 5.1 | 9.7% | 8 |
| jrm.Test0 1.0 | 6.0 | 8.5% | 2 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.8% | 0 |
| jp.Perpy 16.0 | 7.6 | 6.4% | 0 |
| stuff.Vlad 0.1 | 9.3 | 5.6% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 89.5 | 23 / 35 | 4703 |
| 2 | 1 | 67.8 | 83.8 | 21 / 35 | 4528 |
| 3 | 1 | 67.4 | 87.6 | 20 / 35 | 3903 |
| 4 | 1 | 69.2 | 89.8 | 24 / 35 | 4277 |
| 5 | 1 | 68.7 | 88.9 | 20 / 35 | 4516 |
| 6 | 1 | 68.4 | 87.9 | 20 / 35 | 4107 |
| 7 | 1 | 69.7 | 91.7 | 26 / 35 | 4512 |
| 8 | 1 | 68.2 | 87.3 | 23 / 35 | 4379 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 71 | 66% |
| darkcanuck.Leon 1.01 | 61 | 89% |
| bts.wiki.RipCurl 0.9b | 57 | 82% |
| brainfade.melee.Genghis 0.36 | 14 | 100% |
| jrm.Test0 1.0 | 8 | 88% |
| cs.sheldor.Talon 1.1 | 4 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |
| stuff.Vlad 0.1 | 2 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 719. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 29 | 28% | 73 |
| bts.wiki.RipCurl 0.9b | 20 | 19% | 59 |
| darkcanuck.Leon 1.01 | 18 | 17% | 82 |
| jrm.Test0 1.0 | 17 | 16% | 26 |
| brainfade.melee.Genghis 0.36 | 8 | 8% | 16 |
| stuff.Vlad 0.1 | 5 | 5% | 6 |
| cs.sheldor.Talon 1.1 | 3 | 3% | 7 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 6 |
| jp.Perpy 16.0 | 2 | 2% | 5 |

Posture (Hadur's M records, 264 rounds): 171411 melee ticks, 56301 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 57056 sent, 50361 reached their opponent, 8213 virtual hits (16.3% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 82.7 | 117 / 280 | 2.55 | 16.8% | 35994 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.9 | 16.8% | 117 |
| ags.Glacier 0.2.11 | 2.0 | 16.0% | 41 |
| mn.Combat 3.25.0 | 2.1 | 16.0% | 86 |
| shinh.Entangled 0.3 | 4.1 | 12.3% | 22 |
| gh.micro.Gruweltje 0.7 | 4.9 | 11.6% | 12 |
| apc.Colossus2 0.17 | 6.3 | 8.0% | 1 |
| stelo.Wang 1.0 | 6.8 | 6.7% | 1 |
| maribo.FollowFire 1 | 8.4 | 4.7% | 0 |
| ayk.WallHugger 1.0 | 8.6 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.3 | 81.6 | 11 / 35 | 4072 |
| 2 | 1 | 67.5 | 86.3 | 19 / 35 | 4362 |
| 3 | 1 | 68.7 | 88.9 | 18 / 35 | 4951 |
| 4 | 3 | 65.1 | 78.7 | 12 / 35 | 4173 |
| 5 | 1 | 67.9 | 83.8 | 17 / 35 | 5053 |
| 6 | 2 | 65.7 | 78.4 | 14 / 35 | 4402 |
| 7 | 2 | 65.8 | 81.0 | 13 / 35 | 4295 |
| 8 | 2 | 66.8 | 83.2 | 13 / 35 | 4686 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 62 | 76% |
| mn.Combat 3.25.0 | 61 | 67% |
| shinh.Entangled 0.3 | 26 | 77% |
| apc.Colossus2 0.17 | 4 | 75% |
| gh.micro.Gruweltje 0.7 | 4 | 100% |
| stelo.Wang 1.0 | 2 | 100% |

Hadur died in 163 of 280 rounds, at a mean tick of 802. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 49 | 30% | 87 |
| mn.Combat 3.25.0 | 45 | 28% | 92 |
| shinh.Entangled 0.3 | 32 | 20% | 54 |
| gh.micro.Gruweltje 0.7 | 19 | 12% | 24 |
| maribo.FollowFire 1 | 9 | 6% | 8 |
| stelo.Wang 1.0 | 5 | 3% | 8 |
| apc.Colossus2 0.17 | 4 | 2% | 6 |
| ayk.WallHugger 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 187110 melee ticks, 78434 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 54199 sent, 47245 reached their opponent, 7179 virtual hits (15.2% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 280 over 8 battles (35.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 96.2 | 248 / 280 | 1.31 | 24.5% | 51635 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 24.5% | 248 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 17.2% | 22 |
| sanyi.mikrobi.Roberto 1.0 | 3.6 | 11.0% | 7 |
| Lo_Ian.Gandalf_V4 4.0 | 4.1 | 10.8% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 5.1 | 10.1% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.0 | 9.4% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.1 | 8.8% | 0 |
| pa.Improved 1.0 | 8.0 | 6.5% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 92.5 | 28 / 35 | 6192 |
| 2 | 1 | 73.6 | 98.2 | 33 / 35 | 6442 |
| 3 | 1 | 74.1 | 97.5 | 32 / 35 | 6784 |
| 4 | 1 | 73.2 | 95.4 | 32 / 35 | 6499 |
| 5 | 1 | 74.1 | 97.5 | 34 / 35 | 6834 |
| 6 | 1 | 73.1 | 96.4 | 29 / 35 | 6315 |
| 7 | 1 | 73.2 | 96.4 | 30 / 35 | 6298 |
| 8 | 1 | 72.9 | 95.4 | 30 / 35 | 6271 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 171 | 94% |
| sanyi.mikrobi.Roberto 1.0 | 36 | 89% |
| sheldor.micro.PointInLineRRAL 1.0 | 20 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 17 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 9 | 100% |
| pa.Improved 1.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 4 | 100% |

Hadur died in 32 of 280 rounds, at a mean tick of 750. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 17 | 53% | 155 |
| sanyi.mikrobi.Roberto 1.0 | 7 | 22% | 49 |
| Lo_Ian.Gandalf_V4 4.0 | 4 | 13% | 10 |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 9% | 15 |
| pa.Improved 1.0 | 1 | 3% | 2 |
| sheldor.micro.PointInLineRRAL 1.0 | 0 | 0% | 30 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 10 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 164270 melee ticks, 65482 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47293 sent, 41866 reached their opponent, 10318 virtual hits (24.6% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 380 over 8 battles (47.5 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.7 | 176 / 280 | 2.02 | 19.8% | 43890 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.8% | 176 |
| kawigi.micro.Shiz 1.1 | 2.4 | 13.7% | 23 |
| mld.DustBunny 3.8 | 3.1 | 12.5% | 11 |
| emp.Yngwie 1.11 | 3.6 | 12.0% | 35 |
| cb.nano.Insomnia 1.0 | 5.3 | 10.3% | 10 |
| kawigi.robot.Girl 1.2 | 5.6 | 9.4% | 22 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.8% | 0 |
| lambdaxy.TBot 0.1 | 7.5 | 6.7% | 0 |
| divineomega.TrialBot 0.003 | 9.3 | 4.7% | 3 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 90.8 | 23 / 35 | 5555 |
| 2 | 1 | 70.8 | 91.1 | 23 / 35 | 5588 |
| 3 | 1 | 70.2 | 89.8 | 24 / 35 | 5580 |
| 4 | 1 | 71.3 | 91.1 | 25 / 35 | 5909 |
| 5 | 1 | 70.0 | 88.6 | 22 / 35 | 5600 |
| 6 | 1 | 68.6 | 85.1 | 21 / 35 | 5093 |
| 7 | 1 | 69.6 | 88.3 | 21 / 35 | 5301 |
| 8 | 1 | 68.4 | 84.4 | 17 / 35 | 5264 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 65 | 89% |
| kawigi.micro.Shiz 1.1 | 54 | 89% |
| mld.DustBunny 3.8 | 33 | 94% |
| kawigi.robot.Girl 1.2 | 27 | 70% |
| cb.nano.Insomnia 1.0 | 17 | 82% |
| divineomega.TrialBot 0.003 | 3 | 100% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 25 | 24% | 102 |
| cb.nano.Insomnia 1.0 | 23 | 22% | 31 |
| kawigi.robot.Girl 1.2 | 19 | 18% | 30 |
| mld.DustBunny 3.8 | 18 | 17% | 53 |
| kawigi.micro.Shiz 1.1 | 13 | 13% | 30 |
| divineomega.TrialBot 0.003 | 3 | 3% | 16 |
| lambdaxy.TBot 0.1 | 2 | 2% | 10 |
| Grystrion.TrackerWO 1.0 | 1 | 1% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 267 rounds): 214911 melee ticks, 66131 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 64 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 3.

Targeting waves (267 rounds): 68498 sent, 61989 reached their opponent, 9487 virtual hits (15.3% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 359 over 8 battles (44.9 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 93.2 | 211 / 280 | 1.61 | 21.5% | 49569 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.5% | 211 |
| gh.Griezel 0.5.2 | 2.0 | 16.4% | 46 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.4% | 4 |
| techdude.forest.FlamingForest 1.1 | 4.1 | 10.2% | 14 |
| bvh.fnr.Fenrir 0.36l | 5.3 | 9.2% | 0 |
| tvv.nano.Polaris 1.2 | 5.8 | 8.3% | 3 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.0% | 1 |
| repositorio.NanoStep 1.0 | 8.6 | 4.7% | 0 |
| divineomega.DivineBot 1.9.4.5 | 8.9 | 4.7% | 1 |
| asd.Cthulhu 1.3 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 97.8 | 31 / 35 | 6437 |
| 2 | 1 | 71.3 | 91.7 | 24 / 35 | 5932 |
| 3 | 1 | 72.3 | 90.8 | 26 / 35 | 6366 |
| 4 | 1 | 72.0 | 94.6 | 25 / 35 | 5988 |
| 5 | 1 | 74.1 | 97.1 | 30 / 35 | 6972 |
| 6 | 1 | 73.3 | 94.3 | 29 / 35 | 6570 |
| 7 | 1 | 70.7 | 89.5 | 26 / 35 | 5662 |
| 8 | 1 | 70.5 | 89.5 | 20 / 35 | 5642 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 129 | 88% |
| techdude.forest.FlamingForest 1.1 | 44 | 86% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 28 | 100% |
| bvh.fnr.Fenrir 0.36l | 14 | 100% |
| divineomega.DivineBot 1.9.4.5 | 7 | 100% |
| tvv.nano.Polaris 1.2 | 6 | 83% |
| stelo.IntrinsicVolatility 1.4 | 6 | 83% |

Hadur died in 69 of 280 rounds, at a mean tick of 1025. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 29 | 42% | 142 |
| techdude.forest.FlamingForest 1.1 | 12 | 17% | 52 |
| bvh.fnr.Fenrir 0.36l | 11 | 16% | 23 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 8 | 12% | 33 |
| divineomega.DivineBot 1.9.4.5 | 3 | 4% | 10 |
| stelo.IntrinsicVolatility 1.4 | 3 | 4% | 9 |
| tvv.nano.Polaris 1.2 | 1 | 1% | 7 |
| repositorio.NanoStep 1.0 | 1 | 1% | 2 |
| asd.Cthulhu 1.3 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 233291 melee ticks, 116292 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 31 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 72291 sent, 65992 reached their opponent, 10741 virtual hits (16.3% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 351 over 8 battles (43.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 90.2 | 187 / 280 | 1.89 | 20.4% | 47888 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.4% | 187 |
| oog.melee.Mercutio 1.0 | 2.6 | 13.2% | 36 |
| et.Predator 1.8 | 2.6 | 13.3% | 24 |
| cx.BlestPain 1.41 | 3.8 | 11.8% | 26 |
| ahf.NanoAndrew .4 | 5.1 | 10.3% | 3 |
| maribo.melee.BMV 0.1 | 6.3 | 9.0% | 1 |
| nic.Nicator 2.4 | 6.6 | 8.7% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 5.7% | 0 |
| tex.Longbot 0.4 | 8.6 | 5.2% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 88.9 | 22 / 35 | 5828 |
| 2 | 1 | 71.8 | 92.4 | 26 / 35 | 6275 |
| 3 | 1 | 72.1 | 94.9 | 26 / 35 | 6198 |
| 4 | 1 | 70.9 | 90.8 | 24 / 35 | 6042 |
| 5 | 1 | 69.4 | 86.0 | 20 / 35 | 5595 |
| 6 | 1 | 70.3 | 87.6 | 23 / 35 | 5887 |
| 7 | 1 | 70.2 | 86.7 | 22 / 35 | 5823 |
| 8 | 1 | 71.9 | 94.0 | 24 / 35 | 6240 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 79 | 86% |
| et.Predator 1.8 | 67 | 84% |
| cx.BlestPain 1.41 | 37 | 92% |
| ahf.NanoAndrew .4 | 16 | 100% |
| maribo.melee.BMV 0.1 | 8 | 100% |
| nic.Nicator 2.4 | 5 | 80% |
| goblin.Bender 2.4 | 1 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 908. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 33 | 35% | 79 |
| oog.melee.Mercutio 1.0 | 22 | 24% | 82 |
| cx.BlestPain 1.41 | 12 | 13% | 56 |
| ahf.NanoAndrew .4 | 9 | 10% | 29 |
| maribo.melee.BMV 0.1 | 8 | 9% | 12 |
| nic.Nicator 2.4 | 5 | 5% | 13 |
| tex.Longbot 0.4 | 3 | 3% | 5 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 3 |
| goblin.Bender 2.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 212384 melee ticks, 127199 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 88 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 69169 sent, 62702 reached their opponent, 12249 virtual hits (19.5% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 416 over 8 battles (52.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 93.9 | 225 / 280 | 1.49 | 23.0% | 40426 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.0% | 225 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.8% | 17 |
| uji.DBH 1.1 | 2.8 | 13.0% | 13 |
| spinnercat.Robovirus 2.718 | 4.9 | 10.3% | 5 |
| ratosh.Nobo 0.21 | 5.5 | 9.8% | 5 |
| sigterm.Sigterm 1.0 | 5.6 | 9.7% | 8 |
| kawigi.mini.Fhqwhgads 1.1 | 6.1 | 8.7% | 5 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.1 | 6.4% | 1 |
| stelo.WangRobot 1.0 | 8.8 | 5.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 98.9 | 33 / 35 | 5550 |
| 2 | 1 | 71.8 | 96.4 | 30 / 35 | 5131 |
| 3 | 1 | 69.5 | 87.9 | 26 / 35 | 4759 |
| 4 | 1 | 71.5 | 95.4 | 29 / 35 | 5182 |
| 5 | 1 | 70.9 | 93.9 | 27 / 35 | 5053 |
| 6 | 1 | 69.7 | 91.4 | 26 / 35 | 4686 |
| 7 | 1 | 71.2 | 96.8 | 28 / 35 | 4867 |
| 8 | 1 | 70.3 | 90.4 | 26 / 35 | 5198 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 78 | 96% |
| uji.DBH 1.1 | 63 | 90% |
| sigterm.Sigterm 1.0 | 37 | 89% |
| kawigi.mini.Fhqwhgads 1.1 | 19 | 89% |
| spinnercat.Robovirus 2.718 | 18 | 94% |
| ratosh.Nobo 0.21 | 17 | 88% |
| stelo.WangRobot 1.0 | 10 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 50% |

Hadur died in 56 of 280 rounds, at a mean tick of 762. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 13 | 23% | 67 |
| agd.Mooserwirt2 2.7 | 12 | 21% | 65 |
| sigterm.Sigterm 1.0 | 9 | 16% | 31 |
| ratosh.Nobo 0.21 | 6 | 11% | 35 |
| kawigi.mini.Fhqwhgads 1.1 | 6 | 11% | 31 |
| spinnercat.Robovirus 2.718 | 5 | 9% | 26 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 5% | 11 |
| stelo.WangRobot 1.0 | 2 | 4% | 10 |

Posture (Hadur's M records, 264 rounds): 165970 melee ticks, 73570 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 54 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51050 sent, 45215 reached their opponent, 9940 virtual hits (22.0% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 355 over 8 battles (44.4 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 97.6 | 261 / 280 | 1.21 | 22.7% | 52089 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.7% | 261 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.7% | 9 |
| krillr.mini.JointStrike 2.0.0 | 3.4 | 11.8% | 1 |
| mld.Infinity 2.2 | 3.6 | 11.3% | 7 |
| erdnis.Rover 0.3 | 5.0 | 10.4% | 1 |
| patson.PatsonTestBot 1.0 | 6.4 | 8.3% | 1 |
| mbh.Mbh 0.1 | 6.9 | 7.6% | 0 |
| pac.ABC 2.1 | 7.9 | 6.8% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.3% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 95.9 | 30 / 35 | 6193 |
| 2 | 1 | 73.8 | 98.1 | 32 / 35 | 6486 |
| 3 | 1 | 74.2 | 100.0 | 35 / 35 | 6450 |
| 4 | 1 | 73.4 | 95.2 | 31 / 35 | 6552 |
| 5 | 1 | 74.5 | 100.0 | 35 / 35 | 6726 |
| 6 | 1 | 73.6 | 96.5 | 31 / 35 | 6582 |
| 7 | 1 | 74.1 | 98.7 | 34 / 35 | 6582 |
| 8 | 1 | 73.5 | 96.5 | 33 / 35 | 6518 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 156 | 100% |
| krillr.mini.JointStrike 2.0.0 | 36 | 100% |
| mld.Infinity 2.2 | 25 | 100% |
| erdnis.Rover 0.3 | 17 | 94% |
| pac.ABC 2.1 | 12 | 100% |
| patson.PatsonTestBot 1.0 | 12 | 100% |
| mbh.Mbh 0.1 | 2 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |

Hadur died in 20 of 280 rounds, at a mean tick of 616. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 5 | 25% | 52 |
| davidalves.net.DuelistMiniMelee 1.2 | 4 | 20% | 75 |
| erdnis.Rover 0.3 | 4 | 20% | 31 |
| patson.PatsonTestBot 1.0 | 4 | 20% | 29 |
| mld.Infinity 2.2 | 3 | 15% | 32 |
| pac.ABC 2.1 | 0 | 0% | 19 |
| mbh.Mbh 0.1 | 0 | 0% | 17 |
| pbg.R2D2 1.0 | 0 | 0% | 14 |

Posture (Hadur's M records, 264 rounds): 164538 melee ticks, 52485 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 54750 sent, 48326 reached their opponent, 10636 virtual hits (22.0% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 95.6 | 226 / 280 | 1.39 | 22.4% | 53026 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.4% | 226 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.6% | 34 |
| fwb.Nine 1.0.1 | 3.5 | 11.1% | 7 |
| nz.jdc.nano.GridFu 1.0 | 4.3 | 10.5% | 0 |
| catcat20.Rabbit 0.001 | 4.5 | 10.1% | 12 |
| m3thos.mini.Eva01 0.5.5 | 5.9 | 8.3% | 0 |
| bayen.nut.Squirrel 1.615 | 7.4 | 6.7% | 0 |
| djdjdj.NanoSkunk10 1.0 | 7.9 | 6.1% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.8 | 5.4% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 96.5 | 31 / 35 | 6975 |
| 2 | 1 | 73.4 | 94.9 | 27 / 35 | 6854 |
| 3 | 1 | 71.8 | 92.4 | 25 / 35 | 6362 |
| 4 | 1 | 73.8 | 97.5 | 31 / 35 | 6750 |
| 5 | 1 | 73.4 | 96.8 | 29 / 35 | 6678 |
| 6 | 1 | 72.6 | 94.0 | 27 / 35 | 6606 |
| 7 | 1 | 72.6 | 96.8 | 30 / 35 | 6161 |
| 8 | 1 | 73.0 | 96.2 | 26 / 35 | 6640 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 128 | 84% |
| fwb.Nine 1.0.1 | 64 | 100% |
| catcat20.Rabbit 0.001 | 39 | 82% |
| nz.jdc.nano.GridFu 1.0 | 11 | 100% |
| m3thos.mini.Eva01 0.5.5 | 7 | 100% |
| djdjdj.NanoSkunk10 1.0 | 3 | 67% |
| bayen.nut.Squirrel 1.615 | 1 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 981. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 28 | 52% | 136 |
| catcat20.Rabbit 0.001 | 9 | 17% | 55 |
| fwb.Nine 1.0.1 | 7 | 13% | 25 |
| nz.jdc.nano.GridFu 1.0 | 5 | 9% | 33 |
| m3thos.mini.Eva01 0.5.5 | 2 | 4% | 16 |
| bayen.nut.Squirrel 1.615 | 2 | 4% | 6 |
| djdjdj.NanoSkunk10 1.0 | 1 | 2% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 2 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 210573 melee ticks, 84334 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65195 sent, 58921 reached their opponent, 12601 virtual hits (21.4% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.8 | 226 / 280 | 1.38 | 22.0% | 49891 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.0% | 226 |
| eem.EvBot v4.6.16 | 2.1 | 15.5% | 33 |
| dummy.mini.Scimitar 1.01 | 2.9 | 14.3% | 14 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.5% | 5 |
| oa.weak.BotherBot 0.1 | 5.6 | 7.5% | 1 |
| eld.Hmm 1.0 | 5.6 | 8.1% | 2 |
| fire219.CatBot 1.0 | 7.3 | 6.1% | 0 |
| PSW.Relentless 0.1 | 8.3 | 5.6% | 0 |
| el.JumpShoot 0.2 | 8.4 | 5.6% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 96.2 | 29 / 35 | 6352 |
| 2 | 1 | 72.8 | 95.6 | 30 / 35 | 6020 |
| 3 | 1 | 73.8 | 97.8 | 31 / 35 | 6360 |
| 4 | 1 | 72.3 | 96.2 | 27 / 35 | 6041 |
| 5 | 1 | 71.5 | 91.7 | 25 / 35 | 6124 |
| 6 | 1 | 73.2 | 94.3 | 26 / 35 | 6873 |
| 7 | 1 | 72.7 | 96.5 | 28 / 35 | 5811 |
| 8 | 1 | 73.5 | 97.8 | 30 / 35 | 6310 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 162 | 91% |
| dummy.mini.Scimitar 1.01 | 49 | 84% |
| cf.RiO.RiOx 4.2.1 | 36 | 92% |
| eld.Hmm 1.0 | 3 | 100% |
| el.JumpShoot 0.2 | 2 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 1127. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 20 | 36% | 129 |
| dummy.mini.Scimitar 1.01 | 17 | 31% | 74 |
| cf.RiO.RiOx 4.2.1 | 8 | 15% | 39 |
| eld.Hmm 1.0 | 6 | 11% | 23 |
| el.JumpShoot 0.2 | 2 | 4% | 2 |
| fire219.CatBot 1.0 | 1 | 2% | 3 |
| PSW.Relentless 0.1 | 1 | 2% | 1 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 8 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 228912 melee ticks, 126023 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65097 sent, 58914 reached their opponent, 9394 virtual hits (15.9% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 301 over 8 battles (37.6 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.5 | 163 / 280 | 1.84 | 20.9% | 36718 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.9% | 163 |
| kvk.HebusLeTroll 0.35 | 2.5 | 16.2% | 38 |
| pe.SandboxDT 2.71m | 2.5 | 16.7% | 60 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.5% | 14 |
| bigpete.Stewie 1.0 | 5.0 | 10.7% | 3 |
| yk.JahRoslav 1.1 | 6.1 | 6.8% | 2 |
| gg.Squaraus 0.6 | 7.3 | 5.8% | 0 |
| tad.Dalek98 0.98 | 7.6 | 5.6% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 91.4 | 25 / 35 | 4795 |
| 2 | 1 | 70.2 | 91.4 | 23 / 35 | 4558 |
| 3 | 1 | 70.1 | 92.1 | 21 / 35 | 4753 |
| 4 | 1 | 69.5 | 88.9 | 20 / 35 | 4772 |
| 5 | 1 | 70.1 | 90.7 | 20 / 35 | 4880 |
| 6 | 1 | 68.9 | 87.5 | 20 / 35 | 4464 |
| 7 | 1 | 67.3 | 85.0 | 17 / 35 | 4036 |
| 8 | 1 | 69.1 | 88.6 | 17 / 35 | 4460 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 77 | 69% |
| kvk.HebusLeTroll 0.35 | 61 | 74% |
| jlm.javaDisturbance 0.59 | 55 | 84% |
| bigpete.Stewie 1.0 | 15 | 93% |
| yk.JahRoslav 1.1 | 2 | 100% |
| gg.Squaraus 0.6 | 2 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kvk.HebusLeTroll 0.35 | 43 | 37% | 74 |
| pe.SandboxDT 2.71m | 42 | 36% | 97 |
| jlm.javaDisturbance 0.59 | 24 | 21% | 74 |
| bigpete.Stewie 1.0 | 5 | 4% | 18 |
| pbg.NinjaX 1.2 | 1 | 1% | 5 |
| yk.JahRoslav 1.1 | 1 | 1% | 5 |
| tad.Dalek98 0.98 | 1 | 1% | 3 |
| gg.Squaraus 0.6 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 200893 melee ticks, 74761 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 58292 sent, 52625 reached their opponent, 6929 virtual hits (13.2% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 97.6 | 245 / 280 | 1.22 | 22.8% | 52957 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.8% | 245 |
| pe.SandboxLump 1.52 | 2.0 | 16.3% | 27 |
| cre.Karolos 0.32 | 3.0 | 13.8% | 7 |
| stelo.RamTrackSurfer 1.2 | 4.6 | 9.4% | 1 |
| stelo.AreaTargetingBot 1.1 | 4.8 | 9.4% | 0 |
| cw.megas.Blade 0.8 | 6.1 | 8.4% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.6 | 8.6% | 0 |
| sample.Walls 1.0 | 7.9 | 7.3% | 0 |
| cli.WasteOfAmmo 1.0 | 9.3 | 2.3% | 0 |
| rrh.Iwillfindyou 2.0 | 9.8 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 97.5 | 30 / 35 | 6533 |
| 2 | 1 | 74.5 | 97.5 | 30 / 35 | 7140 |
| 3 | 1 | 74.6 | 97.1 | 31 / 35 | 6879 |
| 4 | 1 | 74.7 | 98.1 | 31 / 35 | 7078 |
| 5 | 1 | 74.4 | 98.7 | 32 / 35 | 6335 |
| 6 | 1 | 73.3 | 95.9 | 28 / 35 | 6151 |
| 7 | 1 | 74.0 | 97.5 | 31 / 35 | 6376 |
| 8 | 1 | 74.2 | 98.4 | 32 / 35 | 6465 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 146 | 92% |
| cre.Karolos 0.32 | 74 | 95% |
| stelo.RamTrackSurfer 1.2 | 16 | 94% |
| stelo.AreaTargetingBot 1.1 | 8 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 7 | 100% |
| sample.Walls 1.0 | 6 | 100% |
| cw.megas.Blade 0.8 | 4 | 100% |

Hadur died in 35 of 280 rounds, at a mean tick of 830. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 19 | 54% | 127 |
| cre.Karolos 0.32 | 11 | 31% | 73 |
| stelo.RamTrackSurfer 1.2 | 3 | 9% | 28 |
| stelo.AreaTargetingBot 1.1 | 1 | 3% | 23 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 3% | 15 |
| cw.megas.Blade 0.8 | 0 | 0% | 6 |
| sample.Walls 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 163316 melee ticks, 68084 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 57 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 49502 sent, 42881 reached their opponent, 11845 virtual hits (27.6% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 84.6 | 141 / 280 | 2.38 | 17.8% | 34945 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 17.8% | 141 |
| rz.GlowBlowMelee 1.4 | 2.4 | 14.0% | 36 |
| davidalves.Phoenix 0.54 | 3.4 | 13.1% | 49 |
| florent.XSeries.X2 0.12 | 3.6 | 13.1% | 32 |
| pedersen.Ugluk 1.1.1 | 4.6 | 11.2% | 20 |
| oog.melee.Corsair 1.0 | 6.0 | 9.3% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.4 | 6.6% | 0 |
| lunchie.Lunchbox 0.93 | 7.9 | 5.6% | 1 |
| evd.X1 0.01 | 9.4 | 4.6% | 0 |
| as.FrankTheTank 1.3 | 9.4 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 87.6 | 20 / 35 | 4675 |
| 2 | 1 | 66.1 | 79.7 | 19 / 35 | 4222 |
| 3 | 1 | 66.4 | 82.2 | 20 / 35 | 3998 |
| 4 | 1 | 68.6 | 87.9 | 20 / 35 | 4535 |
| 5 | 1 | 66.2 | 83.5 | 13 / 35 | 4008 |
| 6 | 1 | 67.6 | 86.3 | 17 / 35 | 4451 |
| 7 | 1 | 66.7 | 83.8 | 14 / 35 | 4375 |
| 8 | 1 | 68.1 | 86.0 | 18 / 35 | 4681 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 59 | 76% |
| davidalves.Phoenix 0.54 | 44 | 66% |
| florent.XSeries.X2 0.12 | 36 | 78% |
| pedersen.Ugluk 1.1.1 | 28 | 79% |
| oog.melee.Corsair 1.0 | 12 | 92% |
| stelo.SoJNanoMelee 1.1 | 6 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 0% |

Hadur died in 141 of 280 rounds, at a mean tick of 763. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 37 | 26% | 65 |
| davidalves.Phoenix 0.54 | 37 | 26% | 56 |
| rz.GlowBlowMelee 1.4 | 32 | 23% | 78 |
| pedersen.Ugluk 1.1.1 | 16 | 11% | 37 |
| stelo.SoJNanoMelee 1.1 | 7 | 5% | 8 |
| oog.melee.Corsair 1.0 | 6 | 4% | 25 |
| lunchie.Lunchbox 0.93 | 2 | 1% | 6 |
| evd.X1 0.01 | 2 | 1% | 2 |
| as.FrankTheTank 1.3 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 177438 melee ticks, 74646 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 92 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 92 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 58125 sent, 51381 reached their opponent, 8818 virtual hits (17.2% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 88.3 | 191 / 280 | 2.06 | 19.1% | 33889 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.1% | 191 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.0% | 13 |
| voidious.micro.BlitzBat 1.05 | 3.1 | 12.7% | 16 |
| jdw.Hurricane 1.4 | 3.5 | 11.9% | 28 |
| gre.svman4.Morfeas 1.4.1 | 5.4 | 9.2% | 9 |
| ds.Oo 2.2 | 5.5 | 9.2% | 13 |
| awesomeness.Elite 1.0 | 7.4 | 7.4% | 5 |
| adt.Ar2 1.1 | 8.3 | 6.7% | 1 |
| gjr.Cephalosporin 0.1 | 8.4 | 6.6% | 3 |
| amk.ChumbaMini 0.2 | 10.0 | 4.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 88.6 | 25 / 35 | 4299 |
| 2 | 1 | 70.2 | 91.1 | 28 / 35 | 4641 |
| 3 | 1 | 66.9 | 82.5 | 23 / 35 | 3928 |
| 4 | 1 | 68.0 | 86.3 | 22 / 35 | 4056 |
| 5 | 1 | 69.2 | 89.5 | 24 / 35 | 4275 |
| 6 | 1 | 69.6 | 90.2 | 23 / 35 | 4513 |
| 7 | 1 | 67.8 | 88.6 | 21 / 35 | 3699 |
| 8 | 1 | 69.3 | 89.2 | 25 / 35 | 4478 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 63 | 97% |
| jdw.Hurricane 1.4 | 48 | 83% |
| voidious.micro.BlitzBat 1.05 | 46 | 93% |
| ds.Oo 2.2 | 21 | 90% |
| awesomeness.Elite 1.0 | 14 | 79% |
| gre.svman4.Morfeas 1.4.1 | 10 | 80% |
| adt.Ar2 1.1 | 4 | 100% |
| gjr.Cephalosporin 0.1 | 4 | 75% |
| amk.ChumbaMini 0.2 | 2 | 100% |

Hadur died in 89 of 280 rounds, at a mean tick of 622. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 24 | 27% | 60 |
| jdw.Hurricane 1.4 | 17 | 19% | 53 |
| voidious.mini.BrokenSword 2.0.3 | 16 | 18% | 65 |
| ds.Oo 2.2 | 12 | 13% | 32 |
| awesomeness.Elite 1.0 | 8 | 9% | 17 |
| gre.svman4.Morfeas 1.4.1 | 7 | 8% | 26 |
| gjr.Cephalosporin 0.1 | 2 | 2% | 13 |
| adt.Ar2 1.1 | 2 | 2% | 6 |
| amk.ChumbaMini 0.2 | 1 | 1% | 7 |

Posture (Hadur's M records, 265 rounds): 162282 melee ticks, 41020 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 35 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57163 sent, 50730 reached their opponent, 7890 virtual hits (15.6% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 366 over 8 battles (45.8 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 93.7 | 207 / 280 | 1.57 | 21.7% | 54759 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.7% | 207 |
| ak.Fermat 2.0 | 2.0 | 15.1% | 37 |
| lrem.Spectre 0.4.4 | 3.4 | 12.5% | 15 |
| shu.nitro.LENIN .T34 | 4.0 | 11.6% | 17 |
| js.PinBall 1.6 | 5.1 | 10.0% | 4 |
| jaybot.adv.bots.JayBot 2.0 | 5.6 | 9.3% | 0 |
| gh.mini.GrubbmOne 1.0 | 7.1 | 7.9% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 7.0% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.8% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 93.3 | 24 / 35 | 7171 |
| 2 | 1 | 72.3 | 92.4 | 27 / 35 | 6420 |
| 3 | 1 | 71.9 | 92.4 | 23 / 35 | 6367 |
| 4 | 1 | 73.3 | 95.6 | 27 / 35 | 6970 |
| 5 | 1 | 72.2 | 92.7 | 24 / 35 | 6507 |
| 6 | 1 | 73.1 | 94.9 | 27 / 35 | 6926 |
| 7 | 1 | 73.1 | 93.0 | 27 / 35 | 7001 |
| 8 | 1 | 73.8 | 95.2 | 28 / 35 | 7397 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 89 | 80% |
| lrem.Spectre 0.4.4 | 62 | 89% |
| shu.nitro.LENIN .T34 | 57 | 91% |
| js.PinBall 1.6 | 15 | 87% |
| fullsail.LaxativeTeaTwo 1.0 | 7 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 7 | 100% |
| gh.mini.GrubbmOne 1.0 | 2 | 100% |

Hadur died in 73 of 280 rounds, at a mean tick of 928. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 34 | 47% | 104 |
| lrem.Spectre 0.4.4 | 15 | 21% | 61 |
| shu.nitro.LENIN .T34 | 10 | 14% | 64 |
| jaybot.adv.bots.JayBot 2.0 | 8 | 11% | 21 |
| js.PinBall 1.6 | 4 | 5% | 15 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 1% | 8 |
| gh.mini.GrubbmOne 1.0 | 1 | 1% | 6 |

Posture (Hadur's M records, 264 rounds): 198005 melee ticks, 74375 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 28 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 28 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62776 sent, 56396 reached their opponent, 12994 virtual hits (23.0% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 333 over 8 battles (41.6 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 83.6 | 200 / 280 | 2.48 | 19.4% | 44670 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.4% | 200 |
| mk.Alpha 0.2.1 | 2.5 | 12.5% | 35 |
| EH.Eagle 1.0.6 | 3.1 | 11.1% | 10 |
| sheldor.melee.nano.TestMelee 0.1 | 5.5 | 9.5% | 17 |
| techdude.kombat.FlamingKombat 1.5 | 5.6 | 9.3% | 2 |
| wee.Gem 1.8.4 | 5.9 | 9.5% | 12 |
| joe.ADinosaur 1.0 | 6.3 | 8.9% | 1 |
| throxbot.ThroxBot 0.1 | 6.5 | 9.0% | 2 |
| caimano.Furia_Ceca 0.22 | 8.8 | 6.8% | 1 |
| cs.Grudge 1.0 | 9.9 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 95.2 | 31 / 35 | 5529 |
| 2 | 1 | 71.0 | 92.4 | 28 / 35 | 5780 |
| 3 | 1 | 62.5 | 61.3 | 14 / 35 | 5265 |
| 4 | 1 | 72.1 | 96.8 | 31 / 35 | 5719 |
| 5 | 1 | 66.4 | 72.1 | 20 / 35 | 5556 |
| 6 | 1 | 71.9 | 94.0 | 30 / 35 | 6043 |
| 7 | 1 | 71.6 | 94.9 | 29 / 35 | 5744 |
| 8 | 1 | 62.5 | 61.9 | 17 / 35 | 5034 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 83 | 94% |
| EH.Eagle 1.0.6 | 52 | 94% |
| throxbot.ThroxBot 0.1 | 22 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 15 | 93% |
| wee.Gem 1.8.4 | 13 | 85% |
| techdude.kombat.FlamingKombat 1.5 | 12 | 100% |
| joe.ADinosaur 1.0 | 8 | 100% |
| caimano.Furia_Ceca 0.22 | 6 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 466. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cs.Grudge 1.0 | 22 | 28% | 24 |
| mk.Alpha 0.2.1 | 12 | 15% | 74 |
| EH.Eagle 1.0.6 | 9 | 11% | 52 |
| sheldor.melee.nano.TestMelee 0.1 | 7 | 9% | 26 |
| wee.Gem 1.8.4 | 7 | 9% | 25 |
| caimano.Furia_Ceca 0.22 | 7 | 9% | 16 |
| joe.ADinosaur 1.0 | 7 | 9% | 11 |
| throxbot.ThroxBot 0.1 | 5 | 6% | 26 |
| techdude.kombat.FlamingKombat 1.5 | 4 | 5% | 25 |

Posture (Hadur's M records, 266 rounds): 156592 melee ticks, 44413 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 64 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 51347 sent, 44892 reached their opponent, 11171 virtual hits (24.9% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 89.8 | 182 / 280 | 1.91 | 19.0% | 34986 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.0% | 182 |
| kid.test.NightFox .2 | 2.0 | 14.4% | 32 |
| uji.Antique 1.0 | 3.0 | 12.2% | 29 |
| qohnil.blot.BlotBot 3.61 | 4.4 | 10.6% | 15 |
| pfvicm.Sobieski 7.2.3b | 4.8 | 10.2% | 9 |
| ahr.ice.Ice 1.0.2 | 6.3 | 8.3% | 8 |
| amk.ChumbaWumba 0.3 | 6.9 | 7.9% | 2 |
| matt.advanced.Katana 1.0 | 8.1 | 6.5% | 2 |
| stelo.PianistNano 1.2 | 9.1 | 5.6% | 1 |
| stelo.Lifestealer 1.0 | 9.5 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 84.8 | 21 / 35 | 4204 |
| 2 | 1 | 67.0 | 87.6 | 17 / 35 | 3919 |
| 3 | 1 | 69.7 | 93.0 | 26 / 35 | 4607 |
| 4 | 1 | 68.8 | 90.5 | 23 / 35 | 4575 |
| 5 | 1 | 70.3 | 93.3 | 26 / 35 | 4708 |
| 6 | 1 | 68.1 | 88.3 | 22 / 35 | 4273 |
| 7 | 1 | 69.3 | 92.1 | 24 / 35 | 4422 |
| 8 | 1 | 68.3 | 89.2 | 23 / 35 | 4278 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 95 | 86% |
| uji.Antique 1.0 | 68 | 88% |
| qohnil.blot.BlotBot 3.61 | 22 | 82% |
| ahr.ice.Ice 1.0.2 | 10 | 80% |
| pfvicm.Sobieski 7.2.3b | 7 | 86% |
| matt.advanced.Katana 1.0 | 5 | 100% |
| amk.ChumbaWumba 0.3 | 4 | 50% |
| stelo.Lifestealer 1.0 | 1 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 718. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 26 | 26% | 82 |
| kid.test.NightFox .2 | 23 | 23% | 49 |
| pfvicm.Sobieski 7.2.3b | 17 | 17% | 32 |
| qohnil.blot.BlotBot 3.61 | 14 | 14% | 55 |
| amk.ChumbaWumba 0.3 | 9 | 9% | 17 |
| ahr.ice.Ice 1.0.2 | 7 | 7% | 24 |
| stelo.PianistNano 1.2 | 2 | 2% | 5 |
| stelo.Lifestealer 1.0 | 1 | 1% | 4 |
| matt.advanced.Katana 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 267 rounds): 171127 melee ticks, 52794 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 90 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 56937 sent, 50349 reached their opponent, 6931 virtual hits (13.8% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 296 over 8 battles (37.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 89.6 | 174 / 280 | 1.94 | 20.0% | 40652 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.0% | 174 |
| zyx.mega.YersiniaPestis 3.1 | 2.4 | 15.0% | 45 |
| deewiant.Anomaly 0.2 | 2.6 | 14.5% | 42 |
| myl.micro.Troodon 1.10 | 4.0 | 12.3% | 10 |
| jok.PheonixM 0.1.2 | 5.0 | 10.4% | 7 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.3% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.1 | 6.0% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 5.2% | 1 |
| ap.Frederick 1.1 | 8.9 | 4.4% | 1 |
| jangs.ns51 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 88.3 | 23 / 35 | 5157 |
| 2 | 1 | 70.6 | 90.8 | 22 / 35 | 4688 |
| 3 | 1 | 70.6 | 88.6 | 23 / 35 | 5186 |
| 4 | 1 | 71.3 | 90.8 | 20 / 35 | 5339 |
| 5 | 1 | 70.2 | 90.5 | 21 / 35 | 4697 |
| 6 | 1 | 69.4 | 86.7 | 17 / 35 | 5146 |
| 7 | 1 | 72.1 | 93.7 | 28 / 35 | 5438 |
| 8 | 1 | 70.0 | 87.6 | 20 / 35 | 5001 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 83 | 77% |
| zyx.mega.YersiniaPestis 3.1 | 64 | 84% |
| myl.micro.Troodon 1.10 | 32 | 88% |
| jok.PheonixM 0.1.2 | 27 | 96% |
| ap.Frederick 1.1 | 2 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 0% |

Hadur died in 106 of 280 rounds, at a mean tick of 933. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 48 | 45% | 118 |
| zyx.mega.YersiniaPestis 3.1 | 32 | 30% | 92 |
| myl.micro.Troodon 1.10 | 17 | 16% | 38 |
| jok.PheonixM 0.1.2 | 5 | 5% | 23 |
| ph.melee.ArcherME 0.3 | 2 | 2% | 3 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 1 |
| ap.Frederick 1.1 | 1 | 1% | 0 |
| DBall.Anarchy 0.1 | 0 | 0% | 2 |
| jangs.ns51 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 220105 melee ticks, 96639 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 68968 sent, 62630 reached their opponent, 8900 virtual hits (14.2% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 238 over 8 battles (29.8 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 81.1 | 126 / 280 | 2.51 | 19.0% | 35738 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.0% | 126 |
| darkcanuck.B26354 1.06 | 2.3 | 15.8% | 75 |
| oog.melee.Capulet 1.2 | 3.4 | 14.6% | 32 |
| stelo.PastFuture 2.3.2 | 3.4 | 14.2% | 30 |
| intruder.PrairieWolf 2.61 | 5.1 | 10.2% | 10 |
| tripphippy.Alice 1.1 | 6.4 | 8.9% | 3 |
| ntc.Opposite 1.5 | 6.9 | 7.6% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.6 | 7.0% | 4 |
| GarmBox.Anger 1.0 | 9.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.4 | 82.9 | 15 / 35 | 4187 |
| 2 | 1 | 65.5 | 77.1 | 14 / 35 | 4147 |
| 3 | 1 | 67.3 | 82.5 | 19 / 35 | 4567 |
| 4 | 1 | 68.0 | 83.6 | 16 / 35 | 4865 |
| 5 | 1 | 64.4 | 73.9 | 13 / 35 | 4118 |
| 6 | 1 | 66.9 | 80.0 | 16 / 35 | 4676 |
| 7 | 1 | 67.6 | 83.6 | 17 / 35 | 4661 |
| 8 | 1 | 67.8 | 85.0 | 16 / 35 | 4517 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 64 | 64% |
| oog.melee.Capulet 1.2 | 44 | 84% |
| stelo.PastFuture 2.3.2 | 30 | 77% |
| intruder.PrairieWolf 2.61 | 20 | 80% |
| fowl3628800.LightningBolt 2.6.0 | 7 | 57% |
| tripphippy.Alice 1.1 | 5 | 100% |

Hadur died in 154 of 280 rounds, at a mean tick of 856. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 58 | 38% | 101 |
| stelo.PastFuture 2.3.2 | 32 | 21% | 51 |
| oog.melee.Capulet 1.2 | 22 | 14% | 59 |
| intruder.PrairieWolf 2.61 | 17 | 11% | 31 |
| tripphippy.Alice 1.1 | 14 | 9% | 21 |
| fowl3628800.LightningBolt 2.6.0 | 8 | 5% | 11 |
| ntc.Opposite 1.5 | 3 | 2% | 6 |

Posture (Hadur's M records, 268 rounds): 201567 melee ticks, 62647 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 79 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 58858 sent, 52846 reached their opponent, 8881 virtual hits (16.8% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 335 over 8 battles (41.9 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 84.3 | 114 / 280 | 2.41 | 17.1% | 30921 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.1 | 18.0% | 107 |
| hadur117.Hadur 3.27aa | 1.9 | 17.1% | 114 |
| gh.mini.Griezel 0.2 | 3.3 | 12.4% | 40 |
| d414.nano.Quantum 1.0.0 | 4.0 | 11.8% | 7 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.8% | 7 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.7% | 2 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.7% | 3 |
| Gecko.ultimateGeckoBot 1.0 | 8.9 | 4.8% | 0 |
| fm.mammillarias 1.3 | 9.0 | 4.8% | 0 |
| tlp.ThreeLeggedPig 1 | 9.1 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.7 | 86.3 | 16 / 35 | 3881 |
| 2 | 2 | 65.7 | 82.9 | 10 / 35 | 3767 |
| 3 | 2 | 67.3 | 85.7 | 17 / 35 | 3786 |
| 4 | 2 | 66.4 | 84.8 | 14 / 35 | 3855 |
| 5 | 2 | 67.2 | 86.0 | 15 / 35 | 4087 |
| 6 | 2 | 64.4 | 78.1 | 11 / 35 | 3517 |
| 7 | 1 | 68.9 | 88.9 | 19 / 35 | 4281 |
| 8 | 2 | 65.8 | 81.9 | 12 / 35 | 3747 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 96 | 56% |
| gh.mini.Griezel 0.2 | 40 | 58% |
| d414.nano.Quantum 1.0.0 | 20 | 80% |
| spinnercat.micro.Tyger 0.1 | 14 | 86% |
| gh.nano.Grofvuil 0.2 | 6 | 100% |
| timmit.nano.TimDog 0.33 | 3 | 67% |
| fm.mammillarias 1.3 | 1 | 100% |

Hadur died in 166 of 280 rounds, at a mean tick of 844. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 72 | 43% | 129 |
| gh.mini.Griezel 0.2 | 36 | 22% | 68 |
| spinnercat.micro.Tyger 0.1 | 22 | 13% | 29 |
| d414.nano.Quantum 1.0.0 | 15 | 9% | 26 |
| gh.nano.Grofvuil 0.2 | 12 | 7% | 15 |
| timmit.nano.TimDog 0.33 | 7 | 4% | 9 |
| Gecko.ultimateGeckoBot 1.0 | 1 | 1% | 1 |
| fm.mammillarias 1.3 | 1 | 1% | 1 |
| tlp.ThreeLeggedPig 1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 200100 melee ticks, 56711 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62941 sent, 56370 reached their opponent, 8548 virtual hits (15.2% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 337 over 8 battles (42.1 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 92.2 | 206 / 280 | 1.70 | 19.7% | 39109 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.7% | 206 |
| kawigi.sbf.FloodHT 0.9.2 | 2.1 | 14.2% | 38 |
| apc.botM 3.0 | 3.0 | 12.0% | 18 |
| lxx.ConceptA 0.8 | 4.4 | 10.2% | 2 |
| vjik.UnViolation 1.1 | 5.1 | 9.0% | 8 |
| bayen.UbaMicro 1.4 | 5.5 | 9.1% | 5 |
| panzer.Panzer 0.2 | 7.8 | 7.1% | 1 |
| yk.JahMicro 1.0 | 7.9 | 6.8% | 2 |
| conscience.Electron 1.3g | 8.4 | 6.6% | 0 |
| donjezza.Jezza 1.0 | 9.9 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 91.4 | 26 / 35 | 5076 |
| 2 | 1 | 67.6 | 88.3 | 21 / 35 | 4547 |
| 3 | 1 | 70.5 | 96.2 | 27 / 35 | 5086 |
| 4 | 1 | 68.3 | 87.9 | 23 / 35 | 4775 |
| 5 | 1 | 70.7 | 95.2 | 29 / 35 | 5113 |
| 6 | 1 | 70.5 | 95.6 | 29 / 35 | 4849 |
| 7 | 1 | 70.3 | 93.0 | 28 / 35 | 5152 |
| 8 | 1 | 68.3 | 89.8 | 23 / 35 | 4511 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 115 | 81% |
| apc.botM 3.0 | 62 | 90% |
| lxx.ConceptA 0.8 | 19 | 95% |
| yk.JahMicro 1.0 | 12 | 92% |
| bayen.UbaMicro 1.4 | 10 | 90% |
| vjik.UnViolation 1.1 | 8 | 75% |
| donjezza.Jezza 1.0 | 7 | 100% |
| panzer.Panzer 0.2 | 5 | 100% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 715. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 31 | 41% | 105 |
| apc.botM 3.0 | 14 | 18% | 68 |
| lxx.ConceptA 0.8 | 11 | 14% | 26 |
| bayen.UbaMicro 1.4 | 6 | 8% | 20 |
| yk.JahMicro 1.0 | 4 | 5% | 14 |
| panzer.Panzer 0.2 | 4 | 5% | 9 |
| vjik.UnViolation 1.1 | 3 | 4% | 27 |
| conscience.Electron 1.3g | 2 | 3% | 6 |
| donjezza.Jezza 1.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 265 rounds): 163401 melee ticks, 77429 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 46 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 55032 sent, 48425 reached their opponent, 8504 virtual hits (17.6% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 301 over 8 battles (37.6 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 88.6 | 173 / 280 | 2.03 | 19.7% | 41770 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.7% | 173 |
| maribo.Quester 0.3 | 2.0 | 15.7% | 43 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 13.1% | 27 |
| gre.svman4.Leonidas 1.3.2 | 4.3 | 10.9% | 13 |
| labg.Cataclysm 2.05 | 4.9 | 10.0% | 17 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.4 | 8.5% | 6 |
| baal.nano.N 1.42 | 6.4 | 8.6% | 1 |
| sanja.First 0.1 | 8.4 | 5.3% | 0 |
| zyx.micro.Ant 1.1 | 8.6 | 5.5% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 83.8 | 20 / 35 | 5175 |
| 2 | 1 | 72.5 | 94.6 | 27 / 35 | 5846 |
| 3 | 1 | 70.9 | 89.2 | 25 / 35 | 5419 |
| 4 | 1 | 70.8 | 91.7 | 22 / 35 | 5216 |
| 5 | 1 | 70.4 | 89.8 | 21 / 35 | 5348 |
| 6 | 1 | 69.4 | 87.9 | 19 / 35 | 5076 |
| 7 | 1 | 68.6 | 84.8 | 18 / 35 | 4807 |
| 8 | 1 | 69.2 | 86.7 | 21 / 35 | 4883 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 92 | 84% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 49 | 88% |
| gre.svman4.Leonidas 1.3.2 | 29 | 93% |
| labg.Cataclysm 2.05 | 18 | 78% |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 71% |
| baal.nano.N 1.42 | 4 | 100% |
| sanja.First 0.1 | 3 | 100% |

Hadur died in 107 of 280 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 35 | 33% | 115 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 25 | 23% | 66 |
| gre.svman4.Leonidas 1.3.2 | 21 | 20% | 40 |
| labg.Cataclysm 2.05 | 13 | 12% | 32 |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 9% | 13 |
| baal.nano.N 1.42 | 1 | 1% | 8 |
| sanja.First 0.1 | 1 | 1% | 4 |
| zyx.micro.Ant 1.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 222203 melee ticks, 68908 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 1718 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 331 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 70391 sent, 63878 reached their opponent, 8935 virtual hits (14.0% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.8 | 166 / 280 | 1.74 | 20.1% | 45896 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.1% | 166 |
| stelo.Spread 0.9 | 2.5 | 15.6% | 64 |
| kid.Gladiator .7.2 | 2.5 | 15.7% | 32 |
| jcs.Seth 1.8 | 4.4 | 10.8% | 14 |
| tcf.Reach 3 | 4.8 | 10.6% | 6 |
| cli.Dancer 1.1 | 5.9 | 9.3% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.4% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.4% | 0 |
| sample.VelociRobot 1.0 | 9.1 | 3.4% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 88.9 | 19 / 35 | 5848 |
| 2 | 1 | 71.8 | 92.4 | 23 / 35 | 5965 |
| 3 | 1 | 71.6 | 93.0 | 22 / 35 | 5667 |
| 4 | 1 | 70.0 | 88.3 | 21 / 35 | 5222 |
| 5 | 1 | 71.4 | 93.3 | 23 / 35 | 5819 |
| 6 | 1 | 71.8 | 94.0 | 22 / 35 | 5916 |
| 7 | 1 | 70.3 | 91.1 | 14 / 35 | 5482 |
| 8 | 1 | 71.7 | 93.3 | 22 / 35 | 5977 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 97 | 67% |
| kid.Gladiator .7.2 | 80 | 84% |
| jcs.Seth 1.8 | 26 | 69% |
| tcf.Reach 3 | 10 | 80% |
| cli.Dancer 1.1 | 6 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |
| ratosh.Wesco 1.4 | 1 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 1153. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 55 | 47% | 116 |
| kid.Gladiator .7.2 | 37 | 32% | 100 |
| jcs.Seth 1.8 | 14 | 12% | 33 |
| tcf.Reach 3 | 8 | 7% | 15 |
| sample.VelociRobot 1.0 | 1 | 1% | 1 |
| cli.Dancer 1.1 | 0 | 0% | 10 |
| ratosh.Wesco 1.4 | 0 | 0% | 3 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 220983 melee ticks, 124314 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 67176 sent, 60659 reached their opponent, 9537 virtual hits (15.7% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 85.4 | 105 / 280 | 2.31 | 17.2% | 32146 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.5% | 151 |
| hadur117.Hadur 3.27aa | 1.9 | 17.2% | 105 |
| gh.mini.Gruwel 0.9 | 3.3 | 12.7% | 16 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.9 | 12.1% | 8 |
| rz.HawkOnFire 0.1 | 4.9 | 11.4% | 1 |
| wit.Chuliath 1.0 | 6.3 | 6.9% | 1 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.3 | 6.0% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.8 | 5.8% | 0 |
| dans.Cinnamon 1.2 | 9.3 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 84.4 | 10 / 35 | 4128 |
| 2 | 2 | 67.2 | 86.3 | 15 / 35 | 4038 |
| 3 | 1 | 68.3 | 90.2 | 18 / 35 | 4146 |
| 4 | 2 | 66.9 | 88.9 | 14 / 35 | 3617 |
| 5 | 2 | 66.2 | 82.9 | 13 / 35 | 4076 |
| 6 | 2 | 67.0 | 84.8 | 11 / 35 | 4226 |
| 7 | 2 | 65.9 | 81.3 | 12 / 35 | 4015 |
| 8 | 2 | 66.4 | 84.4 | 12 / 35 | 3900 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 117 | 40% |
| gh.mini.Gruwel 0.9 | 23 | 74% |
| rz.HawkOnFire 0.1 | 19 | 100% |
| dmh.robocode.robot.BlackDeath 9.2 | 19 | 89% |
| wit.Chuliath 1.0 | 3 | 100% |
| stelo.MyAgileRobot 0.2 | 1 | 100% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 177 of 280 rounds, at a mean tick of 1052. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 101 | 57% | 152 |
| dmh.robocode.robot.BlackDeath 9.2 | 34 | 19% | 45 |
| gh.mini.Gruwel 0.9 | 21 | 12% | 42 |
| rz.HawkOnFire 0.1 | 10 | 6% | 22 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 4 | 2% | 5 |
| wit.Chuliath 1.0 | 3 | 2% | 9 |
| stelo.MyAgileRobot 0.2 | 2 | 1% | 3 |
| myl.nano.KomoriNinja 1.1 | 0 | 0% | 1 |
| dans.Cinnamon 1.2 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 192917 melee ticks, 125467 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58240 sent, 51686 reached their opponent, 7533 virtual hits (14.6% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 347 over 8 battles (43.4 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 95.0 | 232 / 280 | 1.45 | 21.9% | 47314 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.9% | 232 |
| bzdp.Pansy 2.1 | 2.5 | 12.2% | 10 |
| alpha.RainingFire 1.0 | 2.6 | 12.1% | 16 |
| bvh.micro.Freya 0.3 | 4.8 | 10.7% | 8 |
| mz.Cork 0.1 | 4.8 | 10.5% | 5 |
| m3thos.Eva02 0.7.1 | 5.6 | 10.0% | 7 |
| bvh.mini.Fenrir 0.39 | 6.8 | 8.8% | 1 |
| squidM.TentalceMeleeNano 1.1 | 8.4 | 5.3% | 0 |
| dl.BetterWalls 1.0 | 8.6 | 5.1% | 1 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.9 | 29 / 35 | 5611 |
| 2 | 1 | 72.6 | 97.1 | 30 / 35 | 5877 |
| 3 | 1 | 73.1 | 95.6 | 31 / 35 | 6439 |
| 4 | 1 | 71.5 | 92.1 | 28 / 35 | 5608 |
| 5 | 1 | 73.1 | 96.8 | 31 / 35 | 6252 |
| 6 | 1 | 73.0 | 97.1 | 30 / 35 | 6064 |
| 7 | 1 | 72.3 | 94.0 | 27 / 35 | 5908 |
| 8 | 1 | 71.4 | 92.4 | 26 / 35 | 5555 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 68 | 99% |
| bvh.micro.Freya 0.3 | 50 | 98% |
| alpha.RainingFire 1.0 | 48 | 81% |
| mz.Cork 0.1 | 35 | 94% |
| m3thos.Eva02 0.7.1 | 22 | 91% |
| bvh.mini.Fenrir 0.39 | 17 | 100% |
| dl.BetterWalls 1.0 | 4 | 100% |
| sample.MyFirstRobot 1.0 | 3 | 100% |

Hadur died in 48 of 280 rounds, at a mean tick of 757. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 16 | 33% | 55 |
| bvh.micro.Freya 0.3 | 10 | 21% | 53 |
| bvh.mini.Fenrir 0.39 | 8 | 17% | 17 |
| bzdp.Pansy 2.1 | 4 | 8% | 57 |
| mz.Cork 0.1 | 4 | 8% | 46 |
| m3thos.Eva02 0.7.1 | 3 | 6% | 27 |
| squidM.TentalceMeleeNano 1.1 | 2 | 4% | 7 |
| sample.MyFirstRobot 1.0 | 1 | 2% | 7 |
| dl.BetterWalls 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 265 rounds): 186094 melee ticks, 65904 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 50 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63403 sent, 57068 reached their opponent, 11166 virtual hits (19.6% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 360 over 8 battles (45.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 89.8 | 224 / 280 | 1.92 | 20.0% | 47854 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.0% | 224 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.5 | 10.8% | 10 |
| germ.TheMind .2 | 3.6 | 10.0% | 6 |
| agrach.Dalek 1.0 | 4.9 | 9.4% | 10 |
| lmk.ACPFinal 0.1 | 5.0 | 9.2% | 6 |
| EBBU.Sim2 1.02 | 5.9 | 9.0% | 4 |
| mn.nano.perceptual.Impact 1.3.0 | 7.1 | 8.2% | 3 |
| stelo.UntouchableNano 1.3 | 7.1 | 8.3% | 10 |
| mb.Beast 0.1 | 8.8 | 7.6% | 6 |
| skm.Ryubot 1.0 | 9.1 | 7.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 84.8 | 27 / 35 | 5785 |
| 2 | 1 | 68.3 | 86.3 | 28 / 35 | 5714 |
| 3 | 1 | 71.2 | 96.2 | 31 / 35 | 6422 |
| 4 | 1 | 71.2 | 96.5 | 32 / 35 | 6226 |
| 5 | 1 | 69.3 | 90.2 | 29 / 35 | 5741 |
| 6 | 1 | 67.8 | 87.0 | 22 / 35 | 5866 |
| 7 | 1 | 70.0 | 89.5 | 28 / 35 | 6358 |
| 8 | 1 | 69.0 | 87.6 | 27 / 35 | 5742 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agrach.Dalek 1.0 | 40 | 98% |
| com.syncleus.robocode.Dreadnaught 0.1 | 39 | 97% |
| germ.TheMind .2 | 38 | 97% |
| stelo.UntouchableNano 1.3 | 28 | 82% |
| EBBU.Sim2 1.02 | 25 | 100% |
| skm.Ryubot 1.0 | 21 | 100% |
| mb.Beast 0.1 | 21 | 100% |
| lmk.ACPFinal 0.1 | 17 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 75% |

Hadur died in 56 of 280 rounds, at a mean tick of 375. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 15 | 27% | 24 |
| com.syncleus.robocode.Dreadnaught 0.1 | 9 | 16% | 49 |
| agrach.Dalek 1.0 | 8 | 14% | 55 |
| stelo.UntouchableNano 1.3 | 6 | 11% | 32 |
| EBBU.Sim2 1.02 | 5 | 9% | 27 |
| germ.TheMind .2 | 4 | 7% | 27 |
| mb.Beast 0.1 | 4 | 7% | 23 |
| lmk.ACPFinal 0.1 | 3 | 5% | 31 |
| skm.Ryubot 1.0 | 2 | 4% | 8 |

Posture (Hadur's M records, 266 rounds): 124470 melee ticks, 34148 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 41353 sent, 35316 reached their opponent, 9629 virtual hits (27.3% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 325 over 8 battles (40.6 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 89.8 | 170 / 280 | 1.92 | 19.2% | 39625 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.2% | 170 |
| justin.Mallais 14.0 | 2.0 | 15.7% | 57 |
| bvh.mini.Freya 0.55 | 3.0 | 12.5% | 18 |
| bts.mega.Gnarly 1.4 | 4.8 | 10.6% | 13 |
| cs.Wren 1.0 | 4.9 | 10.1% | 6 |
| kdf.KoulDestroyer 1.0 | 5.5 | 9.7% | 13 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.9 | 7.9% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.3 | 6.1% | 1 |
| matt.UnderDark3 2.4.34 | 9.3 | 4.3% | 1 |
| bzdp.BoxCar 2.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 85.4 | 19 / 35 | 5169 |
| 2 | 1 | 67.4 | 87.0 | 17 / 35 | 4361 |
| 3 | 1 | 69.9 | 91.1 | 24 / 35 | 5011 |
| 4 | 1 | 69.0 | 88.9 | 19 / 35 | 4996 |
| 5 | 1 | 70.3 | 91.1 | 24 / 35 | 5274 |
| 6 | 1 | 70.0 | 91.7 | 21 / 35 | 5229 |
| 7 | 1 | 70.0 | 92.4 | 24 / 35 | 4757 |
| 8 | 1 | 69.5 | 90.8 | 22 / 35 | 4828 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 90 | 81% |
| bvh.mini.Freya 0.55 | 38 | 79% |
| bts.mega.Gnarly 1.4 | 29 | 83% |
| cs.Wren 1.0 | 18 | 83% |
| kdf.KoulDestroyer 1.0 | 15 | 93% |
| kawigi.spare.SpareParts 0.7.6nosnd | 8 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 5 | 100% |
| matt.UnderDark3 2.4.34 | 1 | 100% |

Hadur died in 112 of 280 rounds, at a mean tick of 748. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 52 | 46% | 121 |
| bvh.mini.Freya 0.55 | 17 | 15% | 34 |
| bts.mega.Gnarly 1.4 | 14 | 13% | 44 |
| kdf.KoulDestroyer 1.0 | 12 | 11% | 27 |
| cs.Wren 1.0 | 7 | 6% | 23 |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 4% | 13 |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 3% | 12 |
| bzdp.BoxCar 2.0 | 2 | 2% | 2 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 180313 melee ticks, 56908 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 58529 sent, 51679 reached their opponent, 10498 virtual hits (20.3% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 8 battles (33.9 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 93.5 | 216 / 280 | 1.52 | 23.3% | 47024 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.3% | 216 |
| bvh.fry.Freya 0.82 | 2.1 | 16.0% | 16 |
| az.Ololobot 0.2.4 | 2.9 | 14.0% | 42 |
| winamp32.micro.MicroMacro 1.0 | 4.1 | 9.9% | 4 |
| gimp.GimpBot 0.1 | 5.5 | 8.8% | 2 |
| apollokidd.ApolloKidd 0.9 | 5.5 | 8.7% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.9 | 7.6% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.1% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 92.1 | 27 / 35 | 5997 |
| 2 | 1 | 72.9 | 97.5 | 31 / 35 | 6176 |
| 3 | 1 | 71.0 | 91.4 | 27 / 35 | 5600 |
| 4 | 1 | 71.6 | 93.2 | 26 / 35 | 5952 |
| 5 | 1 | 73.1 | 97.9 | 31 / 35 | 6128 |
| 6 | 1 | 72.9 | 96.4 | 30 / 35 | 6220 |
| 7 | 1 | 70.1 | 91.1 | 22 / 35 | 5500 |
| 8 | 1 | 69.5 | 88.2 | 22 / 35 | 5451 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 108 | 82% |
| bvh.fry.Freya 0.82 | 95 | 94% |
| winamp32.micro.MicroMacro 1.0 | 17 | 100% |
| gimp.GimpBot 0.1 | 11 | 91% |
| stelo.SoRobotNanoMelee 1.2 | 5 | 100% |
| apollokidd.ApolloKidd 0.9 | 5 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 1095. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 25 | 38% | 133 |
| bvh.fry.Freya 0.82 | 25 | 38% | 81 |
| apollokidd.ApolloKidd 0.9 | 6 | 9% | 12 |
| winamp32.micro.MicroMacro 1.0 | 4 | 6% | 26 |
| gimp.GimpBot 0.1 | 2 | 3% | 15 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 3% | 7 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 2% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 3 |

Posture (Hadur's M records, 263 rounds): 206964 melee ticks, 117786 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 39 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 59287 sent, 53531 reached their opponent, 9417 virtual hits (17.6% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 336 over 8 battles (42.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.5 | 205 / 280 | 1.77 | 20.9% | 44708 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.9% | 205 |
| kawigi.mini.Coriantumr 1.1 | 2.1 | 14.0% | 24 |
| kano.gamma.KanoGamma 1.8 | 3.0 | 12.9% | 25 |
| mz.AntiGrav 1.0 | 4.0 | 11.8% | 9 |
| Polkwane.SmashMelee 1.0 | 5.3 | 9.9% | 8 |
| stelo.Randomness 1.0 | 6.0 | 9.0% | 7 |
| alpha.BlackIce 1.0 | 6.6 | 8.7% | 1 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.2% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.9% | 0 |
| sample.Corners 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 88.3 | 22 / 35 | 5524 |
| 2 | 1 | 71.8 | 92.1 | 27 / 35 | 5673 |
| 3 | 1 | 69.7 | 87.6 | 23 / 35 | 4877 |
| 4 | 1 | 71.2 | 89.2 | 26 / 35 | 5700 |
| 5 | 1 | 73.2 | 96.2 | 30 / 35 | 5840 |
| 6 | 1 | 71.5 | 90.8 | 25 / 35 | 5591 |
| 7 | 1 | 71.6 | 93.7 | 25 / 35 | 5653 |
| 8 | 1 | 72.4 | 94.0 | 27 / 35 | 5850 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 82 | 94% |
| kano.gamma.KanoGamma 1.8 | 61 | 84% |
| mz.AntiGrav 1.0 | 37 | 95% |
| Polkwane.SmashMelee 1.0 | 22 | 100% |
| stelo.Randomness 1.0 | 10 | 80% |
| amk.superstrike.SuperStrike 0.3 | 5 | 100% |
| alpha.BlackIce 1.0 | 5 | 100% |
| testantiswapgun.AntiSwap 1.0 | 2 | 100% |

Hadur died in 75 of 280 rounds, at a mean tick of 800. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kano.gamma.KanoGamma 1.8 | 19 | 25% | 75 |
| kawigi.mini.Coriantumr 1.1 | 19 | 25% | 72 |
| mz.AntiGrav 1.0 | 14 | 19% | 34 |
| Polkwane.SmashMelee 1.0 | 7 | 9% | 32 |
| stelo.Randomness 1.0 | 7 | 9% | 27 |
| alpha.BlackIce 1.0 | 5 | 7% | 15 |
| amk.superstrike.SuperStrike 0.3 | 4 | 5% | 16 |
| sample.Corners 1.0 | 0 | 0% | 3 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 196005 melee ticks, 60089 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62873 sent, 56212 reached their opponent, 10997 virtual hits (19.6% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.7 | 182 / 280 | 1.93 | 19.2% | 37397 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.2% | 182 |
| eem.EvBotNG v12.8 | 2.0 | 15.5% | 61 |
| lessonz.robocode.Oz 0.5.0 | 3.1 | 13.3% | 20 |
| ary.Swarm 1.1 | 4.1 | 12.1% | 10 |
| simonton.nano.MeleeSeed 1.8 | 4.8 | 11.0% | 7 |
| shrub.Silver v048 | 6.1 | 8.8% | 0 |
| zyx.nano.Ant 1.1 | 6.9 | 7.5% | 0 |
| jsal.Jsalbot 1.0 | 8.4 | 5.1% | 1 |
| stelo.Mirror 1.1 | 8.6 | 5.4% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 94.6 | 26 / 35 | 5337 |
| 2 | 1 | 70.5 | 92.1 | 26 / 35 | 4686 |
| 3 | 1 | 67.8 | 85.4 | 17 / 35 | 4280 |
| 4 | 1 | 68.8 | 86.0 | 20 / 35 | 4657 |
| 5 | 1 | 69.9 | 91.4 | 21 / 35 | 4603 |
| 6 | 1 | 69.1 | 88.3 | 23 / 35 | 4462 |
| 7 | 1 | 69.6 | 88.6 | 24 / 35 | 4616 |
| 8 | 1 | 70.7 | 91.4 | 25 / 35 | 4756 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 109 | 82% |
| lessonz.robocode.Oz 0.5.0 | 54 | 87% |
| ary.Swarm 1.1 | 26 | 92% |
| simonton.nano.MeleeSeed 1.8 | 16 | 94% |
| stelo.Mirror 1.1 | 3 | 100% |
| shrub.Silver v048 | 2 | 100% |
| jsal.Jsalbot 1.0 | 2 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 894. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 39 | 39% | 129 |
| lessonz.robocode.Oz 0.5.0 | 26 | 26% | 61 |
| ary.Swarm 1.1 | 18 | 18% | 49 |
| simonton.nano.MeleeSeed 1.8 | 6 | 6% | 22 |
| zyx.nano.Ant 1.1 | 5 | 5% | 6 |
| shrub.Silver v048 | 3 | 3% | 6 |
| stelo.Mirror 1.1 | 1 | 1% | 6 |
| jsal.Jsalbot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 203033 melee ticks, 108786 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 60 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 60 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 64315 sent, 57678 reached their opponent, 8232 virtual hits (14.3% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 318 over 8 battles (39.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.2 | 192 / 280 | 1.79 | 20.6% | 49005 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.6% | 192 |
| wompi.Wallaby 5.1 | 2.4 | 14.8% | 35 |
| ara.Shera 0.88 | 3.3 | 13.6% | 30 |
| maribo.mini.MiniQuester 0.1 | 3.4 | 14.0% | 23 |
| amz.NanoClone 1.41 | 5.0 | 8.4% | 0 |
| maribo.IotaCT 1.1 | 6.8 | 6.4% | 0 |
| dsw.StaticD 1.0 | 6.8 | 6.4% | 0 |
| stelo.MirrorMicro 1.0 | 8.0 | 5.7% | 0 |
| mme.NikeEnhanced 2.0 | 8.8 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 90.2 | 23 / 35 | 5964 |
| 2 | 1 | 69.9 | 87.6 | 22 / 35 | 5637 |
| 3 | 1 | 70.4 | 88.3 | 21 / 35 | 5979 |
| 4 | 1 | 71.3 | 91.1 | 24 / 35 | 6321 |
| 5 | 1 | 72.5 | 95.6 | 28 / 35 | 6359 |
| 6 | 1 | 71.3 | 90.8 | 25 / 35 | 6138 |
| 7 | 1 | 72.0 | 94.0 | 24 / 35 | 6497 |
| 8 | 1 | 71.6 | 92.1 | 25 / 35 | 6110 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 109 | 94% |
| maribo.mini.MiniQuester 0.1 | 52 | 94% |
| ara.Shera 0.88 | 46 | 74% |
| dsw.StaticD 1.0 | 5 | 100% |
| amz.NanoClone 1.41 | 2 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 904. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 40 | 45% | 75 |
| wompi.Wallaby 5.1 | 24 | 27% | 108 |
| maribo.mini.MiniQuester 0.1 | 16 | 18% | 72 |
| amz.NanoClone 1.41 | 5 | 6% | 9 |
| dsw.StaticD 1.0 | 1 | 1% | 7 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 1% | 2 |
| stelo.MirrorMicro 1.0 | 1 | 1% | 2 |
| maribo.IotaCT 1.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 209652 melee ticks, 67358 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 35 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64749 sent, 58571 reached their opponent, 10974 virtual hits (18.7% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 238 over 8 battles (29.8 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 80.2 | 70 / 280 | 2.78 | 16.4% | 34940 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.8% | 187 |
| hadur117.Hadur 3.27aa | 2.0 | 16.4% | 70 |
| brainfade.melee.Dusk 0.44 | 3.4 | 12.2% | 20 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.5% | 4 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.4% | 0 |
| Krabb.akim2.Akim2 1.1b | 5.5 | 9.6% | 2 |
| mz.NanoGod 2.02 | 7.1 | 8.0% | 0 |
| jab.DiamondStealer 5 | 7.9 | 7.3% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.6% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.7 | 78.1 | 9 / 35 | 4035 |
| 2 | 2 | 67.6 | 83.5 | 12 / 35 | 4380 |
| 3 | 2 | 67.7 | 83.8 | 9 / 35 | 4548 |
| 4 | 2 | 66.8 | 80.6 | 8 / 35 | 4356 |
| 5 | 2 | 66.1 | 77.5 | 6 / 35 | 4428 |
| 6 | 2 | 68.1 | 82.5 | 12 / 35 | 4682 |
| 7 | 2 | 67.4 | 81.6 | 8 / 35 | 4566 |
| 8 | 2 | 64.6 | 74.3 | 6 / 35 | 3945 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 120 | 36% |
| brainfade.melee.Dusk 0.44 | 21 | 76% |
| dummy.micro.Sparrow 2.5 | 6 | 83% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 100% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |

Hadur died in 213 of 280 rounds, at a mean tick of 1350. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 132 | 62% | 172 |
| brainfade.melee.Dusk 0.44 | 25 | 12% | 45 |
| dummy.micro.Sparrow 2.5 | 22 | 10% | 29 |
| wcsv.melee.EngineerMelee 0.1 | 14 | 7% | 16 |
| Krabb.akim2.Akim2 1.1b | 6 | 3% | 7 |
| jab.DiamondStealer 5 | 6 | 3% | 6 |
| mz.NanoGod 2.02 | 5 | 2% | 5 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 195902 melee ticks, 205451 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 24 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61603 sent, 54896 reached their opponent, 8713 virtual hits (15.9% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 352 over 8 battles (44.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 95.6 | 226 / 280 | 1.39 | 22.3% | 52276 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.3% | 226 |
| stelo.Liblix 0.3.1 | 2.1 | 15.2% | 35 |
| tzu.TheArtOfWar 1.2 | 2.9 | 14.0% | 16 |
| jwirde.Gort 2.0 | 4.4 | 9.2% | 4 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.8 | 8.9% | 0 |
| disan.Chair 2.2.0 | 6.8 | 7.2% | 0 |
| wompi.Quokka 1.6 | 6.9 | 6.8% | 1 |
| stf.PanzerGeneral 0.1 | 7.3 | 6.7% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.4 | 5.1% | 0 |
| sample.Crazy 1.0 | 9.6 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 96.8 | 28 / 35 | 6597 |
| 2 | 1 | 73.5 | 96.2 | 28 / 35 | 6559 |
| 3 | 1 | 71.1 | 89.8 | 25 / 35 | 6160 |
| 4 | 1 | 73.3 | 96.5 | 30 / 35 | 6634 |
| 5 | 1 | 72.1 | 93.3 | 26 / 35 | 6131 |
| 6 | 1 | 73.5 | 97.5 | 31 / 35 | 6678 |
| 7 | 1 | 73.4 | 96.8 | 28 / 35 | 6750 |
| 8 | 1 | 73.5 | 98.1 | 30 / 35 | 6767 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 125 | 90% |
| tzu.TheArtOfWar 1.2 | 86 | 88% |
| jwirde.Gort 2.0 | 20 | 85% |
| disan.Chair 2.2.0 | 7 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 100% |
| wompi.Quokka 1.6 | 4 | 100% |
| stf.PanzerGeneral 0.1 | 3 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 979. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 21 | 38% | 132 |
| tzu.TheArtOfWar 1.2 | 21 | 38% | 79 |
| jwirde.Gort 2.0 | 6 | 11% | 31 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 2 | 4% | 14 |
| disan.Chair 2.2.0 | 1 | 2% | 10 |
| wompi.Quokka 1.6 | 1 | 2% | 9 |
| stf.PanzerGeneral 0.1 | 1 | 2% | 4 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 199122 melee ticks, 83575 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66715 sent, 60226 reached their opponent, 12001 virtual hits (19.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 334 over 8 battles (41.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 88.8 | 159 / 280 | 2.00 | 20.2% | 45825 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.2% | 159 |
| jje.BagPuss 1.2 | 2.4 | 12.7% | 13 |
| myl.nano.Graviton 1.10 | 3.9 | 11.0% | 7 |
| eem.IWillFireNoBullet v2.8 | 4.0 | 10.9% | 77 |
| sul.Lunar 1.1 | 4.0 | 10.9% | 14 |
| hvilela.HVilela 0.9 | 6.5 | 8.7% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 6.5 | 8.4% | 5 |
| fm.claire 1.7 | 7.8 | 7.7% | 0 |
| wit.Deep7 2.0 | 9.0 | 5.6% | 6 |
| abud.ThirdRobo 1.0 | 10.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 86.7 | 16 / 35 | 5379 |
| 2 | 1 | 69.6 | 87.0 | 19 / 35 | 5733 |
| 3 | 1 | 69.2 | 86.3 | 18 / 35 | 5513 |
| 4 | 1 | 69.1 | 88.3 | 18 / 35 | 5209 |
| 5 | 1 | 72.0 | 93.7 | 25 / 35 | 5918 |
| 6 | 1 | 70.1 | 89.2 | 19 / 35 | 5830 |
| 7 | 1 | 70.5 | 87.9 | 21 / 35 | 5976 |
| 8 | 1 | 71.2 | 91.7 | 23 / 35 | 6267 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 78 | 50% |
| jje.BagPuss 1.2 | 42 | 90% |
| sul.Lunar 1.1 | 33 | 88% |
| myl.nano.Graviton 1.10 | 27 | 96% |
| pez.mini.ChironexFleckeri 0.5 | 14 | 100% |
| wit.Deep7 2.0 | 8 | 88% |
| fm.claire 1.7 | 3 | 100% |
| hvilela.HVilela 0.9 | 3 | 100% |

Hadur died in 121 of 280 rounds, at a mean tick of 1415. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 45 | 37% | 0 |
| jje.BagPuss 1.2 | 23 | 19% | 83 |
| sul.Lunar 1.1 | 15 | 12% | 58 |
| myl.nano.Graviton 1.10 | 13 | 11% | 45 |
| pez.mini.ChironexFleckeri 0.5 | 10 | 8% | 43 |
| hvilela.HVilela 0.9 | 8 | 7% | 15 |
| fm.claire 1.7 | 4 | 3% | 17 |
| wit.Deep7 2.0 | 2 | 2% | 11 |
| abud.ThirdRobo 1.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 264 rounds): 247689 melee ticks, 109313 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 62 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 75822 sent, 69469 reached their opponent, 9763 virtual hits (14.1% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 84.9 | 107 / 280 | 2.36 | 17.2% | 35303 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.6 | 17.2% | 107 |
| rsalesc.melee.Medina 0.4.5 | 1.9 | 17.3% | 107 |
| kc.mini.Mirage 0.2 | 2.5 | 16.3% | 56 |
| mz.MicroSheep 1.0 | 4.5 | 10.1% | 0 |
| cx.Princess 1.0 | 5.1 | 9.3% | 7 |
| sadoner.killer 0.2 | 5.4 | 9.4% | 1 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.7% | 2 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.4% | 0 |
| kurios.DOSexe .9a | 8.8 | 4.7% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 88.3 | 17 / 35 | 4338 |
| 2 | 3 | 66.3 | 82.5 | 10 / 35 | 4336 |
| 3 | 3 | 64.4 | 78.7 | 6 / 35 | 4087 |
| 4 | 1 | 67.4 | 86.7 | 15 / 35 | 4368 |
| 5 | 1 | 67.2 | 85.1 | 15 / 35 | 4311 |
| 6 | 1 | 67.6 | 86.3 | 13 / 35 | 4515 |
| 7 | 2 | 67.8 | 84.1 | 14 / 35 | 4838 |
| 8 | 1 | 68.6 | 87.3 | 17 / 35 | 4510 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 76 | 74% |
| rsalesc.melee.Medina 0.4.5 | 73 | 48% |
| cx.Princess 1.0 | 8 | 50% |
| mz.MicroSheep 1.0 | 7 | 100% |
| sadoner.killer 0.2 | 2 | 100% |
| arthord.NanoSatanMelee Beta | 2 | 100% |
| jeremyreeder.collective.Prophet 5 | 1 | 100% |

Hadur died in 173 of 280 rounds, at a mean tick of 950. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 73 | 42% | 126 |
| rsalesc.melee.Medina 0.4.5 | 64 | 37% | 103 |
| cx.Princess 1.0 | 12 | 7% | 13 |
| sadoner.killer 0.2 | 8 | 5% | 10 |
| arthord.NanoSatanMelee Beta | 7 | 4% | 8 |
| mz.MicroSheep 1.0 | 5 | 3% | 14 |
| jeremyreeder.collective.Prophet 5 | 3 | 2% | 4 |
| kurios.DOSexe .9a | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 205119 melee ticks, 98838 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 38 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 58581 sent, 51987 reached their opponent, 7398 virtual hits (14.2% of those reached).

