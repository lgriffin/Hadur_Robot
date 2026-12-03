# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 184 | 184 | 86.40% | 3 | 3.2 |
| c | 184 | 184 | 86.44% | 1 | 3.1 |
| fq | 184 | 184 | 86.11% | 3 | 3.4 |
| gl | 184 | 184 | 85.92% | 3 | 3.3 |
| hf | 184 | 184 | 86.50% | 1 | 3.2 |
| pk | 184 | 184 | 56.50% | 120 | 4.1 |
| pm | 184 | 184 | 86.28% | 2 | 3.6 |
| pmx | 184 | 184 | 86.71% | 1 | 3.3 |
| rp | 184 | 184 | 86.20% | 4 | 3.5 |
| sb | 184 | 184 | 84.85% | 4 | 3.4 |
| vj | 184 | 184 | 86.48% | 1 | 3.2 |
| x0 | 184 | 184 | 85.83% | 1 | 3.2 |
| zl | 184 | 184 | 86.08% | 2 | 3.4 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v1098, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 8 seed(s) an arm.
