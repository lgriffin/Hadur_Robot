# Team bench

hadur117.HadurTeam 3.27tfo against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 434 over 24 battles (18.1 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 56.7% | 241/288 | 83.7% | 0 | 434 | 0 | 952/36583 | 0/5501 | 0 |
| **All** | 24 | 56.7% | 241/288 | 83.7% | 0 | 434 | 0 | 952/36583 | 0/5501 | 0 |

Members' team records (sums): teammate hits 332, teammate bullet hits 2039, teammate collisions 4, shots held for the fire lane 3884, reports merged 1713260, drives fenced 282.
Engine's count of our bullets that hit one of our own members: 436.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 33.2% |
| **All** | 288 | 33.2% |

Data files written (any battle): hadur117/Hadur.data/health.hc

## Paired A/B: hadur117.HadurTeam 3.27tfo vs hadur117.HadurTeam 3.27bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 56.7% ± 2.4 | 58.5% ± 2.1 | -1.7 ± 3.0 |
| **All** | 56.7% ± 2.4 | 58.5% ± 2.1 | -1.7 ± 3.0 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 83.7% ± 6.0 | 88.5% ± 3.3 | -4.9 ± 6.7 |
| Survival | 83.7% ± 6.0 | 88.5% ± 3.3 | -4.9 ± 6.7 |
| In-lane shots | 2.6% ± 0.2 | 2.4% ± 0.2 | +0.3 ± 0.3 |
| Focus fire | 33.2% ± 0.5 | 32.8% ± 0.6 | +0.5 ± 0.7 |
| Bullets on own members | 18.17 ± 2.34 | 18.04 ± 1.91 | +0.1 ± 2.2 |

## Team bench

hadur117.HadurTeam 3.27bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 426 over 24 battles (17.8 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 58.5% | 255/288 | 88.5% | 0 | 426 | 0 | 859/36426 | 0/5619 | 0 |
| **All** | 24 | 58.5% | 255/288 | 88.5% | 0 | 426 | 0 | 859/36426 | 0/5619 | 0 |

Members' team records (sums): teammate hits 355, teammate bullet hits 1812, teammate collisions 4, shots held for the fire lane 3938, reports merged 1693644, drives fenced 468.
Engine's count of our bullets that hit one of our own members: 433.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 32.8% |
| **All** | 288 | 32.8% |

Data files written (any battle): hadur117/Hadur.data/health.hc
