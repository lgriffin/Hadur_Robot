# Team bench

hadur117.HadurTeam 3.26bk against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.80GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2215 over 24 battles (92.3 per battle, most in one battle 185). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 12 | 57.1% | 123/144 | 85.4% | 0 | 1450 | 0 | 429/18619 | 0/2754 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 65.3% | 126/144 | 87.5% | 0 | 765 | 0 | 816/13992 | 0/3185 | 0 |
| **All** | 24 | 61.2% | 249/288 | 86.5% | 0 | 2215 | 0 | 1245/32611 | 0/5939 | 0 |

Members' team records (sums): teammate hits 494, teammate bullet hits 1905, teammate collisions 2, shots held for the fire lane 4496, reports merged 1665176, drives fenced 478.
Engine's count of our bullets that hit one of our own members: 642.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 144 | 33.3% |
| ags.polylunar.Polylunar 1.6 | 144 | 33.5% |
| **All** | 288 | 33.4% |

Data files written (any battle): hadur117/Hadur.data/health.hc

## Paired A/B: hadur117.HadurTeam 3.26bk vs hadur117.HadurTeam 3.26bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 57.1% ± 4.0 | 57.0% ± 4.7 | +0.1 ± 5.7 |
| ags.polylunar.Polylunar 1.6 | 65.3% ± 3.4 | 61.8% ± 3.3 | +3.5 ± 4.0 |
| **All** | 61.2% ± 3.0 | 59.4% ± 2.9 | +1.8 ± 3.3 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 12 of 12 | 12 of 12 | 12 |
| ags.polylunar.Polylunar 1.6 | 12 of 12 | 12 of 12 | 12 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 86.5% ± 4.1 | 86.1% ± 5.4 | +0.3 ± 5.9 |
| Survival | 86.5% ± 4.1 | 86.1% ± 5.4 | +0.3 ± 5.9 |
| In-lane shots | 4.1% ± 0.8 | 4.1% ± 0.8 | -0.0 ± 0.4 |
| Focus fire | 33.4% ± 0.6 | 33.1% ± 0.5 | +0.3 ± 0.8 |
| Bullets on own members | 26.75 ± 3.50 | 22.58 ± 2.89 | +4.2 ± 3.5 |

## Team bench

hadur117.HadurTeam 3.26bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 2177 over 24 battles (90.7 per battle, most in one battle 209). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 12 | 57.0% | 119/144 | 82.6% | 0 | 1422 | 0 | 444/18061 | 0/2742 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 61.8% | 129/144 | 89.6% | 0 | 755 | 0 | 813/14206 | 0/2982 | 0 |
| **All** | 24 | 59.4% | 248/288 | 86.1% | 0 | 2177 | 0 | 1257/32267 | 0/5724 | 0 |

Members' team records (sums): teammate hits 423, teammate bullet hits 1675, teammate collisions 4, shots held for the fire lane 4416, reports merged 1598076, drives fenced 565.
Engine's count of our bullets that hit one of our own members: 542.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 144 | 33.1% |
| ags.polylunar.Polylunar 1.6 | 144 | 33.0% |
| **All** | 288 | 33.1% |

Data files written (any battle): hadur117/Hadur.data/health.hc
