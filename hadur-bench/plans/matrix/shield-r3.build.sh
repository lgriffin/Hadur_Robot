#!/usr/bin/env bash
set -e
mkdir -p bisect
cp ../hadur-robot/target/hadur117.Hadur_3.27.4.jar bisect/
bash ./build-ablation.sh aa
CONFIG=plans/matrix/shield-r3-s1.cfg CONFIG_SUFFIX=s1 bash ./build-ablation.sh cfglist
CONFIG=plans/matrix/shield-r3-s2.cfg CONFIG_SUFFIX=s2 bash ./build-ablation.sh cfglist
CONFIG=plans/matrix/shield-r3-s3.cfg CONFIG_SUFFIX=s3 bash ./build-ablation.sh cfglist
CONFIG=plans/matrix/shield-r3-s4.cfg CONFIG_SUFFIX=s4 bash ./build-ablation.sh cfglist
CONFIG=plans/matrix/shield-r3-s5.cfg CONFIG_SUFFIX=s5 bash ./build-ablation.sh cfglist
CONFIG=plans/matrix/shield-r3-s6.cfg CONFIG_SUFFIX=s6 bash ./build-ablation.sh cfglist
CONFIG=plans/matrix/shield-r3-s7.cfg CONFIG_SUFFIX=s7 bash ./build-ablation.sh cfglist
