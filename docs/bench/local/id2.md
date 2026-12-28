# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 6 | 6 | 85.71% | 0 | 0.0 |
| c | 6 | 6 | 85.82% | 0 | 0.0 |
| s2 | 6 | 6 | 85.57% | 0 | 0.0 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=19634478 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G. Rounds 35, field 800x600, 1 seed(s) an arm.
