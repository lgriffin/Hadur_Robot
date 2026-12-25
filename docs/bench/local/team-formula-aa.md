# Team bench

hadur117.HadurTeam 3.27.1aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 282 over 192 battles (1.5 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 192 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 48 | 57.7% | 489/576 | 84.9% | 0 | 103 | 0 | 1776/71814 | 0/11146 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 48 | 80.8% | 570/576 | 99.0% | 0 | 52 | 0 | 2803/49149 | 0/15810 | 0 |
| amz.TeamDeathTeam 1 | 48 | 85.2% | 575/576 | 99.8% | 0 | 61 | 0 | 2879/41547 | 0/16479 | 0 |
| lxx.ConceptATeam 0.8 | 48 | 93.5% | 576/576 | 100.0% | 0 | 66 | 0 | 1410/60745 | 0/16942 | 0 |
| **All** | 192 | 79.3% | 2210/2304 | 95.9% | 0 | 282 | 0 | 8868/223255 | 0/60377 | 0 |

Members' team records (sums): teammate hits 3617, teammate bullet hits 16488, teammate collisions 36, shots held for the fire lane 32285, reports merged 13256047, drives fenced 2121.
Engine's count of our bullets that hit one of our own members: 5088.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 576 | 32.8% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 576 | 35.4% |
| amz.TeamDeathTeam 1 | 576 | 35.1% |
| lxx.ConceptATeam 0.8 | 576 | 34.4% |
| **All** | 2304 | 34.4% |

Data files written (any battle): hadur117\Hadur.data\health.hc, lxx\ConceptA.data\ConceptA.properties

## Paired A/B: hadur117.HadurTeam 3.27.1aa vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 57.7% ± 1.5 | 57.5% ± 1.5 | +0.2 ± 1.6 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 80.8% ± 0.9 | 80.7% ± 0.9 | +0.0 ± 0.4 |
| amz.TeamDeathTeam 1 | 85.2% ± 0.6 | 85.3% ± 0.6 | -0.2 ± 0.5 |
| lxx.ConceptATeam 0.8 | 93.5% ± 0.4 | 93.5% ± 0.4 | +0.0 ± 0.2 |
| **All** | 79.3% ± 2.0 | 79.3% ± 2.0 | +0.0 ± 0.4 |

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
| Rounds won | 95.9% ± 1.2 | 95.7% ± 1.2 | +0.2 ± 0.8 |
| Survival | 95.9% ± 1.2 | 95.7% ± 1.2 | +0.2 ± 0.8 |
| In-lane shots | 4.4% ± 0.3 | 4.3% ± 0.3 | +0.0 ± 0.1 |
| Focus fire | 34.4% ± 0.3 | 34.4% ± 0.3 | +0.0 ± 0.2 |
| Bullets on own members | 26.50 ± 1.12 | 25.68 ± 1.05 | +0.8 ± 0.6 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 257 over 192 battles (1.3 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 192 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 48 | 57.5% | 486/576 | 84.4% | 0 | 103 | 0 | 1707/70871 | 0/11123 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 48 | 80.7% | 569/576 | 98.8% | 0 | 52 | 0 | 2748/49164 | 0/15821 | 0 |
| amz.TeamDeathTeam 1 | 48 | 85.3% | 575/576 | 99.8% | 0 | 49 | 0 | 2875/41119 | 0/16499 | 0 |
| lxx.ConceptATeam 0.8 | 48 | 93.5% | 576/576 | 100.0% | 0 | 53 | 0 | 1393/60290 | 0/16939 | 0 |
| **All** | 192 | 79.3% | 2206/2304 | 95.7% | 0 | 257 | 0 | 8723/221444 | 0/60382 | 0 |

Members' team records (sums): teammate hits 3530, teammate bullet hits 16194, teammate collisions 28, shots held for the fire lane 32083, reports merged 13191046, drives fenced 2080.
Engine's count of our bullets that hit one of our own members: 4930.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 576 | 33.1% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 576 | 35.2% |
| amz.TeamDeathTeam 1 | 576 | 34.9% |
| lxx.ConceptATeam 0.8 | 576 | 34.3% |
| **All** | 2304 | 34.4% |

Data files written (any battle): hadur117\Hadur.data\health.hc, lxx\ConceptA.data\ConceptA.properties
