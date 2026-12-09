#!/usr/bin/env bash
cd "$(dirname "$0")"
bash ./bench-top20.sh --skip-build --rounds 35 --cpu-constant 3272413 --parallel 2 --child-cpus 2 --failed-ok --force-memory --set panel-ty.txt --seeds 12 --seed-base 472001 --arms plans/au.arms --out work/au --label au --shuffle-jobs
bash ./bench-top20.sh --skip-build --rounds 35 --cpu-constant 3272413 --parallel 2 --child-cpus 2 --failed-ok --force-memory --set panel-sx3.txt --seeds 8 --seed-base 498000 --arms plans/sx2.arms --out work/sx2 --label sx2 --shuffle-jobs
touch work/chain-au.done
