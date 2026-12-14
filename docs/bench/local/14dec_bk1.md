# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 24 | 24 | 82.73% | 0 | 4.0 |
| c | 24 | 24 | 82.76% | 1 | 3.6 |
| k1 | 24 | 24 | 68.04% | 5 | 3.5 |
| k2 | 24 | 24 | 63.82% | 20 | 3.9 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v1607, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 12 seed(s) an arm.
