import roc360.compareusers.equality.EqualitySolution;
import roc360.compareusers.lists.ListComparisonSolution;
import roc360.compareusers.reflection.ReflectionSolution;

/** Run all reference examples without changing the practice template. */
public class Main {
    public static void main(String[] args) {
        System.out.println("Compare Users List | Lists");
        ListComparisonSolution.main(new String[0]);
        System.out.println("Compare Users List | Reflection");
        ReflectionSolution.main(new String[0]);
        System.out.println("Compare Users List | Equality");
        EqualitySolution.main(new String[0]);
    }
}
