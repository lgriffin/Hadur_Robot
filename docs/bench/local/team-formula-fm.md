# Team bench

hadur117.HadurTeam 3.27.1fm against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 192 battles (1.5 per battle, most in one battle 5). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 192 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 48 | 59.0% | 518/576 | 89.9% | 0 | 102 | 0 | 1849/71274 | 0/11306 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 48 | 83.1% | 573/576 | 99.5% | 0 | 60 | 0 | 2917/47657 | 0/16019 | 0 |
| amz.TeamDeathTeam 1 | 48 | 85.5% | 576/576 | 100.0% | 0 | 57 | 0 | 2853/40789 | 0/16441 | 0 |
| lxx.ConceptATeam 0.8 | 48 | 94.2% | 576/576 | 100.0% | 0 | 64 | 0 | 1275/61153 | 0/17018 | 0 |
| **All** | 192 | 80.4% | 2243/2304 | 97.4% | 0 | 283 | 0 | 8894/220873 | 0/60784 | 0 |

Members' team records (sums): teammate hits 3373, teammate bullet hits 16188, teammate collisions 16, shots held for the fire lane 32500, reports merged 13147706, drives fenced 3191.
Engine's count of our bullets that hit one of our own members: 4843.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 576 | 32.9% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 576 | 34.9% |
| amz.TeamDeathTeam 1 | 576 | 35.0% |
| lxx.ConceptATeam 0.8 | 576 | 33.5% |
| **All** | 2304 | 34.1% |

Data files written (any battle): hadur117\Hadur.data\health.hc, lxx\ConceptA.data\ConceptA.properties

## Paired A/B: hadur117.HadurTeam 3.27.1fm vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 59.0% ± 1.2 | 57.5% ± 1.8 | +1.5 ± 1.8 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 83.1% ± 0.8 | 80.5% ± 0.9 | +2.6 ± 1.0 |
| amz.TeamDeathTeam 1 | 85.5% ± 0.6 | 85.2% ± 0.6 | +0.3 ± 0.9 |
| lxx.ConceptATeam 0.8 | 94.2% ± 0.5 | 93.5% ± 0.5 | +0.7 ± 0.7 |
| **All** | 80.4% ± 1.9 | 79.2% ± 2.0 | +1.3 ± 0.6 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 48 of 48 | 48 of 48 | 48 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 48 of 48 | 48 of 48 | 48 |
| amz.TeamDeathTeam 1 | 48 of 48 | 48 of 48 | 48 |
| lxx.ConceptATeam 0.8 | 48 of 48 | 48 of 48 | 48 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 97.4% ± 0.9 | 95.8% ± 1.3 | +1.6 ± 1.1 |
| Survival | 97.4% ± 0.9 | 95.8% ± 1.3 | +1.6 ± 1.1 |
| In-lane shots | 4.5% ± 0.3 | 4.4% ± 0.3 | +0.1 ± 0.2 |
| Focus fire | 34.1% ± 0.3 | 34.2% ± 0.3 | -0.2 ± 0.3 |
| Bullets on own members | 25.22 ± 1.12 | 26.11 ± 1.07 | -0.9 ± 1.1 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 280 over 192 battles (1.5 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 192 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 48 | 57.5% | 487/576 | 84.5% | 0 | 105 | 0 | 1765/71343 | 0/11104 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 48 | 80.5% | 569/576 | 98.8% | 0 | 51 | 0 | 2763/49440 | 0/15780 | 0 |
| amz.TeamDeathTeam 1 | 48 | 85.2% | 575/576 | 99.8% | 0 | 61 | 0 | 2889/41229 | 0/16459 | 0 |
| lxx.ConceptATeam 0.8 | 48 | 93.5% | 576/576 | 100.0% | 0 | 63 | 0 | 1416/60724 | 0/16924 | 0 |
| **All** | 192 | 79.2% | 2207/2304 | 95.8% | 0 | 280 | 0 | 8833/222736 | 0/60267 | 0 |

Members' team records (sums): teammate hits 3573, teammate bullet hits 16328, teammate collisions 24, shots held for the fire lane 32290, reports merged 13239622, drives fenced 2374.
Engine's count of our bullets that hit one of our own members: 5013.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 576 | 32.8% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 576 | 35.3% |
| amz.TeamDeathTeam 1 | 576 | 34.7% |
| lxx.ConceptATeam 0.8 | 576 | 34.1% |
| **All** | 2304 | 34.2% |

Data files written (any battle): hadur117\Hadur.data\health.hc, lxx\ConceptA.data\ConceptA.properties
