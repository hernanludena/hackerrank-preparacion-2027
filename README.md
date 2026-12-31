# HackerRank Preparation 2027

Plain Java 21. The JDK is the only requirement.

## 01 · ROC360 · Compare Users List

[Problem statement and sample cases](docs/compare-users-list.md) · Java Intermediate · 30 minutes

### Practice in IntelliJ IDEA

1. Open the repository **folder** containing `src`, `.idea` and `.run` using **File → Open**. If you are using an older Maven copy, extract the latest GitHub ZIP into a separate directory first.
2. Under **File → Project Structure → Project → SDK**, select the installed JDK 21 by its actual name or use **Download JDK**. Under **Modules → Dependencies**, use **Project SDK**. Check that **Modules → Sources** lists `src` as a source root.
3. Choose **Run All Solutions** in the toolbar and click Run. [Main.java](src/Main.java) runs all nine checks. To run one version, choose **Lists**, **Reflection** or **Equality**.
4. For independent practice, edit [Exercise.java](src/roc360/compareusers/Exercise.java) and run **Practice**. The empty template prints instructions until you replace the TODO and exception. Use `--stdin` with an individual configuration to enter custom data.

If the toolbar has no configurations, check that you opened the project root. You can also create an **Application** in **Run → Edit Configurations** with main class `Main` and module `hackerrank-preparation-2027`. To check the JDK independently of IntelliJ, run `sh verify.sh` from the repository root.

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
