# mn.CombatTeam 3.25.0 (team) vs hadur117.HadurTeam 3.27.4 [team-top20]

10 rounds a battle, 4 seeds, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|---|
| 1 | 62.8% | 4/10 | 40.0% | 0 | 853 | 0 | 10/3064 | 0/234 | 77.2% | -14.4 |
| 2 | 61.4% | 5/10 | 50.0% | 0 | 1055 | 0 | 6/3103 | 0/227 | 59.1% | +2.3 |
| 3 | 69.2% | 6/10 | 60.0% | 0 | 829 | 0 | 16/3069 | 0/248 | 61.9% | +7.4 |
| 4 | 70.0% | 7/10 | 70.0% | 0 | 673 | 0 | 13/2611 | 0/244 | 70.6% | -0.6 |

Battles used: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean score share 65.9% ± 7.0, baseline 67.2% ± 13.2, paired diff -1.4 ± 14.8.

Skipped turns: 3410 over 4 battles (852.5 per battle, most in one battle 1055). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

Focus fire (share of our bullet damage on the round's most-hit enemy, mean over 40 rounds): 33.5%.

## Team records (T), summed over the seeds

- Teammate hits: 89
- Teammate bullet hits: 1398
- Teammate collisions: 0
- Shots held for the fire lane: 941
- Reports merged: 582461
- Engine's count of our bullets that hit one of our own members: 100
- Drives fenced: 18

Members:

| Member | Teammate hits | Teammate bullet hits | Collisions | Shots held | Reports merged | Drives fenced |
|---|---|---|---|---|---|---|
| member-0 | 17 | 338 | 0 | 193 | 132077 | 8 |
| member-1 | 15 | 234 | 0 | 148 | 104660 | 2 |
| member-2 | 15 | 290 | 0 | 213 | 117187 | 0 |
| member-3 | 21 | 310 | 0 | 201 | 122197 | 2 |
| member-4 | 21 | 226 | 0 | 186 | 106340 | 6 |
