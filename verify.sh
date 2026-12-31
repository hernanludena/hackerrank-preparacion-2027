#!/bin/sh
set -eu
cd "$(dirname "$0")"
if [ "$(uname -s)" = Darwin ]; then
    if home=$(/usr/libexec/java_home -F -v 21 2>/dev/null); then
        export JAVA_HOME="$home"
        export PATH="$JAVA_HOME/bin:$PATH"
    fi
fi
mkdir -p out/classes
sources=src/roc360/compareusers
java -m jdk.compiler/com.sun.tools.javac.Main -source 21 -target 21 -encoding UTF-8 \
    -d out/classes src/Main.java "$sources"/*.java "$sources"/*/*Solution.java
java -cp out/classes roc360.compareusers.Exercise
java -cp out/classes Main
for solution in lists.ListComparisonSolution reflection.ReflectionSolution equality.EqualitySolution; do
    main="roc360.compareusers.$solution"
    for n in 0 1; do
        java -cp out/classes "$main" --stdin < "samples/case$n.in" > "out/$solution-$n.out"
        diff -u "samples/case$n.out" "out/$solution-$n.out"
    done
done
