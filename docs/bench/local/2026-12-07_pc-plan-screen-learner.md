# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 576 | 576 | 84.44% | 0 | 11.5 |
| c | 576 | 576 | 84.76% | 0 | 11.4 |
| pla | 576 | 576 | 84.34% | 0 | 11.5 |
| plb | 576 | 576 | 83.78% | 0 | 11.6 |
| plc | 576 | 576 | 83.26% | 0 | 11.5 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 16. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 24 seed(s) an arm.
