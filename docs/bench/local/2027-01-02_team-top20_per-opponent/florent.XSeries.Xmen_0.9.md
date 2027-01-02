# florent.XSeries.Xmen 0.9 (team) vs hadur117.HadurTeam 3.27.4 [team-top20]

10 rounds a battle, 4 seeds, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|---|
| 1 | 79.0% | 10/10 | 100.0% | 0 | 417 | 0 | 24/2302 | 0/271 | 75.8% | +3.2 |
| 2 | 79.0% | 8/10 | 80.0% | 0 | 541 | 0 | 23/2365 | 0/273 | 74.3% | +4.6 |
| 3 | 75.5% | 8/10 | 80.0% | 0 | 363 | 0 | 22/1970 | 0/265 | 78.7% | -3.2 |
| 4 | 80.3% | 10/10 | 100.0% | 0 | 336 | 0 | 28/2056 | 0/274 | 77.3% | +3.1 |

Battles used: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean score share 78.5% ± 3.3, baseline 76.5% ± 3.0, paired diff +1.9 ± 5.5.

Skipped turns: 1657 over 4 battles (414.3 per battle, most in one battle 541). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

Focus fire (share of our bullet damage on the round's most-hit enemy, mean over 40 rounds): 33.5%.

## Team records (T), summed over the seeds

- Teammate hits: 69
- Teammate bullet hits: 1316
- Teammate collisions: 0
- Shots held for the fire lane: 617
- Reports merged: 473890
- Engine's count of our bullets that hit one of our own members: 91
- Drives fenced: 28

Members:

| Member | Teammate hits | Teammate bullet hits | Collisions | Shots held | Reports merged | Drives fenced |
|---|---|---|---|---|---|---|
| member-0 | 11 | 327 | 0 | 119 | 101026 | 11 |
| member-1 | 21 | 212 | 0 | 122 | 87509 | 1 |
| member-2 | 12 | 258 | 0 | 136 | 94323 | 3 |
| member-3 | 11 | 286 | 0 | 130 | 98358 | 4 |
| member-4 | 14 | 233 | 0 | 110 | 92674 | 9 |
