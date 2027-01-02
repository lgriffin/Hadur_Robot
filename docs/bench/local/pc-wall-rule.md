# pc-wall-rule: the wall rule (mov.search=1) on the path mover

**ON FOR EVERY PATH-MOVER ROBOT.** Left out: none.

Share points, mean over robots, 95% interval over robots, 16 seeds under 90 and 8 at 90 or more.

| robots | n | v master | v copy | v both | copy v master (band) | extra skips a battle | |
|---|---:|---:|---:|---:|---:|---:|---|
| strong (under 90) | 71 | +0.83 (+0.58..+1.09) | +0.94 (+0.70..+1.19) | +0.89 (+0.66..+1.12) | -0.11 (0.43) | -0.1 | PASS |
| ordinary (90 or more) | 30 | +0.10 (-0.07..+0.27) | -0.06 (-0.27..+0.15) | +0.02 (-0.14..+0.18) | +0.16 (0.94) | +0.3 | PASS |

APS before any robot is left out: under 90 +0.052 +-0.013, 90 or more +0.003 +-0.022.

Robots the rule was chosen on, read apart: jk.melee.Neuromancer 7.12 +2.91 (+1.59..+4.23).

## Second stage, 24 fresh seeds alone

| robot | role | v master | v copy | v both | |
|---|---|---:|---:|---:|---|
| eem.EvBotNG v12.8 | strong | +1.79 (-0.33..+3.91) | +2.31 (+0.30..+4.33) | +2.05 (+0.17..+3.93) | stays |
| demetrix.nano.SledgeHammer 0.22 | strong | +0.25 (-0.72..+1.22) | +0.46 (-0.28..+1.20) | +0.36 (-0.40..+1.11) | stays |
| robar.micro.Topaz 0.25 | strong | +1.41 (+0.08..+2.73) | +1.17 (-0.92..+3.25) | +1.29 (-0.27..+2.84) | stays |
| jab.micro.Sanguijuela 0.8 | strong | +0.04 (-0.90..+0.98) | -0.53 (-1.47..+0.41) | -0.25 (-0.96..+0.47) | stays |
| sul.Bicephal 1.2 | strong | -0.33 (-1.00..+0.35) | -0.13 (-0.96..+0.71) | -0.23 (-0.89..+0.44) | stays |
| qohnil.blot.BlotBot 3.61 | strong | +0.26 (-1.06..+1.58) | +0.33 (-0.86..+1.52) | +0.30 (-0.76..+1.35) | stays |
| jk.nano.Machete 2.0 | strong | -0.10 (-0.81..+0.60) | -0.11 (-0.94..+0.72) | -0.11 (-0.79..+0.58) | stays |
| GarmBox.Oranges 1.0.1 | ordinary | +0.34 (-0.14..+0.82) | +0.61 (+0.09..+1.14) | +0.48 (+0.10..+0.85) | stays |
| Legend.BoulderZY 1.4.9 | ordinary | +0.43 (-0.17..+1.04) | +0.52 (-0.11..+1.15) | +0.48 (-0.03..+0.99) | stays |
| com.arsenic.NewTest 1.0 | ordinary | -0.07 (-0.35..+0.21) | -0.24 (-0.57..+0.09) | -0.15 (-0.40..+0.09) | stays |
| dcs.Eater_of_Worlds_Mini 1.0 | ordinary | -0.29 (-0.83..+0.26) | -0.47 (-0.98..+0.05) | -0.38 (-0.86..+0.10) | stays |
| hvilela.HVilela 0.9 | ordinary | +0.02 (-0.15..+0.18) | +0.02 (-0.17..+0.20) | +0.02 (-0.14..+0.18) | stays |
| spinnercat.mega.Tardis 1.2 | ordinary | -1.28 (-3.84..+1.27) | +0.38 (-2.18..+2.93) | -0.45 (-2.53..+1.63) | stays |
| suh.nano.AngularMirrorC 1.00 | ordinary | +0.97 (-0.18..+2.11) | +0.71 (-0.25..+1.66) | +0.84 (-0.02..+1.69) | stays |
| uccc.Dorito 1.12 | ordinary | +0.36 (-0.04..+0.76) | +0.01 (-0.26..+0.29) | +0.19 (-0.07..+0.44) | stays |
| xiongan.Xiongan 1.1 | ordinary | +0.17 (-0.43..+0.77) | -0.23 (-0.74..+0.27) | -0.03 (-0.51..+0.45) | stays |
All three arms were built from master at f674d7c80a107604e7cc8382b869ebb7cf2948c8.
