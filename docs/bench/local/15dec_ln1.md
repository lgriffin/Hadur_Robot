# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 24 | 24 | 82.92% | 0 | 4.8 |
| c | 24 | 24 | 83.38% | 0 | 4.4 |
| l1 | 24 | 24 | 71.31% | 4 | 5.3 |
| l2 | 24 | 24 | 68.41% | 5 | 5.3 |
| l3 | 24 | 24 | 69.85% | 5 | 4.9 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v1782, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 12 seed(s) an arm.
