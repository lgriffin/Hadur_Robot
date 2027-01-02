# ustimaw.NightmareTeam 3.3 (team) vs hadur117.HadurTeam 3.27.4 [team-top20]

10 rounds a battle, 4 seeds, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|---|
| 1 | 51.0% | 8/10 | 80.0% | 0 | 243 | 0 | 43/1259 | 0/171 | 62.0% | -11.0 |
| 2 | 57.6% | 7/10 | 70.0% | 0 | 329 | 0 | 27/1223 | 0/198 | 66.8% | -9.3 |
| 3 | 64.3% | 10/10 | 100.0% | 0 | 446 | 0 | 28/1178 | 0/211 | 59.3% | +5.0 |
| 4 | 57.4% | 9/10 | 90.0% | 0 | 343 | 0 | 38/1050 | 0/192 | 62.9% | -5.6 |

Battles used: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean score share 57.6% ± 8.6, baseline 62.8% ± 4.9, paired diff -5.2 ± 11.4.

Skipped turns: 1361 over 4 battles (340.3 per battle, most in one battle 446). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

Focus fire (share of our bullet damage on the round's most-hit enemy, mean over 40 rounds): 32.7%.

## Team records (T), summed over the seeds

- Teammate hits: 56
- Teammate bullet hits: 224
- Teammate collisions: 0
- Shots held for the fire lane: 497
- Reports merged: 221154
- Engine's count of our bullets that hit one of our own members: 62
- Drives fenced: 32

Members:

| Member | Teammate hits | Teammate bullet hits | Collisions | Shots held | Reports merged | Drives fenced |
|---|---|---|---|---|---|---|
| member-0 | 18 | 71 | 0 | 118 | 53974 | 9 |
| member-1 | 10 | 32 | 0 | 68 | 39684 | 0 |
| member-2 | 11 | 36 | 0 | 88 | 42313 | 5 |
| member-3 | 8 | 45 | 0 | 100 | 39845 | 0 |
| member-4 | 9 | 40 | 0 | 123 | 45338 | 18 |
