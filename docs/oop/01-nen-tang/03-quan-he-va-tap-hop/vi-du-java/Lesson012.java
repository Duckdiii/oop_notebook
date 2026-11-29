import java.util.HashSet;
import java.util.Set;

public class Lesson012 {
    static final class Classroom {
        private final int capacity;
        private final Set<String> students = new HashSet<>();

        Classroom(int capacity) {
            this.capacity = capacity;
        }

        boolean enroll(String id) {
            if (students.contains(id) || students.size() == capacity) {
                return false;
            }
            return students.add(id);
        }
    }

    public static void main(String[] args) {
        var classroom = new Classroom(2);
        check(classroom.enroll("A") && !classroom.enroll("A"));
        check(classroom.enroll("B") && !classroom.enroll("C"));
        check(classroom.students.equals(Set.of("A", "B")));
        System.out.println("Lesson 012: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 012 check failed");
        }
    }
}
