#!/usr/bin/env bash
sudo apt update
sudo apt install -y dos2unix maven openjdk-19-jdk docker
sudo chmod u+x *.sh scripts/*.sh & dos2unix *.sh scripts/*.sh & docker compose up -d database
./build-all.sh
./run.sh run-bootstrap
./run.sh run-backoffice-rest-app & ./run.sh run-capp & ./run.sh run-backoffice