#!/usr/bin/env bash
cd "$(dirname "$0")"
for i in 1 2 3 4 5 6; do
  bash ./bench-top20.sh --skip-build --rounds 35 --cpu-constant 3272413 --parallel 2 --child-cpus 2 --failed-ok --force-memory --set panel-cps1.txt --seeds 4 --seed-base 473001 --arms plans/cps4.arms --out work/cps4 --label cps4 --shuffle-jobs
  [ -f work/cps4/arms.tsv ] && break
done
touch work/cps4.done
rm -f work/sx2.done
bash ./bench-top20.sh --skip-build --rounds 35 --cpu-constant 3272413 --parallel 2 --child-cpus 2 --failed-ok --force-memory --set panel-sx3.txt --seeds 8 --seed-base 498000 --arms plans/sx2.arms --out work/sx2 --label sx2 --shuffle-jobs
touch work/sx2.done
