#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")/.."
javac *.java

for test_in in tests/*.txt; do
    case "$test_in" in
        *_expected.txt) continue ;;
    esac
    expected="${test_in%.txt}_expected.txt"
    java Main < "$test_in" > out.txt
    diff -u "$expected" out.txt
    echo "PASS: $(basename "$test_in")"
done

rm -f out.txt *.class
