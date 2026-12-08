# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 16 | 16 | 75.61% | 0 | 3.8 |
| c | 16 | 16 | 78.52% | 0 | 7.2 |
| cv | 16 | 16 | 80.95% | 0 | 8.9 |
| cx | 16 | 16 | 83.03% | 0 | 6.2 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 16. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 2 seed(s) an arm.
