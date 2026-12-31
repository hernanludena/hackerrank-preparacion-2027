# HackerRank Preparation 2027

Plain Java 21. The JDK is the only requirement.

## 01 · ROC360 · Compare Users List

[Problem statement and sample cases](docs/compare-users-list.md) · Java Intermediate · 30 minutes

### Practice in IntelliJ IDEA

1. Use **File → Open** and select the repository folder. In **File → Project Structure → Project**, select your installed JDK 21. The included IntelliJ module marks `src` as the source root.
   If you previously imported the Maven project, open a fresh clone to avoid stale module settings.
2. For a working example, open [ListComparisonSolution.java](src/roc360/compareusers/lists/ListComparisonSolution.java) and click the green Run arrow next to `main`.
3. Read [Exercise.java](src/roc360/compareusers/Exercise.java). Replace the `TODO` and the exception in `compareUsers` with your implementation.
4. Run `Exercise.main` to check your answer. The unmodified template prints practice instructions. To enter a custom test case, set the program arguments to `--stdin` and paste the input into the console.

[User.java](src/roc360/compareusers/User.java) contains the starter model. [Examples.java](src/roc360/compareusers/Examples.java) runs the same checks against your answer and all three reference solutions.

<details>
<summary>Show reference solutions</summary>

Run the main method of any solution in IntelliJ IDEA.

| Solution | How it detects changes |
| --- | --- |
| [ListComparisonSolution](src/roc360/compareusers/lists/ListComparisonSolution.java) | Builds two lists of 17 values in the same order and compares them. |
| [ReflectionSolution](src/roc360/compareusers/reflection/ReflectionSolution.java) | Reads declared instance fields, skipping the ID and synthetic fields. |
| [EqualitySolution](src/roc360/compareusers/equality/EqualitySolution.java) | Wraps each user in a ValueUser record that overrides equals and hashCode using the ID and all 17 attributes. |

An ID of zero indicates a new user. For a known ID, return the original record if any attribute changed. The solutions ignore unknown positive IDs because the problem does not specify how to handle them.

With 17 fixed attributes and a hash map, average running time is O(n + m). Auxiliary space is O(n), excluding the output.

</details>

### Run the checks

On macOS or Linux with JDK 21, run `sh verify.sh`. It compiles all three solutions, runs the original example and sample cases, and checks console output against the expected files.

To run one solution from the project root with a sample input file:

~~~sh
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out roc360.compareusers.lists.ListComparisonSolution --stdin < samples/case0.in
~~~

Keep the provided editor template when working on HackerRank. The imports and local test runner were reconstructed because they were hidden in the screenshots. This is an independent study project.
