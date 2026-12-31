#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p target/classes
java -m jdk.compiler/com.sun.tools.javac.Main -source 21 -target 21 -encoding UTF-8 -d target/classes src/main/java/roc360/compareusers/*.java src/main/java/roc360/compareusers/*/Solution.java
for version in listas reflection igualdad; do
    echo "=== $version ==="
    main="roc360.compareusers.$version.Solution"
    java -cp target/classes "$main"
    for n in 0 1; do
        java -cp target/classes "$main" --stdin < "samples/case$n.in" > "target/$version-$n.out"
        diff -u "samples/case$n.out" "target/$version-$n.out"
    done
done
