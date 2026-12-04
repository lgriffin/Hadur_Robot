# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 4800 | 4800 | 87.01% | 2 | 11.7 |
| c | 4800 | 4800 | 86.95% | 8 | 11.7 |
| kgdm | 4800 | 4800 | 87.00% | 8 | 11.8 |
| kgk2 | 4800 | 4800 | 86.89% | 8 | 11.8 |
| kgk4 | 4800 | 4800 | 87.07% | 9 | 11.8 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 16. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false. Rounds 35, field 800x600, 48 seed(s) an arm.
