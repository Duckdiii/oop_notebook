import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Lesson019 {
    static final class Directory {
        private final Map<String, String> departmentByEmployee = new HashMap<>();

        void assign(String employee, String department) {
            departmentByEmployee.put(employee, department);
        }

        Set<String> members(String department) {
            return departmentByEmployee.entrySet().stream()
                    .filter(entry -> entry.getValue().equals(department))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toUnmodifiableSet());
        }
    }

    public static void main(String[] args) {
        var directory = new Directory();
        directory.assign("A", "Design");
        directory.assign("A", "Engineering");
        check(directory.members("Design").isEmpty());
        check(directory.members("Engineering").equals(Set.of("A")));
        System.out.println("Lesson 019: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 019 check failed");
        }
    }
}
