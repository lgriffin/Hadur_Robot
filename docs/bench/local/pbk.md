# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| c1 | 6 | 6 | 85.20% | 0 | 4.7 |
| c2 | 6 | 6 | 87.62% | 0 | 3.5 |
| nf | 6 | 6 | 97.46% | 0 | 0.7 |
| pf | 6 | 6 | 98.34% | 0 | 0.7 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G. Rounds 35, field 800x600, 6 seed(s) an arm.
