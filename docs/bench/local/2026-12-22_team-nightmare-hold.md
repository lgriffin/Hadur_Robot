# Team bench

hadur117.HadurTeam 3.27th against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.80GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 6917 over 24 battles (288.2 per battle, most in one battle 541). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 51.9% | 220/288 | 76.4% | 0 | 6917 | 0 | 881/36246 | 0/4983 | 0 |
| **All** | 24 | 51.9% | 220/288 | 76.4% | 0 | 6917 | 0 | 881/36246 | 0/4983 | 0 |

Members' team records (sums): teammate hits 327, teammate bullet hits 1699, teammate collisions 4, shots held for the fire lane 4077, reports merged 1649274, drives fenced 375.
Engine's count of our bullets that hit one of our own members: 420.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 32.9% |
| **All** | 288 | 32.9% |

Data files written (any battle): hadur117/Hadur.data/health.hc

## Paired A/B: hadur117.HadurTeam 3.27th vs hadur117.HadurTeam 3.27bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 51.9% ± 2.1 | 56.0% ± 1.8 | -4.1 ± 2.7 |
| **All** | 51.9% ± 2.1 | 56.0% ± 1.8 | -4.1 ± 2.7 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 76.4% ± 5.2 | 82.6% ± 3.1 | -6.3 ± 5.5 |
| Survival | 76.4% ± 5.2 | 82.6% ± 3.1 | -6.3 ± 5.5 |
| In-lane shots | 2.4% ± 0.3 | 2.6% ± 0.3 | -0.2 ± 0.4 |
| Focus fire | 32.9% ± 0.6 | 33.1% ± 0.7 | -0.2 ± 0.9 |
| Bullets on own members | 17.50 ± 1.79 | 19.33 ± 2.14 | -1.8 ± 3.1 |

## Team bench

hadur117.HadurTeam 3.27bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 6686 over 24 battles (278.6 per battle, most in one battle 539). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 56.0% | 238/288 | 82.6% | 0 | 6686 | 0 | 949/36216 | 0/5411 | 0 |
| **All** | 24 | 56.0% | 238/288 | 82.6% | 0 | 6686 | 0 | 949/36216 | 0/5411 | 0 |

Members' team records (sums): teammate hits 362, teammate bullet hits 1911, teammate collisions 4, shots held for the fire lane 3948, reports merged 1667601, drives fenced 381.
Engine's count of our bullets that hit one of our own members: 464.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 33.1% |
| **All** | 288 | 33.1% |

Data files written (any battle): hadur117/Hadur.data/health.hc
