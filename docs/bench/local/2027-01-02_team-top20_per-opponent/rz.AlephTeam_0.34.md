# rz.AlephTeam 0.34 (team) vs hadur117.HadurTeam 3.27.4 [team-top20]

10 rounds a battle, 4 seeds, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|---|
| 1 | 69.7% | 7/10 | 70.0% | 0 | 597 | 0 | 10/2603 | 0/252 | 62.2% | +7.5 |
| 2 | 72.6% | 8/10 | 80.0% | 0 | 527 | 0 | 13/2422 | 0/259 | 78.1% | -5.5 |
| 3 | 71.8% | 8/10 | 80.0% | 0 | 649 | 0 | 12/2491 | 0/255 | 73.1% | -1.3 |
| 4 | 64.5% | 5/10 | 50.0% | 0 | 829 | 0 | 8/2504 | 0/240 | 72.8% | -8.3 |

Battles used: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean score share 69.7% ± 5.8, baseline 71.5% ± 10.6, paired diff -1.9 ± 10.9.

Skipped turns: 2602 over 4 battles (650.5 per battle, most in one battle 829). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

Focus fire (share of our bullet damage on the round's most-hit enemy, mean over 40 rounds): 33.2%.

## Team records (T), summed over the seeds

- Teammate hits: 96
- Teammate bullet hits: 1326
- Teammate collisions: 0
- Shots held for the fire lane: 800
- Reports merged: 534201
- Engine's count of our bullets that hit one of our own members: 109
- Drives fenced: 20

Members:

| Member | Teammate hits | Teammate bullet hits | Collisions | Shots held | Reports merged | Drives fenced |
|---|---|---|---|---|---|---|
| member-0 | 7 | 291 | 0 | 132 | 114618 | 8 |
| member-1 | 17 | 251 | 0 | 151 | 106888 | 2 |
| member-2 | 36 | 277 | 0 | 175 | 109847 | 0 |
| member-3 | 16 | 265 | 0 | 158 | 100087 | 4 |
| member-4 | 20 | 242 | 0 | 184 | 102761 | 6 |
