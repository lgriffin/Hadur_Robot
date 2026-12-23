# Team bench

hadur117.HadurTeam 3.27tbd against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 680 over 48 battles (14.2 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 48 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| amz.TeamDeathTeam 1 | 24 | 84.9% | 288/288 | 100.0% | 0 | 458 | 0 | 1414/20457 | 0/8203 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 24 | 81.8% | 288/288 | 100.0% | 0 | 222 | 0 | 1442/24496 | 0/7975 | 0 |
| **All** | 48 | 83.4% | 576/576 | 100.0% | 0 | 680 | 0 | 2856/44953 | 0/16178 | 0 |

Members' team records (sums): teammate hits 1058, teammate bullet hits 2231, teammate collisions 28, shots held for the fire lane 8325, reports merged 2964410, drives fenced 606.
Engine's count of our bullets that hit one of our own members: 1549.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| amz.TeamDeathTeam 1 | 288 | 34.9% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 288 | 35.7% |
| **All** | 576 | 35.3% |

Data files written (any battle): hadur117/Hadur.data/health.hc

## Paired A/B: hadur117.HadurTeam 3.27tbd vs hadur117.HadurTeam 3.27bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| amz.TeamDeathTeam 1 | 84.9% ± 0.7 | 85.2% ± 1.1 | -0.3 ± 1.3 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 81.8% ± 1.0 | 80.9% ± 1.1 | +0.9 ± 1.5 |
| **All** | 83.4% ± 0.8 | 83.1% ± 1.0 | +0.3 ± 1.0 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| amz.TeamDeathTeam 1 | 24 of 24 | 24 of 24 | 24 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 100.0% ± 0.0 | 99.3% ± 0.8 | +0.7 ± 0.8 |
| Survival | 100.0% ± 0.0 | 99.3% ± 0.8 | +0.7 ± 0.8 |
| In-lane shots | 6.4% ± 0.4 | 6.1% ± 0.4 | +0.3 ± 0.5 |
| Focus fire | 35.3% ± 0.5 | 35.5% ± 0.6 | -0.2 ± 0.7 |
| Bullets on own members | 32.27 ± 1.81 | 32.96 ± 2.31 | -0.7 ± 3.2 |

## Team bench

hadur117.HadurTeam 3.27bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 653 over 48 battles (13.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 48 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| amz.TeamDeathTeam 1 | 24 | 85.2% | 286/288 | 99.3% | 0 | 453 | 0 | 1395/20723 | 0/8226 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 24 | 80.9% | 286/288 | 99.3% | 0 | 200 | 0 | 1374/24950 | 0/7916 | 0 |
| **All** | 48 | 83.1% | 572/576 | 99.3% | 0 | 653 | 0 | 2769/45673 | 0/16142 | 0 |

Members' team records (sums): teammate hits 1082, teammate bullet hits 2453, teammate collisions 4, shots held for the fire lane 8246, reports merged 3005130, drives fenced 646.
Engine's count of our bullets that hit one of our own members: 1582.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| amz.TeamDeathTeam 1 | 288 | 34.8% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 288 | 36.2% |
| **All** | 576 | 35.5% |

Data files written (any battle): hadur117/Hadur.data/health.hc
