# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 96 | 96 | 84.57% | 0 | 11.2 |
| c | 96 | 96 | 84.62% | 0 | 11.6 |
| pla | 96 | 96 | 84.41% | 0 | 11.9 |
| plb | 96 | 96 | 84.16% | 0 | 11.4 |
| plc | 96 | 96 | 83.38% | 0 | 11.4 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 16. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false. Rounds 35, field 800x600, 4 seed(s) an arm.
