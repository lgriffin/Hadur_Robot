# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 12 | 12 | 38.17% | 1 | 18.2 |
| c | 12 | 12 | 40.67% | 2 | 29.3 |
| d260 | 12 | 12 | 29.02% | 4 | 8.8 |
| d300 | 12 | 12 | 28.98% | 2 | 8.3 |
| d350 | 12 | 12 | 28.85% | 0 | 13.7 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v1607, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 12 seed(s) an arm.
