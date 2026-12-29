#!/usr/bin/env bash
set -e
mkdir -p bisect
cp ../hadur-robot/target/hadur117.Hadur_3.27.3.jar bisect/
bash ./build-ablation.sh aa
CONFIG=plans/matrix/low-r5-q1.cfg CONFIG_SUFFIX=q1 bash ./build-ablation.sh raceauto,cfglist
CONFIG=plans/matrix/low-r5-q2.cfg CONFIG_SUFFIX=q2 bash ./build-ablation.sh cfglist
CONFIG=plans/matrix/low-r5-q3.cfg CONFIG_SUFFIX=q3 bash ./build-ablation.sh raceauto,cfglist
CONFIG=plans/matrix/low-r5-q4.cfg CONFIG_SUFFIX=q4 bash ./build-ablation.sh grecallaim,cfglist
CONFIG=plans/matrix/low-r5-q5.cfg CONFIG_SUFFIX=q5 bash ./build-ablation.sh raceauto,grecallaim,cfglist
CONFIG=plans/matrix/low-r5-q6.cfg CONFIG_SUFFIX=q6 bash ./build-ablation.sh grecallaim,cfglist
CONFIG=plans/matrix/low-r5-q7.cfg CONFIG_SUFFIX=q7 bash ./build-ablation.sh raceauto,grecallaim,cfglist
