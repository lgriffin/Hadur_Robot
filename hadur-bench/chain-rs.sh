#!/bin/bash
cd /home/user/Hadur_Robot/hadur-bench
while [ ! -f work/sh2.done ]; do sleep 60; done
python3 tools/config_tune.py --panel panel-ws.txt --work work/tune-rs --seed-base 497000 --grid plans/rs-grid.txt --seeds1 6 --seeds2 12 --seeds3 12 > work/tune-rs.log 2>&1
echo done > work/rs.done
