#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
build="$(mktemp -d)"
trap 'rm -rf "$build"' EXIT
javac -encoding UTF-8 -d "$build" labs/des/src/des/*.java labs/playfair/src/playfair/*.java labs/columnar-transposition/src/columnar/*.java labs/vernam/src/vernam/*.java labs/diffie-hellman/src/diffiehellman/*.java labs/classical-ciphers/src/classical/ExtendedShift.java labs/hill-cipher/src/hill/*.java
for main in des.Main playfair.Playfair columnar.Colomnar vernam.Vernam diffiehellman.DifieHeliman classical.ExtendedShift hill.SeedDemo; do
  printf '\n== %s ==\n' "$main"
  java -cp "$build" "$main"
done
