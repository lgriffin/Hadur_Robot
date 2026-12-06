# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| bb | 160 | 160 | 83.08% | 0 | 1.5 |
| c | 160 | 160 | 73.20% | 1 | 12.2 |
| dg | 160 | 160 | 77.37% | 0 | 0.1 |
| ic | 160 | 160 | 77.31% | 0 | 0.6 |
| ns | 160 | 160 | 83.25% | 0 | 0.6 |
| ru | 160 | 160 | 77.08% | 0 | 0.0 |
| sg | 160 | 160 | 72.89% | 2 | 13.9 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 16. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 4 seed(s) an arm.
