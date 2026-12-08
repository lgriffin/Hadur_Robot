# Path comparison

Arms: ctr, plt; control ctr. Opponents: 24.

## wall, stand at fire time (share of bullets % / hit rate %, opponents every arm has)

| bin | ctr | plt |
|---|---:|---:|
| <30 | 5.7 / 9.16 | 3.7 / 10.93 |
| 30-60 | 20.4 / 9.83 | 14.8 / 10.45 |
| 60-90 | 20.6 / 8.98 | 17.4 / 9.53 |
| 90-130 | 21.3 / 8.54 | 21.6 / 9.07 |
| 130-200 | 21.4 / 8.87 | 26.8 / 8.86 |
| >=200 | 10.7 / 7.74 | 15.7 / 8.48 |
| all | 8.98 | 9.44 |

## dist, stand at fire time (share of bullets % / hit rate %, opponents every arm has)

| bin | ctr | plt |
|---|---:|---:|
| <250 | 12.3 / 13.73 | 13.8 / 15.07 |
| 250-350 | 16.3 / 9.22 | 20.5 / 8.85 |
| 350-450 | 28.4 / 6.90 | 31.1 / 7.08 |
| 450-550 | 27.9 / 6.72 | 25.1 / 6.92 |
| >=550 | 15.1 / 5.84 | 9.5 / 5.64 |
| all | 8.98 | 9.44 |

## absgf, flight, follows partly from the outcome (share of bullets % / hit rate %, opponents every arm has)

| bin | ctr | plt |
|---|---:|---:|
| <0.1 | 13.7 / 10.97 | 14.0 / 12.10 |
| 0.1-0.3 | 28.1 / 9.17 | 28.7 / 9.32 |
| 0.3-0.5 | 28.1 / 7.57 | 29.0 / 7.73 |
| 0.5-0.8 | 25.5 / 7.10 | 24.6 / 7.88 |
| >=0.8 | 4.6 / 16.28 | 3.7 / 20.14 |
| all | 8.98 | 9.44 |

## revs, flight, follows partly from the outcome (share of bullets % / hit rate %, opponents every arm has)

| bin | ctr | plt |
|---|---:|---:|
| <1 | 27.2 / 13.92 | 23.6 / 17.23 |
| 1-2 | 36.3 / 14.10 | 31.4 / 15.17 |
| 2-3 | 20.9 / 6.17 | 22.5 / 6.53 |
| >=3 | 15.6 / 3.48 | 22.6 / 2.81 |
| all | 8.98 | 9.44 |

## sincerev, stand at fire time (share of bullets % / hit rate %, opponents every arm has)

| bin | ctr | plt |
|---|---:|---:|
| <5 | 17.3 / 8.72 | 19.5 / 8.65 |
| 5-10 | 12.5 / 9.03 | 13.2 / 10.02 |
| 10-20 | 20.3 / 11.08 | 22.1 / 9.75 |
| 20-40 | 25.7 / 7.82 | 24.9 / 9.75 |
| >=40 | 24.2 / 10.60 | 20.4 / 9.77 |
| all | 8.98 | 9.44 |

## habit, flight, follows partly from the outcome (share of bullets % / hit rate %, opponents every arm has)

| bin | ctr | plt |
|---|---:|---:|
| <0.03 | 6.4 / 12.36 | 5.9 / 12.31 |
| 0.03-0.06 | 11.1 / 7.59 | 9.1 / 8.49 |
| 0.06-0.1 | 26.6 / 6.90 | 23.9 / 6.34 |
| 0.1-0.15 | 25.4 / 7.18 | 27.5 / 7.52 |
| >=0.15 | 30.5 / 9.81 | 33.6 / 10.56 |
| all | 8.95 | 9.41 |

## aimden, flight, follows partly from the outcome (share of bullets % / hit rate %, opponents every arm has)

| bin | ctr | plt |
|---|---:|---:|
| <0.03 | 22.3 / 7.09 | 22.2 / 6.37 |
| 0.03-0.06 | 16.7 / 6.34 | 15.1 / 7.21 |
| 0.06-0.1 | 25.1 / 6.97 | 23.2 / 7.95 |
| 0.1-0.15 | 19.7 / 8.12 | 20.9 / 8.11 |
| >=0.15 | 16.3 / 15.09 | 18.7 / 15.79 |
| all | 8.95 | 9.41 |

## Shot down by our bullets, INFERRED (bullet vanished with no hit, wall or pass seen; share of enemy bullets with a resolved outcome, every opponent weighs the same)

| arm | shot down % |
|---|---:|
| ctr | 12.67 |
| plt | 12.84 |

## Per opponent: hit-rate points of each arm over ctr, and what each stand feature explains (position / in-bin; the two effects add up to the gap on the bins both have; the share of the arm's and of the control's bullets in the other bins is dropped, in brackets)

