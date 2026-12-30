#!/usr/bin/env bash
set -e
mkdir -p bisect
cp ../hadur-robot/target/hadur117.Hadur_3.27.3.jar bisect/
bash ./build-ablation.sh aa
CONFIG=plans/matrix/pool-r5-p1.cfg CONFIG_SUFFIX=p1 bash ./build-ablation.sh raceauto,cfglist
CONFIG=plans/matrix/pool-r5-p2.cfg CONFIG_SUFFIX=p2 bash ./build-ablation.sh cfglist
CONFIG=plans/matrix/pool-r5-p3.cfg CONFIG_SUFFIX=p3 bash ./build-ablation.sh raceauto,cfglist
CONFIG=plans/matrix/pool-r5-p4.cfg CONFIG_SUFFIX=p4 bash ./build-ablation.sh grecallaim,cfglist
CONFIG=plans/matrix/pool-r5-p5.cfg CONFIG_SUFFIX=p5 bash ./build-ablation.sh raceauto,grecallaim,cfglist
CONFIG=plans/matrix/pool-r5-p6.cfg CONFIG_SUFFIX=p6 bash ./build-ablation.sh grecallaim,cfglist
CONFIG=plans/matrix/pool-r5-p7.cfg CONFIG_SUFFIX=p7 bash ./build-ablation.sh raceauto,grecallaim,cfglist
