# abc.ShadowTeam 3.83 (team) vs hadur117.HadurTeam 3.27.4 [team-top20]

10 rounds a battle, 4 seeds, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|---|
| 1 | 68.3% | 8/10 | 80.0% | 0 | 950 | 0 | 11/2949 | 0/245 | 69.0% | -0.6 |
| 2 | 77.0% | 8/10 | 80.0% | 0 | 651 | 0 | 16/2988 | 0/274 | 74.1% | +2.9 |
| 3 | 75.5% | 8/10 | 80.0% | 0 | 552 | 0 | 21/2821 | 0/268 | 73.2% | +2.3 |
| 4 | 65.1% | 6/10 | 60.0% | 0 | 589 | 0 | 13/2472 | 0/237 | 67.9% | -2.8 |

Battles used: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean score share 71.5% ± 9.0, baseline 71.0% ± 4.9, paired diff +0.4 ± 4.2.

Skipped turns: 2742 over 4 battles (685.5 per battle, most in one battle 950). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

Focus fire (share of our bullet damage on the round's most-hit enemy, mean over 40 rounds): 31.9%.

## Team records (T), summed over the seeds

- Teammate hits: 89
- Teammate bullet hits: 1533
- Teammate collisions: 0
- Shots held for the fire lane: 919
- Reports merged: 577722
- Engine's count of our bullets that hit one of our own members: 107
- Drives fenced: 47

Members:

| Member | Teammate hits | Teammate bullet hits | Collisions | Shots held | Reports merged | Drives fenced |
|---|---|---|---|---|---|---|
| member-0 | 14 | 374 | 0 | 146 | 125519 | 8 |
| member-1 | 20 | 254 | 0 | 178 | 106600 | 6 |
| member-2 | 14 | 286 | 0 | 191 | 113193 | 14 |
| member-3 | 14 | 315 | 0 | 215 | 116206 | 1 |
| member-4 | 27 | 304 | 0 | 189 | 116204 | 18 |
