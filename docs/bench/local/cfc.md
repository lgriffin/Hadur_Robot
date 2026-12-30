# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| c1 | 24 | 24 | 97.23% | 0 | 0.6 |
| c2 | 24 | 24 | 96.90% | 0 | 0.6 |
| cf | 24 | 24 | 97.58% | 0 | 0.4 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G. Rounds 35, field 800x600, 24 seed(s) an arm.