| opponent | arm | hit % | arm - ctrl | wall pos / in-bin | dist pos / in-bin | sincerev pos / in-bin |
|---|---|---:|---:|---:|---:|---:|
| axeBots.HataMoto_3.09 | plt | 5.62 | -0.01 | -0.12 / +0.11 (0%, 0%) | -0.00 / -0.01 (0%, 0%) | +0.03 / -0.04 (0%, 0%) |
| barontrozo.BaronTrozo_1.7.6 | plt | 10.73 | +0.66 | -0.35 / +1.01 (0%, 0%) | +0.29 / +0.37 (0%, 0%) | -0.02 / +0.67 (0%, 0%) |
| catcat20.atom.Atom_0.51 | plt | 6.90 | +0.17 | -0.06 / +0.24 (0%, 0%) | +0.13 / +0.04 (0%, 0%) | +0.01 / +0.17 (0%, 0%) |
| cb.fire.Firestarter_2.0f | plt | 7.53 | +0.16 | -0.17 / +0.33 (0%, 0%) | +0.32 / -0.16 (0%, 0%) | +0.02 / +0.15 (0%, 0%) |
| cw.megas.Gridd_0.4 | plt | 5.60 | +0.54 | +0.09 / +0.45 (0%, 0%) | +0.33 / +0.22 (0%, 0%) | +0.08 / +0.47 (0%, 0%) |
| da.NewBGank_1.4 | plt | 5.00 | +0.16 | +0.12 / +0.03 (0%, 0%) | -0.02 / +0.18 (0%, 0%) | -0.00 / +0.16 (0%, 0%) |
| davidalves.PhoenixOS_1.1 | plt | 8.15 | -0.19 | +0.01 / -0.20 (0%, 0%) | +0.25 / -0.44 (0%, 0%) | +0.04 / -0.23 (0%, 0%) |
| demetrix.ForceMajeure_0.75 | plt | 8.87 | +0.08 | -0.24 / +0.32 (0%, 0%) | +0.19 / -0.11 (0%, 0%) | +0.03 / +0.06 (0%, 0%) |
| exauge.Leopard_1.1.019 | plt | 30.15 | +1.85 | +0.16 / +1.69 (0%, 0%) | +0.32 / +1.53 (0%, 0%) | +0.00 / +1.85 (0%, 0%) |
| fw.Number1_1.0b | plt | 2.49 | +0.43 | +0.02 / +0.41 (0%, 0%) | -0.03 / +0.46 (0%, 0%) | -0.01 / +0.44 (0%, 0%) |
| gadsky.Gadsky_1.01 | plt | 7.61 | +0.27 | +0.21 / +0.06 (0%, 0%) | +0.04 / +0.23 (0%, 0%) | +0.00 / +0.26 (0%, 0%) |
| jam.RaikoMX_0.32 | plt | 6.64 | -1.07 | +0.05 / -1.11 (0%, 0%) | -0.06 / -1.00 (0%, 0%) | +0.00 / -1.06 (0%, 0%) |
| mue.Ascendant_1.2.27 | plt | 9.09 | -0.02 | -0.30 / +0.28 (0%, 0%) | +0.35 / -0.37 (0%, 0%) | +0.03 / -0.05 (0%, 0%) |
| nova.Snow_1.0 | plt | 5.87 | -0.05 | +0.04 / -0.09 (0%, 0%) | +0.21 / -0.26 (0%, 0%) | +0.02 / -0.07 (0%, 0%) |
| pa3k.Viper_5.03 | plt | 8.79 | +0.81 | -0.03 / +0.84 (0%, 0%) | +0.34 / +0.47 (0%, 0%) | +0.10 / +0.71 (0%, 0%) |
| paulk.PaulV3_1.7 | plt | 9.24 | +0.67 | -0.14 / +0.81 (0%, 0%) | +0.39 / +0.29 (0%, 0%) | +0.02 / +0.65 (0%, 0%) |
| robin.SCALPBot_1.0 | plt | 3.69 | +0.41 | +0.15 / +0.26 (0%, 0%) | +0.18 / +0.22 (0%, 0%) | -0.04 / +0.45 (0%, 0%) |
| stelo.MatchupAGF_1.1 | plt | 50.26 | +4.51 | +1.84 / +2.66 (0%, 0%) | +1.06 / +3.45 (0%, 0%) | +0.05 / +4.46 (0%, 0%) |
| supersample.SuperSpinBot_1.0 | plt | 3.67 | +0.45 | -0.06 / +0.51 (0%, 0%) | +0.09 / +0.35 (0%, 0%) | -0.01 / +0.46 (0%, 0%) |
| test.Fuzzer_1.0.1 | plt | 5.02 | +0.29 | -0.07 / +0.37 (0%, 0%) | +0.10 / +0.19 (0%, 0%) | -0.15 / +0.44 (0%, 0%) |
| timmit.micro.TimXJ_0.22 | plt | 3.43 | +0.43 | +0.60 / -0.17 (0%, 0%) | +0.38 / +0.05 (0%, 0%) | +0.18 / +0.25 (0%, 0%) |
| voidious.Dookious_1.573c | plt | 6.61 | +0.01 | -0.27 / +0.28 (0%, 0%) | +0.27 / -0.26 (0%, 0%) | -0.01 / +0.01 (0%, 0%) |
| wcsv.Stampede_1.3.3 | plt | 5.34 | -0.07 | +0.49 / -0.56 (0%, 0%) | +0.26 / -0.34 (0%, 0%) | -0.04 / -0.03 (0%, 0%) |
| xander.cat.Mikey_1.2 | plt | 10.16 | +0.34 | -0.10 / +0.44 (0%, 0%) | +0.23 / +0.11 (0%, 0%) | -0.04 / +0.38 (0%, 0%) |
