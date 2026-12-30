# Turn log: what the skipped turns are, per arm

| arm | battles | mean turn us | turns over 3 ms a battle | skips a battle | first skips | our turn long in the core call | our turn long outside the core call | no long turn of ours (stall outside our code) |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| cl | 24 | 187 | 6.5 | 14.0 | 72 | 33% | 0% | 67% |
| sl | 24 | 112 | 5.0 | 14.5 | 74 | 35% | 0% | 65% |
