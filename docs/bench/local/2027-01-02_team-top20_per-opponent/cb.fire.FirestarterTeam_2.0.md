# cb.fire.FirestarterTeam 2.0 (team) vs hadur117.HadurTeam 3.27.4 [team-top20]

10 rounds a battle, 4 seeds, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|---|
| 1 | 61.4% | 5/10 | 50.0% | 0 | 447 | 0 | 11/2126 | 0/221 | 60.6% | +0.9 |
| 2 | 56.8% | 4/10 | 40.0% | 0 | 450 | 0 | 12/2192 | 0/208 | 65.6% | -8.8 |
| 3 | 66.2% | 6/10 | 60.0% | 0 | 407 | 0 | 11/2446 | 0/238 | 65.7% | +0.5 |
| 4 | 63.4% | 4/10 | 40.0% | 0 | 539 | 0 | 6/2687 | 0/234 | 67.0% | -3.6 |

Battles used: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean score share 62.0% ± 6.3, baseline 64.7% ± 4.5, paired diff -2.7 ± 7.2.

Skipped turns: 1843 over 4 battles (460.8 per battle, most in one battle 539). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

Focus fire (share of our bullet damage on the round's most-hit enemy, mean over 40 rounds): 34.3%.

## Team records (T), summed over the seeds

- Teammate hits: 75
- Teammate bullet hits: 1164
- Teammate collisions: 0
- Shots held for the fire lane: 725
- Reports merged: 530961
- Engine's count of our bullets that hit one of our own members: 100
- Drives fenced: 40

Members:

| Member | Teammate hits | Teammate bullet hits | Collisions | Shots held | Reports merged | Drives fenced |
|---|---|---|---|---|---|---|
| member-0 | 10 | 264 | 0 | 115 | 113846 | 8 |
| member-1 | 13 | 218 | 0 | 164 | 97370 | 3 |
| member-2 | 16 | 208 | 0 | 156 | 105196 | 9 |
| member-3 | 16 | 236 | 0 | 155 | 108402 | 8 |
| member-4 | 20 | 238 | 0 | 135 | 106147 | 12 |
