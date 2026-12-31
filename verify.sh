#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p out/classes
sources=src/roc360/compareusers
java -m jdk.compiler/com.sun.tools.javac.Main -source 21 -target 21 -encoding UTF-8 \
    -d out/classes "$sources"/*.java "$sources"/*/*Solution.java
java -cp out/classes roc360.compareusers.Exercise
for solution in lists.ListComparisonSolution reflection.ReflectionSolution equality.EqualitySolution; do
    echo "=== $solution ==="
    main="roc360.compareusers.$solution"
    java -cp out/classes "$main"
    for n in 0 1; do
        java -cp out/classes "$main" --stdin < "samples/case$n.in" > "out/$solution-$n.out"
        diff -u "samples/case$n.out" "out/$solution-$n.out"
    done
done
