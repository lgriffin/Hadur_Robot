#!/usr/bin/env bash
set -e
mkdir -p bisect
cp ../hadur-robot/target/hadur117.Hadur_3.27.4.jar bisect/
bash ./build-ablation.sh aa
bash ./build-ablation.sh raceauto
CONFIG=plans/matrix/lock-ox.cfg CONFIG_SUFFIX=lx bash ./build-ablation.sh cfglist
CONFIG=plans/matrix/lock-p3.cfg CONFIG_SUFFIX=lx bash ./build-ablation.sh raceauto,cfglist
