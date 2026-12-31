#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p target/classes
sources=src/main/java/roc360/compareusers
java -m jdk.compiler/com.sun.tools.javac.Main -source 21 -target 21 -encoding UTF-8 \
    -d target/classes "$sources"/*.java "$sources"/*/*Solution.java
for solution in lists.ListComparisonSolution reflection.ReflectionSolution equality.EqualitySolution; do
    echo "=== $solution ==="
    main="roc360.compareusers.$solution"
    java -cp target/classes "$main"
    for n in 0 1; do
        java -cp target/classes "$main" --stdin < "samples/case$n.in" > "target/$solution-$n.out"
        diff -u "samples/case$n.out" "target/$solution-$n.out"
    done
done
