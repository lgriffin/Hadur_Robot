#!/bin/bash
cd /home/user/Hadur_Robot/hadur-bench
while pgrep -f "label ty4" >/dev/null; do sleep 30; done
bash ./bench-top20.sh --skip-build --rounds 35 --cpu-constant 3272413 --parallel 2 --child-cpus 2 --failed-ok --force-memory --set panel-sx.txt --seeds 3 --seed-base 495000 --arms plans/sx.arms --out work/sx --label sx --shuffle-jobs > work/sx.log 2>&1
echo done > work/sx.done
