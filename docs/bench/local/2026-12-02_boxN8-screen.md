# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 438 | 438 | 86.01% | 2 | 3.6 |
| c | 438 | 438 | 86.03% | 6 | 3.5 |
| gl | 438 | 438 | 85.91% | 7 | 3.6 |
| pm | 438 | 438 | 86.23% | 2 | 4.0 |
| pmx | 438 | 438 | 86.05% | 12 | 4.3 |
| vj | 438 | 438 | 86.11% | 4 | 3.7 |
| zl | 438 | 438 | 86.05% | 6 | 3.7 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v1098, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 6 seed(s) an arm.
