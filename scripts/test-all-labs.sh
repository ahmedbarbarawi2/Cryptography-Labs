#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
build="$(mktemp -d)"
trap 'rm -rf "$build"' EXIT
find labs tests -name '*.java' -print0 | xargs -0 javac --release 17 -encoding UTF-8 -d "$build"
run() { java -cp "$build" "$@"; }
expect() {
  local expected="$1"; shift
  local actual
  actual="$(run "$@")"
  if [[ "$actual" != "$expected" ]]; then
    printf 'FAIL: %s\nExpected: %s\nActual: %s\n' "$*" "$expected" "$actual" >&2
    exit 1
  fi
  printf 'PASS: %s\n' "$*"
}
for main in aes.Main aes.Audit des.Main playfair.Playfair columnar.Colomnar vernam.Vernam diffiehellman.DifieHeliman classical.ExtendedShift hill.SeedDemo; do
  printf '\n== %s ==\n' "$main"
  run "$main"
done
expect Khoor classical.Main additive Hello 3 enc
expect Hello classical.Main additive Khoor 3 dec
expect lxfopvefrnhr classical.Main vigenere attackatdawn lemon enc
expect attackatdawn classical.Main vigenere lxfopvefrnhr lemon dec
expect wecrlteerdsoeefeaocaivden classical.Main rail wearediscoveredfleeatonce 3 enc
expect wearediscoveredfleeatonce classical.Main rail wecrlteerdsoeefeaocaivden 3 dec
cipher="$(run classical.Main mono hello demo-seed enc)"
expect hello classical.Main mono "$cipher" demo-seed dec
expect hiat hill.Main ddcf help enc
expect help hill.Main ddcf hiat dec
run classical.Main brute Khoor | grep -F 'Hello' >/dev/null
run classical.Main frequency '123' | grep -F 'No letters to analyze.' >/dev/null
run classical.Main kasiski abc | grep -F 'No repeated trigrams.' >/dev/null
run classical.Main kasiski abcxyzabcxyzabc | grep -E 'Candidate plaintext \(heuristic\): [a-z]+' >/dev/null
kasiski="$(run classical.KasiskiAudit)"
[[ "$(grep -cF 'Candidate plaintext (heuristic): eeeeeeeeeeeeeee' <<<"$kasiski")" == 2 ]]
grep -F 'No repeated trigrams.' <<<"$kasiski" >/dev/null
counts="$(run textanalysis.Driver labs/text-analysis/examples/sample.txt)"
grep -Fx 'Lines: 2' <<<"$counts" >/dev/null
grep -Fx 'Words: 4' <<<"$counts" >/dev/null
grep -Fx 'ASCII letters: 27' <<<"$counts" >/dev/null
printf '\nAll representative checks passed.\n'
