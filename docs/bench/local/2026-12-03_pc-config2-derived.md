# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 672 | 672 | 87.07% | 0 | 8.1 |
| c | 672 | 672 | 86.88% | 0 | 8.1 |
| kdb | 672 | 672 | 86.16% | 0 | 8.2 |
| kdd | 672 | 672 | 87.18% | 1 | 8.2 |
| kdp | 672 | 672 | 86.16% | 0 | 8.1 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 16. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false. Rounds 35, field 800x600, 48 seed(s) an arm.
