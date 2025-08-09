#!/bin/bash
set -e

echo "Construindo e iniciando container Clojure API..."
sudo rm -rf .cpcache
docker compose down -v
docker compose up --build



