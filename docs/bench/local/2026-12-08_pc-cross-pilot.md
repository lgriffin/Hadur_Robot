# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 16 | 16 | 75.88% | 0 | 11.8 |
| c | 16 | 16 | 75.84% | 0 | 11.3 |
| cx | 16 | 16 | 82.27% | 0 | 11.8 |
| sv | 16 | 16 | 79.25% | 0 | 11.4 |
| svk | 16 | 16 | 85.01% | 0 | 13.3 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 16. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 2 seed(s) an arm.
