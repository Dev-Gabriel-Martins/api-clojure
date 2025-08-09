#!/bin/bash
set -euo pipefail

echo "Testes end-to-end com Curl"

echo "Listando todos os pets (GET /pets)"
curl -s -H "Accept: application/json" http://localhost:3000/pets |  python3 -m json.tool

echo "Buscando pet com ID 1 (GET /pets/1)"
curl -s -H "Accept: application/json" http://localhost:3000/pets/1 |  python3 -m json.tool

echo "Criando novo pet (POST /pets)"
curl -s -X POST http://localhost:3000/pets \
  -H "Content-Type: application/json" -H "Accept: application/json" \
  -d '{"name":"Bidu","species":"cao"}' |  python3 -m json.tool

  echo "Listando todos os pets (GET /pets)"
curl -s -H "Accept: application/json" http://localhost:3000/pets |  python3 -m json.tool