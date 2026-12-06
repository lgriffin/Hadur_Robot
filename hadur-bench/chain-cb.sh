#!/bin/bash
cd /home/user/Hadur_Robot/hadur-bench
python3 tools/config_tune.py --panel panel-cb-amc.txt --work work/tune-cb5 --seed-base 434000 --grid plans/cb5-grid.txt --seeds1 12 > work/tune-cb5.log 2>&1
bash ./bench-top20.sh --skip-build --rounds 35 --cpu-constant 3272413 --parallel 2 --child-cpus 2 --failed-ok --force-memory --set panel-cb-amc.txt --seeds 6 --seed-base 435000 --arms plans/cbd.arms --out work/cb-amc-dg --label cbamc --shuffle-jobs > work/cb-amc-dg.log 2>&1
for p in a b c; do
  sh ./fetch-opponents.sh --set panel-cb4$p.txt >/dev/null 2>&1
  bash ./bench-top20.sh --skip-build --rounds 35 --cpu-constant 3272413 --parallel 2 --child-cpus 2 --failed-ok --force-memory --set panel-cb4$p.txt --seeds 2 --seed-base 436000 --arms plans/cbd.arms --out work/cb4$p --label cb4$p --shuffle-jobs > work/cb4$p.log 2>&1
done
echo CHAIN-DONE > work/chain-cb.done
