# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 1 | 1 | 94.89% | 0 | 2.0 |
| ah1 | 1 | 1 | 82.31% | 0 | 2.0 |
| ah2 | 1 | 1 | 88.45% | 0 | 3.0 |
| c | 1 | 1 | 96.89% | 0 | 1.0 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v1782, no other Robocode JVMs running, parallel 1. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 1 seed(s) an arm.
